package com.example.biometrics.service;

import com.example.biometrics.domain.User;
import com.example.biometrics.dto.UserDtos;
import com.example.biometrics.exception.NotFoundException;
import com.example.biometrics.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.UUID;

import static com.example.biometrics.domain.AuditLog.EventType.CREATE_USER;

@Service
public class UserService {
	private final UserRepository userRepository;
	private final AuditService auditService;

	public UserService(UserRepository userRepository, AuditService auditService) {
		this.userRepository = userRepository;
		this.auditService = auditService;
	}

	public User create(UserDtos.CreateUserRequest req) {
		User user = new User(UUID.randomUUID(), req.name, req.email);
		userRepository.save(user);
		auditService.log(CREATE_USER, "User created: " + user.getUserId());
		return user;
	}

	public User get(UUID userId) {
		return userRepository.findById(userId).orElseThrow(() -> new NotFoundException("User not found: " + userId));
	}
}
