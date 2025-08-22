package com.eduardo.region.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.eduardo.commonp.controllers.CommonController;
import com.eduardo.commonp.dto.RegionRequest;
import com.eduardo.commonp.dto.RegionResponse;
import com.eduardo.region.services.RegionService;

@RestController
public class RegionController extends CommonController<RegionRequest, RegionResponse, RegionService>{

	public RegionController(RegionService service) {
		super(service);
	}

}
