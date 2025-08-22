package com.eduardo.movimiento.services;

import com.eduardo.commonp.dto.MovimientoRequest;
import com.eduardo.commonp.dto.MovimientoResponse;
import com.eduardo.commonp.services.CommonService;

public interface MovimientoService extends CommonService<MovimientoRequest, MovimientoResponse>{
	boolean tipoIsPresent(Long id);
}
