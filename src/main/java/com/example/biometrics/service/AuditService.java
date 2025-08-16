package com.example.biometrics.service;

import com.example.biometrics.domain.AuditLog;
import com.example.biometrics.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditService {
	private final AuditLogRepository repo;

	public AuditService(AuditLogRepository repo) {
		this.repo = repo;
	}

	public void log(AuditLog.EventType type, String details) {
		repo.save(new AuditLog(type, details, LocalDateTime.now()));
	}
}
