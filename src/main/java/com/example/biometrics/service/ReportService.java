package com.example.biometrics.service;

import com.example.biometrics.domain.Capture;
import com.example.biometrics.dto.ReportDtos;
import com.example.biometrics.repository.CaptureRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

import static com.example.biometrics.domain.AuditLog.EventType.FETCH;

@Service
public class ReportService {
	private final CaptureRepository captureRepository;
	private final AuditService auditService;

	public ReportService(CaptureRepository captureRepository, AuditService auditService) {
		this.captureRepository = captureRepository;
		this.auditService = auditService;
	}

	public ReportDtos.SessionReport sessionReport(UUID sessionId) {
		List<Capture> captures = captureRepository.findBySession_SessionId(sessionId);
		ReportDtos.SessionReport r = new ReportDtos.SessionReport();
		r.totalCaptures = captures.size();
		r.averageBlurScore = captures.stream().mapToDouble(Capture::getBlurScore).average().orElse(0.0);
		r.brightCaptures = captures.stream().filter(c -> "BRIGHT".equalsIgnoreCase(c.getBrightnessLevel())).count();
		r.darkCaptures = captures.stream().filter(c -> "DARK".equalsIgnoreCase(c.getBrightnessLevel())).count();
		r.perfectCaptures = captures.stream().filter(c -> "PERFECT".equalsIgnoreCase(c.getBrightnessLevel())).count();
		long pass = captures.stream().filter(Capture::isLivenessDetected).count();
		r.livenessPassRate = r.totalCaptures == 0 ? 0.0 : (pass * 100.0) / r.totalCaptures;
		auditService.log(FETCH, "Report generated for session " + sessionId);
		return r;
	}
}
