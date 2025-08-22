package com.eduardo.categorias.mappers;

import org.springframework.stereotype.Component;

import com.eduardo.categorias.entities.Categoria;
import com.eduardo.commons.dto.CategoriaRequest;
import com.eduardo.commons.dto.CategoriaResponse;
import com.eduardo.commons.mappers.CommonMapper;



@Component
public class CategoriaMapper extends CommonMapper<CategoriaRequest, CategoriaResponse, Categoria>{
	
	public Categoria requestToEntity(CategoriaRequest request) {
		if(request == null) {
			return null;
		}
		Categoria categoria = new Categoria();
		categoria.setNombre(request.nombre());
		categoria.setDescripcion(request.descripcion());
		return categoria;
	}
	
	public CategoriaResponse entityToResponse(Categoria entity) {
		if(entity == null) {
			return null;
		}
	
		CategoriaResponse response = new CategoriaResponse(
				entity.getId(),
				entity.getNombre(),
				entity.getDescripcion()
				);
		return response;
	}
}
