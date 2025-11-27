package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"com.example.demo", "com.example.organizers"})
@EnableJpaRepositories(basePackages = "com.example.organizers.repo")
@EntityScan(basePackages = "com.example.organizers.model")
public class RagirApplication {

	public static void main(String[] args) {
		SpringApplication.run(RagirApplication.class, args);
	}

}
