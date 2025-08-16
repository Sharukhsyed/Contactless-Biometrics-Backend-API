package com.example.biometrics.controller;

import com.example.biometrics.domain.Session;
import com.example.biometrics.domain.Capture;
import com.example.biometrics.dto.CaptureDtos;
import com.example.biometrics.dto.SessionDtos;
import com.example.biometrics.service.CaptureService;
import com.example.biometrics.service.SessionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/sessions")
public class SessionController {

	private final SessionService sessionService;
	private final CaptureService captureService;

	public SessionController(SessionService sessionService, CaptureService captureService) {
		this.sessionService = sessionService;
		this.captureService = captureService;
	}

	@PostMapping
	public SessionDtos.SessionResponse create(@Valid @RequestBody SessionDtos.CreateSessionRequest req) {
		Session s = sessionService.create(req);
		SessionDtos.SessionResponse res = new SessionDtos.SessionResponse();
		res.sessionId = s.getSessionId();
		res.userId = s.getUser().getUserId();
		res.deviceId = s.getDeviceId();
		res.createdAt = s.getCreatedAt();
		return res;
	}

	@GetMapping("/{sessionId}")
	public SessionDtos.SessionWithCapturesResponse get(@PathVariable("sessionId") UUID sId) {
		Session s = sessionService.get(sId);
		SessionDtos.SessionWithCapturesResponse res = new SessionDtos.SessionWithCapturesResponse();
		res.sessionId = s.getSessionId();
		res.userId = s.getUser().getUserId();
		res.deviceId = s.getDeviceId();
		res.createdAt = s.getCreatedAt();
		List<Capture> captures = captureService.bySession(sId);
		res.captures = captures.stream().map(c -> {
			CaptureDtos.CaptureResponse cr = new CaptureDtos.CaptureResponse();
			cr.captureId = c.getCaptureId();
			cr.sessionId = s.getSessionId();
			cr.fingerPosition = c.getFingerPosition();
			cr.blurScore = c.getBlurScore();
			cr.brightnessLevel = c.getBrightnessLevel();
			cr.focusLocked = c.isFocusLocked();
			cr.livenessDetected = c.isLivenessDetected();
			cr.imageUrl = c.getImageUrl();
			cr.capturedAt = c.getCapturedAt();
			return cr;
		}).collect(Collectors.toList());
		return res;
	}
}
