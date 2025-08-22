package com.eduardo.pokemon.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.eduardo.pokemon.entities.Pokemon;

import feign.Param;

@Repository
public interface PokemonRepository extends JpaRepository<Pokemon, Long>{

	@Query(nativeQuery = true, value="SELECT COUNT(*) FROM TIPOS WHERE ID = :idTipo")
    int existsByIdTipo(@Param("idTipo") Long id);

    @Query(nativeQuery = true, value="SELECT COUNT(*) FROM REGION WHERE ID = :idRegion")
    int existsByIdRegion(@Param("idRegion") Long id);

    @Query(nativeQuery = true, value="SELECT COUNT(*) FROM MOVIMIENTO WHERE ID = :idMovimiento")
    int existsByIdMovimiento(@Param("idMovimiento") Long id);
    
    boolean existsByIdEvolucion (Long idEvolucion);
}
