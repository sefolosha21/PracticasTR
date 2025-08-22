package com.eduardo.pokemon.mappers;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.eduardo.commonp.dto.MovimientoResponse;
import com.eduardo.commonp.dto.PokemonRequest;
import com.eduardo.commonp.dto.PokemonResponse;
import com.eduardo.commonp.dto.RegionResponse;
import com.eduardo.commonp.dto.TipoResponse;
import com.eduardo.commonp.mappers.CommonMapper;
import com.eduardo.pokemon.clients.MovimientoClient;
import com.eduardo.pokemon.clients.RegionClient;
import com.eduardo.pokemon.clients.TipoClient;
import com.eduardo.pokemon.entities.Movimiento;
import com.eduardo.pokemon.entities.Pokemon;
import com.eduardo.pokemon.entities.Region;
import com.eduardo.pokemon.entities.Tipo;
import com.eduardo.pokemon.repositories.PokemonRepository;

@Component
public class PokemonMapper extends CommonMapper<PokemonRequest, PokemonResponse, Pokemon>{

	private MovimientoClient movimientoClient;
	
	private RegionClient regionClient;
	
	private TipoClient tipoClient;

	
	private final PokemonRepository repository;






 public PokemonMapper(MovimientoClient movimientoClient, RegionClient regionClient, TipoClient tipoClient,
			PokemonRepository repository) {
		this.movimientoClient = movimientoClient;
		this.regionClient = regionClient;
		this.tipoClient = tipoClient;
		this.repository = repository;
	}
 public Pokemon requestToEntity(PokemonRequest request) {
	 if(request == null) {
		 return null;
	
 }
	 Pokemon pokemon = new Pokemon();
	 pokemon.setNombre(request.nombre());
	 pokemon.setAtaque(request.ataque());
	 pokemon.setDefensa(request.defensa());
	 pokemon.setVelocidad(request.velocidad());
	 Set<Tipo> tipos = new HashSet<>();
	 request.idTipos().forEach(id ->  {
		 Tipo tipo = this.tipoResponseToTipo(tipoClient.getTipoById(id));
		 tipos.add(tipo);
	 });
	 Set<Region> regiones = new HashSet<>();
		request.idRegiones().forEach(id -> {
		Region region = this.regionResponseToRegion(regionClient.getRegionById(id));
		regiones.add(region);
		}); 
	 Set<Movimiento> movimientos = new HashSet<>();
	 request.idMovimientos().forEach(id -> {
		 Movimiento movimiento = this.movimientoResponseToMovimiento(movimientoClient.getMovimientoById(id));
		 movimientos.add(movimiento);
	 });
	pokemon.setIdTipos(tipos);
	pokemon.setIdRegiones(regiones);
	pokemon.setIdMovimientos(movimientos);
	
 
	 
	 return pokemon;
 }

 @Override
 public PokemonResponse entityToResponse(Pokemon entity) {
	 if(entity == null) {
		 
		 
			return null;
 }
 
	 Set<String> tipos = entity.getIdTipos().stream()
	            .map(Tipo::getNombre)
	            .collect(Collectors.toSet());

	    Set<String> regiones = entity.getIdRegiones().stream()
	            .map(Region::getNombre)
	            .collect(Collectors.toSet());

	    Set<String> movimientos = entity.getIdMovimientos().stream()
	            .map(Movimiento::getNombre)
	            .collect(Collectors.toSet());

	    String nombreEvolucion = null;
	    if (entity.getIdEvolucion() != null) {
	        nombreEvolucion = repository.findById(entity.getIdEvolucion())
	                .map(Pokemon::getNombre)
	                .orElse(null);
	    }

	    return new PokemonResponse(
	            entity.getId(),
	            entity.getNombre(),
	            entity.getAtaque(),
	            entity.getDefensa(),
	            entity.getVelocidad(),
	            tipos,
	            regiones,
	            movimientos,
	            nombreEvolucion
	    );
	   

 }
 
 private Tipo tipoResponseToTipo(TipoResponse tipoResponse) {
	 if(tipoResponse == null) {
		 return null;
	 }
	 Tipo tipo = new Tipo();
	 tipo.setId(tipoResponse.id());
	 tipo.setNombre(tipoResponse.nombre());
	 return tipo;
 }
 private Region regionResponseToRegion(RegionResponse regionResponse ) {
	 if(regionResponse == null) {
		 return null;
	 }
	 Region region = new Region();
	 region.setId(regionResponse.id());
	 region.setNombre(regionResponse.nombre());
	 return region;
 }
 private Movimiento movimientoResponseToMovimiento(MovimientoResponse movimientoResponse) {
	 if(movimientoResponse == null) {
		 return null;
	 }
	 Movimiento movimiento = new Movimiento();
	 movimiento.setId(movimientoResponse.id());
	 movimiento.setNombre(movimientoResponse.nombre());
	 movimiento.setPuntosPoder(movimiento.getPuntosPoder());
	 return movimiento;
 
 
 
 }}

 /*
 public PokemonResponse entityToResponse(Pokemon entity) {
	 
	 if(entity == null) {
		 
	 
	return null;
 }
	 
	 Set<Tipo> tipos = entity.getTipos().stream()
			 .map(Tipo::getNombre)
			 .collect(Collectors.toSet());
	 
	 Set<Region regiones = entity.getRegiones().stream()
			 .map(Region::getNombre)
			 .collect(Collectors.toSet());
	 
	 Set<String> movimientos = entity.getMovimientos().stream()
			 .map(Movimiento::getNombre)
			 .collect(Collectors.toSet());
	 String nombreEvolucion = null;
	 if(entity.getIdEvolucion() != null) {
		 nombreEvolucion = repository.findById(entity.getIdEvolucion())
				 .map(Pokemon::getNombre).orElse(null);
	 }


	
PokemonResponse pokemon = new PokemonResponse(
		entity.getId(),
		entity.getNombre(),
		entity.getAtaque(),
		entity.getDefensa(),
		entity.getVelocidad(),
		tipos,
		regiones,
		movimientos,
		nombreEvolucion
			);
		return pokemon;

 }
 
 private Tipo tipoResponseToTipo(TipoResponse tipoResponse) {
	 if(tipoResponse == null) {
		 return null;
	 }
	 Tipo tipo = new Tipo();
	 tipo.setId(tipoResponse.id());
	 tipo.setNombre(tipoResponse.nombre());
	 return tipo;
 }
 private Region regionResponseToRegion(RegionResponse regionResponse ) {
	 if(regionResponse == null) {
		 return null;
	 }
	 Region region = new Region();
	 region.setId(regionResponse.id());
	 region.setNombre(regionResponse.nombre());
	 return region;
 }
 private Movimiento movimientoResponseToMovimiento(MovimientoResponse movimientoResponse) {
	 if(movimientoResponse == null) {
		 return null;
	 }
	 Movimiento movimiento = new Movimiento();
	 movimiento.setId(movimientoResponse.id());
	 movimiento.setNombre(movimientoResponse.nombreMovimiento());
	 movimiento.setPuntosPoder(movimiento.getPuntosPoder());
	 return movimiento;
 }
 
}*/