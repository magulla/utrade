package com.utrade.server;

import com.utrade.server.auth.config.StorageProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(StorageProperties.class)
public class UtradeServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(UtradeServerApplication.class, args);
	}

}
