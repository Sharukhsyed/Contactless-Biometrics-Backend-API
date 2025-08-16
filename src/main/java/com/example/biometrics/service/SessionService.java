package com.example.biometrics.service;

import com.example.biometrics.domain.Session;
import com.example.biometrics.domain.User;
import com.example.biometrics.dto.SessionDtos;
import com.example.biometrics.exception.NotFoundException;
import com.example.biometrics.repository.SessionRepository;
import com.example.biometrics.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

import static com.example.biometrics.domain.AuditLog.EventType.CREATE_SESSION;
import static com.example.biometrics.domain.AuditLog.EventType.FETCH;

@Service
public class SessionService {
	private final SessionRepository sessionRepository;
	private final UserRepository userRepository;
	private final AuditService auditService;

	public SessionService(SessionRepository sessionRepository, UserRepository userRepository,
			AuditService auditService) {
		this.sessionRepository = sessionRepository;
		this.userRepository = userRepository;
		this.auditService = auditService;
	}

	public Session create(SessionDtos.CreateSessionRequest req) {
		User user = userRepository.findById(req.userId)
				.orElseThrow(() -> new NotFoundException("User not found: " + req.userId));
		Session s = new Session();
		s.setSessionId(UUID.randomUUID());
		s.setUser(user);
		s.setDeviceId(req.deviceId);
		s.setCreatedAt(LocalDateTime.now());
		sessionRepository.save(s);
		auditService.log(CREATE_SESSION, "Session created: " + s.getSessionId() + " by user " + user.getUserId());
		return s;
	}

	public Session get(UUID sessionId) {
		Session s = sessionRepository.findById(sessionId)
				.orElseThrow(() -> new NotFoundException("Session not found: " + sessionId));
		auditService.log(FETCH, "Session fetched: " + sessionId);
		return s;
	}

	public List<Session> byUser(UUID userId) {
		List<Session> list = sessionRepository.findByUser_UserId(userId);
		auditService.log(FETCH, "Sessions fetched by user: " + userId + " count=" + list.size());
		return list;
	}
}
