package com.eduardo.proveedores;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication(scanBasePackages = {"com.eduardo.proveedores","com.eduardo.commons"})
public class MsvProveedoresApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsvProveedoresApplication.class, args);
	}

}
