package com.eduardo.pokemon.services;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eduardo.commonp.dto.MovimientoResponse;
import com.eduardo.commonp.dto.PokemonRequest;
import com.eduardo.commonp.dto.PokemonResponse;
import com.eduardo.commonp.dto.RegionResponse;
import com.eduardo.commonp.dto.TipoResponse;
import com.eduardo.commonp.exceptions.EntidadRelacionadaException;
import com.eduardo.pokemon.clients.MovimientoClient;
import com.eduardo.pokemon.clients.RegionClient;
import com.eduardo.pokemon.clients.TipoClient;
import com.eduardo.pokemon.entities.Movimiento;
import com.eduardo.pokemon.entities.Pokemon;
import com.eduardo.pokemon.entities.Region;
import com.eduardo.pokemon.entities.Tipo;
import com.eduardo.pokemon.mappers.PokemonMapper;
import com.eduardo.pokemon.repositories.PokemonRepository;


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
			movimiento.setNombre(response.nombre());
			movimiento.setPuntosPoder(response.puntosPoder());
			movimientos.add(movimiento);
			
		});
		
		pokemon.setIdTipos(tipos);
		pokemon.setIdRegiones(regiones);
		pokemon.setIdMovimientos(movimientos);
		
		
		return mapper.entityToResponse(repository.save(pokemon));
	}

	@Override
	@Transactional
	public PokemonResponse eliminar(Long id) {
		 Pokemon pokemon = repository.findById(id)
		            .orElseThrow();
		 if (repository.existsByIdEvolucion(id)) {
		        throw new EntidadRelacionadaException("No se puede eliminar el Pokémon porque otros Pokémon dependen de su evolución.");
		    }
		  
		 repository.deleteById(id);

		 return mapper.entityToResponse(pokemon);


	}

	@Override
	@Transactional(readOnly = true)
	public boolean tipoIsPresent(Long id) {
		return repository.existsByIdTipo(id) >0;
	}

	@Override
	@Transactional(readOnly = true)
	public boolean regionIsPresent(Long id) {
		return repository.existsByIdRegion(id) >0;
	}

	@Override
	@Transactional(readOnly = true)
	public boolean movimientoIsPresent(Long id) {
		return repository.existsByIdMovimiento(id)>0;
	}

	@Override
	@Transactional
	public void actualizarEvolucion(Long idPokemon, Long idEvolucion) {
	    // Verificar que ambos Pokémon existen
	    Pokemon pokemon = repository.findById(idPokemon)
	            .orElseThrow(() -> new EntidadRelacionadaException("El Pokémon con ID " + idPokemon + " no existe"));

	    Pokemon evolucion = repository.findById(idEvolucion)
	            .orElseThrow(() -> new EntidadRelacionadaException("El Pokémon de evolución con ID " + idEvolucion + " no existe"));

	    // No pueden ser el mismo Pokémon
	    if (idPokemon.equals(idEvolucion)) {
	        throw new EntidadRelacionadaException("Un Pokémon no puede evolucionar a sí mismo");
	    }

	    //  Verificar que no haya ciclos evolutivos
	    if (hayCicloEvolutivo(idEvolucion, idPokemon)) {
	        throw new EntidadRelacionadaException("No se puede crear evolución circular");
	    }

	    // ️ Guardar la evolución
	    pokemon.setIdEvolucion(idEvolucion);
	    repository.save(pokemon);
	}

	/**
	 * Verifica si establecer la evolución crearía un ciclo.
	 */
	private boolean hayCicloEvolutivo(Long idActual, Long idBuscado) {
	    Pokemon actual = repository.findById(idActual).orElse(null);

	    while (actual != null && actual.getIdEvolucion() != null) {
	        if (actual.getIdEvolucion().equals(idBuscado)) {
	            return true; // Se encontró un ciclo
	        }
	        actual = repository.findById(actual.getIdEvolucion()).orElse(null);
	    }
	    return false;
	    
	    
	    
	}
	
	
}