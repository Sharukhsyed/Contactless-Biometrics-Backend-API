package com.example.biometrics.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
public class AuditLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long logId;

	@Enumerated(EnumType.STRING)
	private EventType eventType;

	@Lob
	private String details;

	private LocalDateTime timestamp;

	public enum EventType {
		CREATE_SESSION, CAPTURE_ADDED, FETCH, CREATE_USER
	}

	public AuditLog() {
	}

	public AuditLog(EventType eventType, String details, LocalDateTime timestamp) {
		this.eventType = eventType;
		this.details = details;
		this.timestamp = timestamp;
	}

	public Long getLogId() {
		return logId;
	}

	public EventType getEventType() {
		return eventType;
	}

	public void setEventType(EventType eventType) {
		this.eventType = eventType;
	}

	public String getDetails() {
		return details;
	}

	public void setDetails(String details) {
		this.details = details;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
}
