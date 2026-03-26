package com.utrade.server.auth.repository;

import com.utrade.server.auth.model.UserRecord;
import java.util.Optional;

public interface UserRepository {
	Optional<UserRecord> findByEmail(String email);

	UserRecord save(UserRecord userRecord);
}