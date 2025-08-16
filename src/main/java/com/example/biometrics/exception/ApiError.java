package com.example.biometrics.exception;

import java.time.LocalDateTime;

public class ApiError {
	public LocalDateTime timestamp = LocalDateTime.now();
	public int status;
	public String error;
	public String message;
	public String path;
}
