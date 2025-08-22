package com.eduardo.proveedores.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.eduardo.commons.controllers.CommonController;
import com.eduardo.commons.dto.ProveedorRequest;
import com.eduardo.commons.dto.ProveedorResponse;
import com.eduardo.proveedores.services.ProveedorService;


@RestController
public class ProveedorController extends CommonController<ProveedorRequest, ProveedorResponse, ProveedorService>{

	public ProveedorController(ProveedorService service) {
		super(service);
	}
}
