package com.example.springboot_modulith;

import org.springframework.boot.SpringApplication;

public class TestSpringbootModulithApplication {

	public static void main(String[] args) {
		SpringApplication.from(SpringbootModulithApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
