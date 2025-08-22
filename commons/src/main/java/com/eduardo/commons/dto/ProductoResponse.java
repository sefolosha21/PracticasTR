package com.eduardo.commons.dto;

import java.util.Set;

public record ProductoResponse(
		Long id,
		String nombre,
		String descripcion,
		Double precio,
		Integer stock,
		String idCategoria,
		Set<String>proveedores
		) {
}
