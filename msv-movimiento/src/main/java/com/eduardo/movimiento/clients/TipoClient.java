package com.eduardo.movimiento.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.eduardo.commonp.configuration.FeignClientConfig;
import com.eduardo.commonp.dto.TipoResponse;


@FeignClient(name = "msv-tipo", configuration = FeignClientConfig.class)
public interface TipoClient {
	
	@GetMapping("/{id}")
	TipoResponse getTipoById(@PathVariable Long id);
	
	@GetMapping("/id-tipo/{id}")
	boolean tipoIsPresen(@PathVariable Long id);

}
