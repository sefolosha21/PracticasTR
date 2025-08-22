package com.carlos.pokemon.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.carlos.commonp.configuration.FeignClientConfig;
import com.carlos.commonp.dto.TipoResponse;

@FeignClient(name = "msv-tipo", configuration=FeignClientConfig.class)
public interface TipoClient {
	
	@GetMapping("/{id}")
	TipoResponse getTipoById(@PathVariable Long id);

}
