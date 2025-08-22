package com.eduardo.pokemon.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.eduardo.commonp.controllers.CommonController;
import com.eduardo.commonp.dto.PokemonRequest;
import com.eduardo.commonp.dto.PokemonResponse;
import com.eduardo.pokemon.services.PokemonService;

@RestController
public class PokemonController extends CommonController<PokemonRequest, PokemonResponse, PokemonService>{

	public PokemonController(PokemonService service) {
		super(service);
	}
	
	@GetMapping("/id-tipo/{id}")
	public boolean tipoIsPresent(@PathVariable Long id) {
		return service.tipoIsPresent(id);
	}
	
	
	@GetMapping("/id-region/{id}")
	public boolean regionIsPresent(@PathVariable Long id) {
		return service.regionIsPresent(id);
	}
	
	@GetMapping("/id-movimiento/{id}")
	public boolean movimientoIsPresent(@PathVariable Long id) {
		return service.movimientoIsPresent(id);
	}
	
	
	@PatchMapping("/id-pokemon/{idPokemon}/id-evolucion/{idEvolucion}")
    public ResponseEntity<Void> actualizarEvolucion(@PathVariable Long idPokemon, @PathVariable Long idEvolucion) {
        service.actualizarEvolucion(idPokemon, idEvolucion);
        return ResponseEntity.noContent().build();
	}
	
	

}
