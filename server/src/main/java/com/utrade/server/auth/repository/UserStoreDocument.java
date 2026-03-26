package com.utrade.server.auth.repository;

import com.utrade.server.auth.model.UserRecord;
import java.util.List;

public record UserStoreDocument(List<UserRecord> users) {
	public UserStoreDocument {
		users = users == null ? List.of() : List.copyOf(users);
	}
}