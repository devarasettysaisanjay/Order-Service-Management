package com.example.orderprocessmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class OrderprocessmanagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderprocessmanagementApplication.class, args);
	}

}
