package com.eduardo.pokemon.services;

import com.eduardo.commonp.dto.PokemonRequest;
import com.eduardo.commonp.dto.PokemonResponse;
import com.eduardo.commonp.services.CommonService;

public interface PokemonService extends CommonService<PokemonRequest, PokemonResponse>{
	
    boolean tipoIsPresent (Long id);
	
	boolean regionIsPresent (Long id);
	
	boolean movimientoIsPresent (Long id);
	
	void actualizarEvolucion(Long idPokemon, Long idEvolucion);

}
