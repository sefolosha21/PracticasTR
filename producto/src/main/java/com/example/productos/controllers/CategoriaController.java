package com.example.productos.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.productos.dto.CategoriaRequest;
import com.example.productos.dto.CategoriaResponse;
import com.example.productos.services.CategoriaService;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController extends CommonController<CategoriaRequest, CategoriaResponse, CategoriaService>{

	public CategoriaController(CategoriaService service) {
		super(service);
	}

}
