package com.eduardo.region.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eduardo.commonp.dto.RegionRequest;
import com.eduardo.commonp.dto.RegionResponse;
import com.eduardo.region.entities.Region;
import com.eduardo.region.mappers.RegionMapper;
import com.eduardo.region.repositories.RegionRepository;

@Service
public class RegionServiceImpl implements RegionService{
	
	private final RegionRepository repository;
	private final RegionMapper mapper;
	//private final PokemonClient pokemonClient;
	
	public RegionServiceImpl(RegionRepository repository, RegionMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
		//this.pokemonClient = pokemonClient;
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<RegionResponse>listar(){
		return repository.findAll().stream().map(mapper::entityToResponse).toList();
	}
	
	@Override
	@Transactional(readOnly = true)
	public RegionResponse obtenerPorId(Long id) {
		// TODO Auto-generated method stub
		return mapper.entityToResponse(repository.findById(id).orElseThrow());
	}

	@Override
	@Transactional
	public RegionResponse insertar(RegionRequest request) {
		// TODO Auto-generated method stub
		return mapper.entityToResponse(repository.save(mapper.requestToEntity(request)));
				
	}

	@Override
	@Transactional
	public RegionResponse actualizar(RegionRequest request, Long id) {
		Region region = repository.findById(id).orElseThrow();
		region.setNombre(request.nombre());
		return mapper.entityToResponse(repository.save(region));
	}

	@Override
	public RegionResponse eliminar(Long id) {
		Region region = repository.findById(id).orElseThrow();
		repository.deleteById(id);
		return mapper.entityToResponse(region);
	}
	

}
