package com.eduardo.tipo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication(scanBasePackages = {"com.eduardo.tipo","com.eduardo.commonp"})
public class MsvTipoApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsvTipoApplication.class, args);
	}

}
