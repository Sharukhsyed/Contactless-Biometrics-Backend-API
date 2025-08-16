package com.example.biometrics.dto;

import com.example.biometrics.domain.FingerPosition;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.UUID;

public class CaptureDtos {
	public static class CreateCaptureRequest {
		@NotNull
		public UUID sessionId;
		@NotNull
		public FingerPosition fingerPosition;
		public float blurScore;
		@NotBlank
		public String brightnessLevel;
		public boolean focusLocked;
		public boolean livenessDetected;
		@NotBlank
		public String imageUrl;
		@JsonProperty(access = JsonProperty.Access.READ_ONLY)
		public LocalDateTime capturedAt;
	}

	public static class CaptureResponse {
		public UUID captureId;
		public UUID sessionId;
		public FingerPosition fingerPosition;
		public float blurScore;
		public String brightnessLevel;
		public boolean focusLocked;
		public boolean livenessDetected;
		public String imageUrl;
		public LocalDateTime capturedAt;
	}
}
