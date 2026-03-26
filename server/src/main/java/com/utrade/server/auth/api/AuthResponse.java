package com.utrade.server.auth.api;

import java.time.Instant;
import java.util.UUID;

public record AuthResponse(
	UUID userId,
	String email,
	String token,
	Instant issuedAt
) {
}