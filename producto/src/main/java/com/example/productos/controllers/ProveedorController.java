package com.example.productos.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.productos.dto.ProveedorRequest;
import com.example.productos.dto.ProveedorResponse;
import com.example.productos.services.ProveedorService;


@RestController
@RequestMapping("/api/proveedores")
public class ProveedorController extends CommonController<ProveedorRequest, ProveedorResponse, ProveedorService>{

	public ProveedorController(ProveedorService service) {
		super(service);
	}
}
