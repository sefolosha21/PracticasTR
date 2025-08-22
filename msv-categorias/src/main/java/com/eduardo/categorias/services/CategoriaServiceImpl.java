package com.eduardo.categorias.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eduardo.categorias.client.ProductoClient;
import com.eduardo.categorias.entities.Categoria;
import com.eduardo.categorias.mappers.CategoriaMapper;
import com.eduardo.categorias.repositories.CategoriaRepository;
import com.eduardo.commons.dto.CategoriaRequest;
import com.eduardo.commons.dto.CategoriaResponse;
import com.eduardo.commons.exceptions.EntidadRelacionadaException;

@Service
public class CategoriaServiceImpl implements CategoriaService{
	
	private final CategoriaRepository repository;
	
	private final CategoriaMapper mapper;
	
	private final ProductoClient productoClient;

	
	
	public CategoriaServiceImpl(CategoriaRepository repository, CategoriaMapper mapper, ProductoClient productoClient) {
		this.repository = repository;
		this.mapper = mapper;
		this.productoClient = productoClient;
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
		boolean isPresent = productoClient.categoriaIsPresent(id);
		if (isPresent) {
			throw new EntidadRelacionadaException("La categoria esta refenciado en u prducto y no puede eliminar");
		}
		repository.deleteById(id);
		return mapper.entityToResponse(categoria);
	}

}
