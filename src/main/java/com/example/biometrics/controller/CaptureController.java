package com.example.biometrics.controller;

import com.example.biometrics.domain.Capture;
import com.example.biometrics.dto.CaptureDtos;
import com.example.biometrics.service.CaptureService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/captures")
public class CaptureController {

	private final CaptureService captureService;

	public CaptureController(CaptureService captureService) {
		this.captureService = captureService;
	}

	@PostMapping
	public CaptureDtos.CaptureResponse create(@Valid @RequestBody CaptureDtos.CreateCaptureRequest req) {
		Capture c = captureService.create(req);
		return map(c);
	}

	@GetMapping("/{captureId}")
	public CaptureDtos.CaptureResponse get(@PathVariable("captureId") UUID cId) {
		return map(captureService.get(cId));
	}

	@GetMapping("/user/{userId}")
	public List<CaptureDtos.CaptureResponse> byUser(@PathVariable("userId") UUID uId) {
		return captureService.byUser(uId).stream().map(this::map).collect(Collectors.toList());
	}

	@GetMapping("/session/{sessionId}")
	public List<CaptureDtos.CaptureResponse> bySession(@PathVariable("sessionId") UUID sId) {
		return captureService.bySession(sId).stream().map(this::map).collect(Collectors.toList());
	}

	private CaptureDtos.CaptureResponse map(Capture c) {
		CaptureDtos.CaptureResponse cr = new CaptureDtos.CaptureResponse();
		cr.captureId = c.getCaptureId();
		cr.sessionId = c.getSession().getSessionId();
		cr.fingerPosition = c.getFingerPosition();
		cr.blurScore = c.getBlurScore();
		cr.brightnessLevel = c.getBrightnessLevel();
		cr.focusLocked = c.isFocusLocked();
		cr.livenessDetected = c.isLivenessDetected();
		cr.imageUrl = c.getImageUrl();
		cr.capturedAt = c.getCapturedAt();
		return cr;
	}
}
