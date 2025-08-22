package com.eduardo.productos.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.eduardo.commons.configuration.FeignClientConfig;
import com.eduardo.commons.dto.ProveedorResponse;

@FeignClient(name = "msv-proveedores", configuration = FeignClientConfig.class)
public interface ProveedorClient {
	
	@GetMapping("/{id}")
	ProveedorResponse getProveedorById(@PathVariable Long id);

}
