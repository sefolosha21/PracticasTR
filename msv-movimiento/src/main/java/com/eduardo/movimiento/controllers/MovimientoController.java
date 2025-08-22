package com.eduardo.movimiento.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.eduardo.commonp.controllers.CommonController;
import com.eduardo.commonp.dto.MovimientoRequest;
import com.eduardo.commonp.dto.MovimientoResponse;
import com.eduardo.movimiento.services.MovimientoService;

@RestController
public class MovimientoController extends CommonController<MovimientoRequest, MovimientoResponse, MovimientoService> {

	public MovimientoController(MovimientoService service) {
		super(service);
	}
	
	@GetMapping("/id-tipo/{id}")
	public boolean tipoIsPresent(@PathVariable Long id){
		return service.tipoIsPresent(id);
		
	}
	

}
