package com.example.productos.mappers;

import org.springframework.stereotype.Component;

import com.example.productos.dto.CategoriaRequest;
import com.example.productos.dto.CategoriaResponse;
import com.example.productos.entities.Categoria;

@Component
public class CategoriaMapper {
	public Categoria requestToEntity(CategoriaRequest request) {
		if (request == null) {
			return null;
		}
		Categoria categoria = new Categoria();
		categoria.setNombre(request.nombre());
		categoria.setDescripcion(request.descripcion());
		return categoria;
	}
	
	public CategoriaResponse entityToResponse(Categoria entity) {
		if (entity == null) {
			return null;
		}
		CategoriaResponse response = new CategoriaResponse(
				entity.getId(),
				entity.getNombre(),
				entity.getDescripcion());
		
		return response;
		
	}

}
