package com.example.biometrics.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<ApiError> handleNotFound(NotFoundException ex, HttpServletRequest req) {
		ApiError err = new ApiError();
		err.status = HttpStatus.NOT_FOUND.value();
		err.error = "Not Found";
		err.message = ex.getMessage();
		err.path = req.getRequestURI();
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest req) {
		ApiError err = new ApiError();
		err.status = HttpStatus.BAD_REQUEST.value();
		err.error = "Validation Error";
		err.message = ex.getBindingResult().getFieldErrors().stream()
				.map(f -> f.getField() + " " + f.getDefaultMessage()).findFirst().orElse("Invalid payload");
		err.path = req.getRequestURI();
		return ResponseEntity.badRequest().body(err);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> handleOther(Exception ex, HttpServletRequest req) {
		ApiError err = new ApiError();
		err.status = HttpStatus.INTERNAL_SERVER_ERROR.value();
		err.error = "Internal Server Error";
		err.message = ex.getMessage();
		err.path = req.getRequestURI();
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(err);
	}
}
