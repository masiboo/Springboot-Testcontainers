package com.example.springboot_testcontainers;

import org.springframework.boot.SpringApplication;

public class TestSpringbootTestcontainersApplication {

	public static void main(String[] args) {
		SpringApplication.from(SpringbootTestcontainersApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
