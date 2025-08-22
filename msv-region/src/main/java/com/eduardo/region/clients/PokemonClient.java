package com.eduardo.region.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.eduardo.commonp.configuration.FeignClientConfig;

@FeignClient(name = "msv-pokemon", configuration = FeignClientConfig.class)
public interface PokemonClient {
	
	@GetMapping("/id-pokemon/{id}")
	boolean pokemonIsPresent(@PathVariable Long id);
}
