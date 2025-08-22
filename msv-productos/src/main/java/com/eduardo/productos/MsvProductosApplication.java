package com.eduardo.productos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication(scanBasePackages = {"com.eduardo.productos","com.eduardo.commons"})
public class MsvProductosApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsvProductosApplication.class, args);
	}

}
