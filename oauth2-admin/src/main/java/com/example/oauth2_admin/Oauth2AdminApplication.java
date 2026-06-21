package com.example.oauth2_admin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;


@SpringBootApplication
public class Oauth2AdminApplication {

	public static void main(String[] args) {
		SpringApplication.run(Oauth2AdminApplication.class, args);
	}

}
