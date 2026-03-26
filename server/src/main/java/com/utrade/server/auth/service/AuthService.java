package com.utrade.server.auth.service;

import com.utrade.server.auth.api.AuthResponse;
import com.utrade.server.auth.api.LoginRequest;
import com.utrade.server.auth.api.RegisterRequest;
import com.utrade.server.auth.model.UserRecord;
import com.utrade.server.auth.repository.UserRepository;
import java.time.Instant;
import java.util.Base64;
import java.util.Locale;
import java.util.UUID;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	public AuthResponse register(RegisterRequest request) {
		String normalizedEmail = normalizeEmail(request.email());

		if (userRepository.findByEmail(normalizedEmail).isPresent()) {
			throw new DuplicateUserException("User already exists");
		}

		UserRecord userRecord = new UserRecord(
			UUID.randomUUID(),
			normalizedEmail,
			passwordEncoder.encode(request.password()),
			Instant.now()
		);

		userRepository.save(userRecord);
		return toAuthResponse(userRecord);
	}

	public AuthResponse login(LoginRequest request) {
		String normalizedEmail = normalizeEmail(request.email());
		UserRecord userRecord = userRepository.findByEmail(normalizedEmail)
			.orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));

		if (!passwordEncoder.matches(request.password(), userRecord.passwordHash())) {
			throw new InvalidCredentialsException("Invalid email or password");
		}

		return toAuthResponse(userRecord);
	}

	private AuthResponse toAuthResponse(UserRecord userRecord) {
		Instant issuedAt = Instant.now();
		String tokenSource = userRecord.id() + ":" + userRecord.email() + ":" + issuedAt;
		String token = Base64.getUrlEncoder().withoutPadding().encodeToString(tokenSource.getBytes());

		return new AuthResponse(userRecord.id(), userRecord.email(), token, issuedAt);
	}

	private String normalizeEmail(String email) {
		return email.trim().toLowerCase(Locale.ROOT);
	}
}