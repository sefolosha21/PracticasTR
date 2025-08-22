package com.eduardo.movimiento.mappers;

import org.springframework.stereotype.Component;

import com.eduardo.commonp.dto.MovimientoRequest;
import com.eduardo.commonp.dto.MovimientoResponse;
import com.eduardo.commonp.dto.TipoResponse;
import com.eduardo.commonp.mappers.CommonMapper;
import com.eduardo.movimiento.clients.TipoClient;
import com.eduardo.movimiento.entities.Movimiento;

@Component
public class MovimientoMapper extends CommonMapper<MovimientoRequest, MovimientoResponse, Movimiento>{
	
	private TipoClient tipoClient;
	
	
	
	public MovimientoMapper(TipoClient tipoClient) {
		this.tipoClient = tipoClient;
	}



	public Movimiento requestToEntity(MovimientoRequest request) {
		if(request == null) {
			return null;
		}
		Movimiento movimiento = new Movimiento();
		movimiento.setNombre(request.nombre());
		movimiento.setPuntosPoder(request.puntosPoder());
		movimiento.setIdTipo(request.idTipo());;
		return movimiento;
		
	}
	
	
	public MovimientoResponse entityToResponse (Movimiento entity) {
		if(entity == null) {
			return null;
		}
		
		TipoResponse tipoResponse = tipoClient.getTipoById(entity.getIdTipo());
		MovimientoResponse response = new MovimientoResponse(
				entity.getId(),
				entity.getNombre(),
				entity.getPuntosPoder(),
				tipoResponse
				);
		return response;
		
	}

}
