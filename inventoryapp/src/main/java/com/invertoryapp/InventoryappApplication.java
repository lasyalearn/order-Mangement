package com.invertoryapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients("com.invertoryapp.service")
@SpringBootApplication
public class InventoryappApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryappApplication.class, args);
	}

}
