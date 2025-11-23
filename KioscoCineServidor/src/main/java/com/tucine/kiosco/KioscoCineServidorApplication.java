package com.tucine.kiosco;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class KioscoCineServidorApplication {
	public static void main(String[] args) {
		SpringApplication.run(KioscoCineServidorApplication.class, args);
	}

}