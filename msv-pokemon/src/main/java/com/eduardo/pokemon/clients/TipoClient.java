package com.eduardo.pokemon.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.eduardo.commonp.dto.TipoResponse;

@FeignClient(name = "msv-tipo")
public interface TipoClient {
	
	@GetMapping("/{id}")
	TipoResponse getTipoById(@PathVariable Long id);

}
