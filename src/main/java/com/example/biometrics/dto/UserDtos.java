package com.example.biometrics.dto;

import jakarta.validation.constraints.*;
import java.util.UUID;

public class UserDtos {
	public static class CreateUserRequest {
		@NotBlank
		public String name;
		@Email
		@NotBlank
		public String email;
	}

	public static class UserResponse {
		public UUID userId;
		public String name;
		public String email;
	}

	public static class UserWithSessionsResponse extends UserResponse {
		public java.util.List<SessionDtos.SessionResponse> sessions;
	}
}
