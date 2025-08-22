package com.eduardo.commonp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication
@EnableFeignClients
public class CommonpApplication {

	public static void main(String[] args) {
		SpringApplication.run(CommonpApplication.class, args);
	}

}
