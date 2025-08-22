package com.eduardo.commonp.dto;

import java.util.Set;

public record PokemonResponse(
		Long id,
		String nombre,
		Short ataque,
		Short defensa,
		Short velocidad,
		Set<String>tipos,
		Set<String>regiones,
		Set<String>movimientos,
		String idEvolucion) {
}
