package com.utrade.server.storage;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import org.springframework.stereotype.Component;

@Component
public class JsonFileStore {
	private final ObjectMapper objectMapper;

	public JsonFileStore(ObjectMapper objectMapper) {
		this.objectMapper = objectMapper;
	}

	public synchronized <T> T read(Path filePath, Class<T> type, T defaultValue) {
		ensureStorageExists(filePath, defaultValue);

		try (InputStream inputStream = Files.newInputStream(filePath)) {
			return objectMapper.readValue(inputStream, type);
		} catch (IOException exception) {
			throw new IllegalStateException("Failed to read JSON file store", exception);
		}
	}

	public synchronized <T> void write(Path filePath, T value) {
		ensureDirectoryExists(filePath);

		try (OutputStream outputStream = Files.newOutputStream(filePath)) {
			objectMapper.writerWithDefaultPrettyPrinter().writeValue(outputStream, value);
		} catch (IOException exception) {
			throw new IllegalStateException("Failed to write JSON file store", exception);
		}
	}

	private <T> void ensureStorageExists(Path filePath, T defaultValue) {
		ensureDirectoryExists(filePath);

		if (Files.exists(filePath)) {
			return;
		}

		try {
			objectMapper.writerWithDefaultPrettyPrinter().writeValue(filePath.toFile(), defaultValue);
		} catch (IOException exception) {
			throw new IllegalStateException("Failed to initialize JSON file store", exception);
		}
	}

	private void ensureDirectoryExists(Path filePath) {
		try {
			Path parent = filePath.getParent();

			if (parent != null) {
				Files.createDirectories(parent);
			}
		} catch (IOException exception) {
			throw new IllegalStateException("Failed to create JSON file store directory", exception);
		}
	}
}