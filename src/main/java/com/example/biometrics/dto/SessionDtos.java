package com.example.biometrics.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

public class SessionDtos {
	public static class CreateSessionRequest {
		@NotNull
		public UUID userId;
		@NotBlank
		public String deviceId;
	}

	public static class SessionResponse {
		public UUID sessionId;
		public UUID userId;
		public String deviceId;
		public LocalDateTime createdAt;
	}

	public static class SessionWithCapturesResponse extends SessionResponse {
		public java.util.List<CaptureDtos.CaptureResponse> captures;
	}
}
