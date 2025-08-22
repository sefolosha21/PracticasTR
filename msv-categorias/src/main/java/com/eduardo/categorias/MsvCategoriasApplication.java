package com.eduardo.categorias;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = {"com.eduardo.categorias","com.eduardo.commons"})
@EnableFeignClients
public class MsvCategoriasApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsvCategoriasApplication.class, args);
	}

}
