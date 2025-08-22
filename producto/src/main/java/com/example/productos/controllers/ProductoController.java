package com.example.productos.controllers;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.productos.dto.ProductoRequest;
import com.example.productos.dto.ProductoResponse;
import com.example.productos.services.ProductoService;

@RestController
@RequestMapping("/api/productos")
public class ProductoController extends CommonController<ProductoRequest, ProductoResponse, ProductoService>{

	public ProductoController(ProductoService service) {
		super(service);
	}
	
}
