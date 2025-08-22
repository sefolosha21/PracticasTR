package com.eduardo.commonp.dto;

public record MovimientoResponse(
		Long id,
		String nombre,
		Short puntosPoder,
		TipoResponse idTipo) {
}
