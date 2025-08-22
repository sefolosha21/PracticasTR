package com.example.productos.mappers;

import org.springframework.stereotype.Component;

import com.example.productos.dto.ProveedorRequest;
import com.example.productos.dto.ProveedorResponse;
import com.example.productos.entities.Proveedor;

@Component
public class ProveedorMapper {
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
