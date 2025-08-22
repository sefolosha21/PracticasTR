package com.carlos.pokemon.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.carlos.commonp.configuration.FeignClientConfig;
import com.carlos.commonp.dto.MovimientoResponse;

@FeignClient(name = "msv-movimiento", configuration=FeignClientConfig.class)
public interface MovimientoClient {
	
	@GetMapping("/{id}")
	MovimientoResponse getMovimientoById(@PathVariable Long id);

}
