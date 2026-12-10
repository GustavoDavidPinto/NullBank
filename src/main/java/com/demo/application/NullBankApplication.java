package com.demo.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.demo")
public class NullBankApplication {

	public static void main(String[] args) {
		SpringApplication.run(NullBankApplication.class, args);
	}

}
