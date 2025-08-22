package com.eduardo.productos.services;

import com.eduardo.commons.dto.ProductoRequest;
import com.eduardo.commons.dto.ProductoResponse;
import com.eduardo.commons.services.CommonService;

public interface ProductoService extends CommonService<ProductoRequest, ProductoResponse>{
	
	boolean categoriaIsPresent (Long id);
	
	boolean proveedorIsPresent (Long id);
	
}
