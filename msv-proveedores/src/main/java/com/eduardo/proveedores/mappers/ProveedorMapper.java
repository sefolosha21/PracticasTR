package com.eduardo.proveedores.mappers;

import org.springframework.stereotype.Component;

import com.eduardo.commons.dto.ProveedorRequest;
import com.eduardo.commons.dto.ProveedorResponse;
import com.eduardo.commons.mappers.CommonMapper;
import com.eduardo.proveedores.entities.Proveedor;


@Component
public class ProveedorMapper extends CommonMapper<ProveedorRequest, ProveedorResponse, Proveedor>{
	
	public Proveedor requestToEntity(ProveedorRequest request) {
		if (request == null) {
			return null;
		}
		Proveedor proveedor = new Proveedor();
		proveedor.setNombre(request.nombre());
		proveedor.setDireccion(request.direccion());
		return proveedor;
	}
	
	public ProveedorResponse entityToResponse(Proveedor entity) {
		if (entity == null) {
			return null;
		}
		ProveedorResponse response = new ProveedorResponse(
				entity.getId(),
				entity.getNombre(),
				entity.getDireccion());
		
		return response;
	}

}
