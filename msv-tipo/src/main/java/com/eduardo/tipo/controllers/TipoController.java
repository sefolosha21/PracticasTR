package com.eduardo.tipo.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.eduardo.commonp.controllers.CommonController;
import com.eduardo.commonp.dto.TipoRequest;
import com.eduardo.commonp.dto.TipoResponse;
import com.eduardo.tipo.services.TipoService;


@RestController
public class TipoController extends CommonController<TipoRequest, TipoResponse, TipoService>{

	public TipoController(TipoService service) {
		super(service);
	}
	
}
