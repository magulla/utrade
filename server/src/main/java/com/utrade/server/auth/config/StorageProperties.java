package com.utrade.server.auth.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "utrade.storage")
public record StorageProperties(String usersFile) {
}