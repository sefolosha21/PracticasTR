package com.eduardo.categorias.controllers;
import org.springframework.web.bind.annotation.RestController;

import com.eduardo.categorias.services.CategoriaService;
import com.eduardo.commons.controllers.CommonController;
import com.eduardo.commons.dto.CategoriaRequest;
import com.eduardo.commons.dto.CategoriaResponse;



@RestController
public class CategoriaController extends CommonController<CategoriaRequest, CategoriaResponse, CategoriaService>{

	public CategoriaController(CategoriaService service) {
		super(service);
	}

}
