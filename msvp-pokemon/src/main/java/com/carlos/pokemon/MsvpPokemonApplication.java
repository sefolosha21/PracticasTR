package com.carlos.pokemon;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication(scanBasePackages = {"com.carlos.pokemon","com.carlos.commonp"})
public class MsvpPokemonApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsvpPokemonApplication.class, args);
	}

}
