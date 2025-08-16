package com.example.biometrics.controller;
import com.example.biometrics.domain.Session;
import com.example.biometrics.domain.User;
import com.example.biometrics.dto.SessionDtos;
import com.example.biometrics.dto.UserDtos;
import com.example.biometrics.service.SessionService;
import com.example.biometrics.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
public class UserController {

	private final UserService userService;
	private final SessionService sessionService;

	public UserController(UserService userService, SessionService sessionService) {
		this.userService = userService;
		this.sessionService = sessionService;
	}

	@Operation(summary = "Create a new user")
	@PostMapping
	public UserDtos.UserResponse create(@Valid @RequestBody UserDtos.CreateUserRequest req) {
		User u = userService.create(req);
		UserDtos.UserResponse res = new UserDtos.UserResponse();
		res.userId = u.getUserId();
		res.name = u.getName();
		res.email = u.getEmail();
		return res;
	}

	@Operation(summary = "Get a user by ID")
	@GetMapping("/{userId}")
	public UserDtos.UserResponse get(

			@PathVariable("userId") UUID uId) {

		User u = userService.get(uId);
		UserDtos.UserWithSessionsResponse res = new UserDtos.UserWithSessionsResponse();
		res.name = u.getName();
		res.email = u.getEmail();
		res.userId = u.getUserId();
		List<Session> sessions = sessionService.byUser(uId);
		res.sessions = sessions.stream().map(c -> {
			SessionDtos.SessionResponse sr = new SessionDtos.SessionResponse();
			sr.userId = c.getUser().getUserId();
			sr.sessionId = c.getSessionId();
			sr.deviceId = c.getDeviceId();
			sr.createdAt = c.getCreatedAt();
			return sr;
		}).collect(Collectors.toList());
		return res;
	}
}
