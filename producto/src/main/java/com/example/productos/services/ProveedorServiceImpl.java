package com.example.productos.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.productos.dto.ProveedorRequest;
import com.example.productos.dto.ProveedorResponse;
import com.example.productos.entities.Proveedor;
import com.example.productos.mappers.ProveedorMapper;
import com.example.productos.repositories.ProveedorRepository;

@Service
public class ProveedorServiceImpl implements ProveedorService{
	
	private final ProveedorRepository repository;
	
	private final ProveedorMapper mapper;

	public ProveedorServiceImpl(ProveedorRepository repository, ProveedorMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<ProveedorResponse> listar() {
		// TODO Auto-generated method stub
		return repository.findAll().stream().map(mapper::entityToResponse).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public ProveedorResponse obtenerPorId(Long id) {
		// TODO Auto-generated method stub
		return mapper.entityToResponse(repository.findById(id).orElseThrow());
	}

	@Override
	@Transactional
	public ProveedorResponse insertar(ProveedorRequest request) {
		// TODO Auto-generated method stub
		return mapper.entityToResponse(repository.save(mapper.requestToEntity(request)));
				
	}

	@Override
	@Transactional
	public ProveedorResponse actualizar(ProveedorRequest request, Long id) {
		Proveedor proveedor = repository.findById(id).orElseThrow();
		proveedor.setNombre(request.nombre());
		proveedor.setDireccion(request.direccion());
		return mapper.entityToResponse(repository.save(proveedor));
	}

	@Override
	public ProveedorResponse eliminar(Long id) {
		Proveedor proveedor = repository.findById(id).orElseThrow();
		repository.deleteById(id);
		return mapper.entityToResponse(proveedor);
	}

}
