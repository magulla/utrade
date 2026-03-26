package com.utrade.server.auth.api;

import com.utrade.server.auth.service.DuplicateUserException;
import com.utrade.server.auth.service.InvalidCredentialsException;
import jakarta.servlet.http.HttpServletRequest;
import java.time.Instant;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AuthExceptionHandler {
	@ExceptionHandler(DuplicateUserException.class)
	@ResponseStatus(HttpStatus.CONFLICT)
	public ErrorResponse handleDuplicateUser(DuplicateUserException exception, HttpServletRequest request) {
		return errorResponse(HttpStatus.CONFLICT, exception.getMessage(), request.getRequestURI());
	}

	@ExceptionHandler(InvalidCredentialsException.class)
	@ResponseStatus(HttpStatus.UNAUTHORIZED)
	public ErrorResponse handleInvalidCredentials(InvalidCredentialsException exception, HttpServletRequest request) {
		return errorResponse(HttpStatus.UNAUTHORIZED, exception.getMessage(), request.getRequestURI());
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ErrorResponse handleValidation(MethodArgumentNotValidException exception, HttpServletRequest request) {
		String message = exception.getBindingResult().getFieldErrors().stream()
			.findFirst()
			.map(error -> error.getField() + " " + error.getDefaultMessage())
			.orElse("Validation failed");

		return errorResponse(HttpStatus.BAD_REQUEST, message, request.getRequestURI());
	}

	private ErrorResponse errorResponse(HttpStatus status, String message, String path) {
		return new ErrorResponse(Instant.now(), status.value(), status.getReasonPhrase(), message, path);
	}
}