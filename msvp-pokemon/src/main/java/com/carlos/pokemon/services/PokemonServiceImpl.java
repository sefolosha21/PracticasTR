package com.carlos.pokemon.services;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.carlos.commonp.dto.MovimientoResponse;
import com.carlos.commonp.dto.PokemonRequest;
import com.carlos.commonp.dto.PokemonResponse;
import com.carlos.commonp.dto.RegionResponse;
import com.carlos.commonp.dto.TipoResponse;
import com.carlos.pokemon.clients.MovimientoClient;
import com.carlos.pokemon.clients.RegionClient;
import com.carlos.pokemon.clients.TipoClient;
import com.carlos.pokemon.entities.Movimiento;
import com.carlos.pokemon.entities.Pokemon;
import com.carlos.pokemon.entities.Region;
import com.carlos.pokemon.entities.Tipo;
import com.carlos.pokemon.mappers.PokemonMapper;
import com.carlos.pokemon.repositories.PokemonRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class PokemonServiceImpl implements PokemonService{
	
	private final PokemonRepository repository;
	
	private final PokemonMapper mapper;
	
	private final TipoClient tipoClient;
	
	private final RegionClient regionClient;
	
	private final MovimientoClient movimientoClient;
	

	

	public PokemonServiceImpl(PokemonRepository repository, PokemonMapper mapper, TipoClient tipoClient,
			RegionClient regionClient, MovimientoClient movimientoClient) {
		this.repository = repository;
		this.mapper = mapper;
		this.tipoClient = tipoClient;
		this.regionClient = regionClient;
		this.movimientoClient = movimientoClient;
	}

	@Override
	@Transactional(readOnly = true)
	public List<PokemonResponse> listar() {
		return repository.findAll().stream()
				.map(mapper::entityToResponse).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public PokemonResponse obtenerPorId(Long id) {
		return mapper.entityToResponse(repository.findById(id).orElseThrow());
	}

	@Override
	@Transactional
	public PokemonResponse insertar(PokemonRequest request) {
		return mapper.entityToResponse(repository.save(mapper.requestToEntity(request)));
	}

	@Override
	@Transactional
	public PokemonResponse actualizar(PokemonRequest request, Long id) {
		Pokemon pokemon = repository.findById(id).orElseThrow();
		pokemon.setNombre(request.nombre());
		pokemon.setAtaque(request.ataque());
		pokemon.setDefensa(request.defensa());
		pokemon.setVelocidad(request.velocidad());
		Set<Tipo> tipos = new HashSet<>();
		request.idTipos().forEach(idTip ->{
			TipoResponse response = tipoClient.getTipoById(idTip);
			Tipo tipo = new Tipo();
			tipo.setId(response.id());
			tipo.setNombre(response.nombre());
			tipos.add(tipo);
		});
		Set<Region> regiones = new HashSet<>();
		request.idRegiones().forEach(idReg ->{
			RegionResponse response = regionClient.getRegionById(idReg);
			Region region = new Region();
			region.setId(response.id());
			region.setNombre(response.nombre());
			regiones.add(region);
			
		});
		Set<Movimiento> movimientos = new HashSet<>();
		request.idMovimientos().forEach(idMov ->{
			MovimientoResponse response = movimientoClient.getMovimientoById(idMov);
			Movimiento movimiento = new Movimiento();
			movimiento.setId(response.id());
			movimiento.setNombre(response.nombreMovimiento());
			movimiento.setPuntosPoder(response.puntosMovimiento());
			movimientos.add(movimiento);
			
		});
		
		pokemon.setTipos(tipos);
		pokemon.setRegiones(regiones);
		pokemon.setMovimientos(movimientos);
		
		
		return mapper.entityToResponse(repository.save(pokemon));
	}

	@Override
	@Transactional
	public PokemonResponse eliminar(Long id) {
		Pokemon pokemon = repository.findById(id).orElseThrow();
		repository.deleteById(id);
		return mapper.entityToResponse(pokemon);
	}

	@Override
	public boolean tipoIsPresent(Long id) {
		return repository.existsByTiposId(id);
	}

	@Override
	public boolean regionIsPresent(Long id) {
		return repository.existsByRegionesId(id);
	}

	@Override
	public boolean movimientoIsPresent(Long id) {
		return repository.existsByMovimientos_Id(id);
	}

	@Override
	@Transactional
	public void actualizarEvolucion(Long idPokemon, Long idEvolucion) {
		Pokemon pokemon = repository.findById(idPokemon)
				.orElseThrow(() -> new EntityNotFoundException("El pokemon a evolucionar (id: " + idPokemon + ") no existe."));
		Pokemon evolucion = repository.findById(idEvolucion)
				.orElseThrow(() -> new EntityNotFoundException("El pokemon de destino de la evolucion (id: "+ idEvolucion + ") no existe."));
		if(idPokemon.equals(idEvolucion)) {
			throw new IllegalArgumentException("Ciclo de evolucion detectado: " + evolucion.getNombre() + ".");
			
		}
		pokemon.setIdEvolucion(idEvolucion);
		repository.save(pokemon);
	}

	
	
	
}