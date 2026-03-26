package com.utrade.server.auth;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class AuthControllerTest {
	private static final Path TEST_USERS_FILE = Path.of("./build/test-users/auth-users.json");

	@Autowired
	private MockMvc mockMvc;

	@DynamicPropertySource
	static void registerProperties(DynamicPropertyRegistry registry) {
		registry.add("utrade.storage.users-file", () -> TEST_USERS_FILE.toString());
	}

	@BeforeEach
	void clearUserStore() throws Exception {
		Files.deleteIfExists(TEST_USERS_FILE);
	}

	@Test
	void registerCreatesUserAndReturnsToken() throws Exception {
		mockMvc.perform(post("/api/auth/register")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
					{
					  \"email\": \"alice@example.com\",
					  \"password\": \"password123\"
					}
					"""))
			.andExpect(status().isCreated())
			.andExpect(jsonPath("$.email").value("alice@example.com"))
			.andExpect(jsonPath("$.token").isNotEmpty());
	}

	@Test
	void loginReturnsUnauthorizedForUnknownUser() throws Exception {
		mockMvc.perform(post("/api/auth/login")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
					{
					  \"email\": \"missing@example.com\",
					  \"password\": \"password123\"
					}
					"""))
			.andExpect(status().isUnauthorized())
			.andExpect(jsonPath("$.message").value("Invalid email or password"));
	}

	@Test
	void loginReturnsTokenForValidCredentials() throws Exception {
		mockMvc.perform(post("/api/auth/register")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
					{
					  \"email\": \"bob@example.com\",
					  \"password\": \"password123\"
					}
					"""))
			.andExpect(status().isCreated());

		mockMvc.perform(post("/api/auth/login")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
					{
					  \"email\": \"bob@example.com\",
					  \"password\": \"password123\"
					}
					"""))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.email").value("bob@example.com"))
			.andExpect(jsonPath("$.token").isNotEmpty());
	}
}