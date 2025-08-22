package com.eduardo.categorias.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.eduardo.commons.configuration.FeignClientConfig;

@FeignClient(name = "msv-productos", configuration = FeignClientConfig.class)
public interface ProductoClient {

	@GetMapping("/id-categoria/{id}")
	boolean categoriaIsPresent(@PathVariable Long id);
}
