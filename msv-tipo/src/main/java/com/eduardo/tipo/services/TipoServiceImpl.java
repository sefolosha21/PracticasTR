package com.eduardo.tipo.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eduardo.commonp.dto.TipoRequest;
import com.eduardo.commonp.dto.TipoResponse;
import com.eduardo.tipo.entities.Tipo;
import com.eduardo.tipo.mappers.TipoMapper;
import com.eduardo.tipo.repositories.TipoRepository;

@Service
public class TipoServiceImpl implements TipoService{
	
	private final TipoRepository repository;
	private final TipoMapper mapper;
	//private final PokemonClient pokemonClient;
	
	
	
	public TipoServiceImpl(TipoRepository repository, TipoMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
		//this.pokemonClient = pokemonClient;
	}

	@Override
	@Transactional(readOnly = true)
	public List<TipoResponse>listar(){
		return repository.findAll().stream().map(mapper::entityToResponse).toList();
	}
	
	@Override
	@Transactional(readOnly = true)
	public TipoResponse obtenerPorId(Long id) {
		// TODO Auto-generated method stub
		return mapper.entityToResponse(repository.findById(id).orElseThrow());
	}

	@Override
	@Transactional
	public TipoResponse insertar(TipoRequest request) {
		// TODO Auto-generated method stub
		return mapper.entityToResponse(repository.save(mapper.requestToEntity(request)));
				
	}

	@Override
	@Transactional
	public TipoResponse actualizar(TipoRequest request, Long id) {
		Tipo tipo = repository.findById(id).orElseThrow();
		tipo.setNombre(request.nombre());
		return mapper.entityToResponse(repository.save(tipo));
	}

	@Override
	public TipoResponse eliminar(Long id) {
		Tipo tipo = repository.findById(id).orElseThrow();
		repository.deleteById(id);
		return mapper.entityToResponse(tipo);
	}

}
