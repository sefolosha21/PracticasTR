package com.carlos.pokemon.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.carlos.pokemon.entities.Pokemon;

@Repository
public interface PokemonRepository extends JpaRepository<Pokemon, Long>{

	boolean existsByTiposId(Long idTipo);
	
	boolean existsByRegionesId(Long idRegion);
	
	boolean existsByMovimientos_Id(Long idMovimiento);
}
