package com.eduardo.tipo.mappers;

import org.springframework.stereotype.Component;

import com.eduardo.commonp.dto.TipoRequest;
import com.eduardo.commonp.dto.TipoResponse;
import com.eduardo.commonp.mappers.CommonMapper;
import com.eduardo.tipo.entities.Tipo;

@Component
public class TipoMapper extends CommonMapper<TipoRequest, TipoResponse, Tipo>{
	
	public Tipo requestToEntity(TipoRequest request) {
		if(request == null) {
			return null;
		}
		Tipo tipo = new Tipo();
		tipo.setNombre(request.nombre());
		return tipo;
		
	}
	
	public TipoResponse entityToResponse (Tipo entity) {
		if(entity == null) {
			return null;
		}
		TipoResponse response = new TipoResponse(
				entity.getId(),
				entity.getNombre()
				);
		return response;
		
	}

}
