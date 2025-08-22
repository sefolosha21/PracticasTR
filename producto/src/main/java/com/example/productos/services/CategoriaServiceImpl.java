package com.example.productos.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.productos.dto.CategoriaRequest;
import com.example.productos.dto.CategoriaResponse;
import com.example.productos.entities.Categoria;
import com.example.productos.mappers.CategoriaMapper;
import com.example.productos.repositories.CategoriaRepository;

@Service
public class CategoriaServiceImpl implements CategoriaService{
	
	private final CategoriaRepository repository;
	
	private final CategoriaMapper mapper;

	public CategoriaServiceImpl(CategoriaRepository repository, CategoriaMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<CategoriaResponse> listar() {
		// TODO Auto-generated method stub
		return repository.findAll().stream().map(mapper::entityToResponse).toList();
	}
	
	@Override
	@Transactional(readOnly = true)
	public CategoriaResponse obtenerPorId(Long id) {
		// TODO Auto-generated method stub
		return mapper.entityToResponse(repository.findById(id).orElseThrow());
	}

	@Override
	@Transactional
	public CategoriaResponse insertar(CategoriaRequest request) {
		// TODO Auto-generated method stub
		return mapper.entityToResponse(repository.save(mapper.requestToEntity(request)));
				
	}

	@Override
	@Transactional
	public CategoriaResponse actualizar(CategoriaRequest request, Long id) {
		Categoria categoria = repository.findById(id).orElseThrow();
		categoria.setNombre(request.nombre());
		categoria.setDescripcion(request.descripcion());
		return mapper.entityToResponse(repository.save(categoria));
	}

	@Override
	public CategoriaResponse eliminar(Long id) {
		Categoria categoria = repository.findById(id).orElseThrow();
		repository.deleteById(id);
		return mapper.entityToResponse(categoria);
	}

}
