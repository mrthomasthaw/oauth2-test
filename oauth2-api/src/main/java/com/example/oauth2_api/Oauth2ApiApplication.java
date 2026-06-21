package com.example.oauth2_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;


@SpringBootApplication
public class Oauth2ApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(Oauth2ApiApplication.class, args);
	}

}
