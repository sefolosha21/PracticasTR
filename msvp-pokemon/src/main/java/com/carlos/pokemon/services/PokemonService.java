package com.carlos.pokemon.services;

import com.carlos.commonp.dto.PokemonRequest;
import com.carlos.commonp.dto.PokemonResponse;
import com.carlos.commonp.services.CommonService;

public interface PokemonService extends CommonService<PokemonRequest, PokemonResponse>{

boolean tipoIsPresent(Long id);

boolean regionIsPresent(Long id);

boolean movimientoIsPresent(Long id);

void actualizarEvolucion(Long idPokemon, Long idEvolucion);

}
