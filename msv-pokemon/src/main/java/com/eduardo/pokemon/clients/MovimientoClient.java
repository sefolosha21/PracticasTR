package com.eduardo.pokemon.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.eduardo.commonp.dto.MovimientoResponse;

@FeignClient(name = "msv-movimiento")
public interface MovimientoClient {
	
	@GetMapping("/{id}")
	MovimientoResponse getMovimientoById(@PathVariable Long id);

}
