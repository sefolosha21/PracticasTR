package com.eduardo.productos.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.eduardo.commons.configuration.FeignClientConfig;
import com.eduardo.commons.dto.CategoriaResponse;

@FeignClient(name = "msv-categorias", configuration = FeignClientConfig.class)
public interface CategoriaClient {
	
	@GetMapping("/{id}")
	CategoriaResponse getCategoriaById(@PathVariable Long id);

}
