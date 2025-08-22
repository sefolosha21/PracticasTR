package com.eduardo.pokemon;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication(scanBasePackages = {"com.eduardo.pokemon","com.eduardo.commonp"})
public class MsvPokemonApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsvPokemonApplication.class, args);
	}

}
