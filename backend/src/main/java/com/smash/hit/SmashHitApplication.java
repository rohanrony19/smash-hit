package com.smash.hit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class SmashHitApplication {

	public static void main(String[] args) {
		SpringApplication.run(SmashHitApplication.class, args);
	}

}
