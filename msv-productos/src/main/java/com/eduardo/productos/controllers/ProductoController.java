package com.eduardo.productos.controllers;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.eduardo.commons.controllers.CommonController;
import com.eduardo.commons.dto.ProductoRequest;
import com.eduardo.commons.dto.ProductoResponse;
import com.eduardo.productos.services.ProductoService;

@RestController
public class ProductoController extends CommonController<ProductoRequest, ProductoResponse, ProductoService>{

	public ProductoController(ProductoService service) {
		super(service);
	}
	
	
	@GetMapping("/id-categoria/{id}")
	public boolean categoriaIsPresent(@PathVariable Long id) {
		return service.categoriaIsPresent(id);
	}
	
	
	@GetMapping("/id-proveedor/{id}")
	public boolean proveedorIsPresent(@PathVariable Long id) {
		return service.proveedorIsPresent(id);
	}
	
}
