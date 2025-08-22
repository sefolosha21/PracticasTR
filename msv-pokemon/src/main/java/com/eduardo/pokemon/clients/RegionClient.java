package com.eduardo.pokemon.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.eduardo.commonp.dto.RegionResponse;

@FeignClient(name = "msv-region")
public interface RegionClient {
	
	@GetMapping("/{id}")
	RegionResponse getRegionById(@PathVariable Long id);

}
