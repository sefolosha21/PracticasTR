package com.carlos.pokemon.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.carlos.commonp.configuration.FeignClientConfig;
import com.carlos.commonp.dto.RegionResponse;

@FeignClient(name = "msv-region", configuration=FeignClientConfig.class)
public interface RegionClient {
	
	@GetMapping("/{id}")
	RegionResponse getRegionById(@PathVariable Long id);

}
