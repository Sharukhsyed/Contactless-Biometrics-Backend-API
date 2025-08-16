package com.example.biometrics.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "captures")
public class Capture {
	@Id
	@Column(name = "capture_id", columnDefinition = "BINARY(16)")
	private UUID captureId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "session_id", nullable = false)
	private Session session;

	@Enumerated(EnumType.STRING)
	private FingerPosition fingerPosition;

	private float blurScore;

	private String brightnessLevel;

	private boolean focusLocked;

	private boolean livenessDetected;

	private String imageUrl;

	private LocalDateTime capturedAt;

	public Capture() {
	}

	public UUID getCaptureId() {
		return captureId;
	}

	public void setCaptureId(UUID captureId) {
		this.captureId = captureId;
	}

	public Session getSession() {
		return session;
	}

	public void setSession(Session session) {
		this.session = session;
	}

	public FingerPosition getFingerPosition() {
		return fingerPosition;
	}

	public void setFingerPosition(FingerPosition fingerPosition) {
		this.fingerPosition = fingerPosition;
	}

	public float getBlurScore() {
		return blurScore;
	}

	public void setBlurScore(float blurScore) {
		this.blurScore = blurScore;
	}

	public String getBrightnessLevel() {
		return brightnessLevel;
	}

	public void setBrightnessLevel(String brightnessLevel) {
		this.brightnessLevel = brightnessLevel;
	}

	public boolean isFocusLocked() {
		return focusLocked;
	}

	public void setFocusLocked(boolean focusLocked) {
		this.focusLocked = focusLocked;
	}

	public boolean isLivenessDetected() {
		return livenessDetected;
	}

	public void setLivenessDetected(boolean livenessDetected) {
		this.livenessDetected = livenessDetected;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public LocalDateTime getCapturedAt() {
		return capturedAt;
	}

	public void setCapturedAt(LocalDateTime capturedAt) {
		this.capturedAt = capturedAt;
	}
}
