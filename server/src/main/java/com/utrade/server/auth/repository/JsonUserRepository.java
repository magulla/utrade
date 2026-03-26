package com.utrade.server.auth.repository;

import com.utrade.server.auth.config.StorageProperties;
import com.utrade.server.auth.model.UserRecord;
import com.utrade.server.storage.JsonFileStore;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class JsonUserRepository implements UserRepository {
	private final JsonFileStore jsonFileStore;
	private final Path usersFilePath;

	public JsonUserRepository(JsonFileStore jsonFileStore, StorageProperties storageProperties) {
		this.jsonFileStore = jsonFileStore;
		this.usersFilePath = Path.of(storageProperties.usersFile()).toAbsolutePath().normalize();
	}

	@Override
	public Optional<UserRecord> findByEmail(String email) {
		return readUsers().stream()
			.filter(user -> user.email().equalsIgnoreCase(normalizeEmail(email)))
			.findFirst();
	}

	@Override
	public UserRecord save(UserRecord userRecord) {
		List<UserRecord> users = new ArrayList<>(readUsers());
		users.add(userRecord);
		jsonFileStore.write(usersFilePath, new UserStoreDocument(users));
		return userRecord;
	}

	private List<UserRecord> readUsers() {
		UserStoreDocument document = jsonFileStore.read(
			usersFilePath,
			UserStoreDocument.class,
			new UserStoreDocument(List.of())
		);

		return document.users();
	}

	private String normalizeEmail(String email) {
		return email.trim().toLowerCase(Locale.ROOT);
	}
}