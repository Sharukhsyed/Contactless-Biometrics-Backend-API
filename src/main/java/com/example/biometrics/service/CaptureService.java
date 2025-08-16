package com.example.biometrics.service;

import com.example.biometrics.domain.Capture;
import com.example.biometrics.domain.Session;
import com.example.biometrics.dto.CaptureDtos;
import com.example.biometrics.exception.NotFoundException;
import com.example.biometrics.repository.CaptureRepository;
import com.example.biometrics.repository.SessionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

import static com.example.biometrics.domain.AuditLog.EventType.CAPTURE_ADDED;
import static com.example.biometrics.domain.AuditLog.EventType.FETCH;

@Service
public class CaptureService {

	private final CaptureRepository captureRepository;
	private final SessionRepository sessionRepository;
	private final AuditService auditService;

	public CaptureService(CaptureRepository captureRepository, SessionRepository sessionRepository,
			AuditService auditService) {
		this.captureRepository = captureRepository;
		this.sessionRepository = sessionRepository;
		this.auditService = auditService;
	}

	public Capture create(CaptureDtos.CreateCaptureRequest req) {
		Session session = sessionRepository.findById(req.sessionId)
				.orElseThrow(() -> new NotFoundException("Session not found: " + req.sessionId));
		Capture c = new Capture();
		c.setCaptureId(UUID.randomUUID());
		c.setSession(session);
		c.setFingerPosition(req.fingerPosition);
		c.setBlurScore(req.blurScore);
		c.setBrightnessLevel(req.brightnessLevel);
		c.setFocusLocked(req.focusLocked);
		c.setLivenessDetected(req.livenessDetected);
		c.setImageUrl(req.imageUrl);
		c.setCapturedAt(LocalDateTime.now());
		captureRepository.save(c);
		auditService.log(CAPTURE_ADDED, "Capture added: " + c.getCaptureId() + " to session " + session.getSessionId());
		return c;
	}

	public Capture get(UUID captureId) {
		Capture c = captureRepository.findById(captureId)
				.orElseThrow(() -> new NotFoundException("Capture not found: " + captureId));
		auditService.log(FETCH, "Capture fetched: " + captureId);
		return c;
	}

	public List<Capture> bySession(UUID sessionId) {
		List<Capture> list = captureRepository.findBySession_SessionId(sessionId);
		auditService.log(FETCH, "Captures fetched by session: " + sessionId + " count=" + list.size());
		return list;
	}

	public List<Capture> byUser(UUID userId) {
		List<Capture> list = captureRepository.findBySession_User_UserId(userId);
		auditService.log(FETCH, "Captures fetched by user: " + userId + " count=" + list.size());
		return list;
	}
}
