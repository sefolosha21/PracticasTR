package com.eduardo.proveedores.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eduardo.commons.dto.ProveedorRequest;
import com.eduardo.commons.dto.ProveedorResponse;
import com.eduardo.commons.exceptions.EntidadRelacionadaException;
import com.eduardo.proveedores.client.ProductoClient;
import com.eduardo.proveedores.entities.Proveedor;
import com.eduardo.proveedores.mappers.ProveedorMapper;
import com.eduardo.proveedores.repositories.ProveedorRepository;


@Service
public class ProveedorServiceImpl implements ProveedorService{
	
	private final ProveedorRepository repository;
	
	private final ProveedorMapper mapper;
	
	private final ProductoClient productoClient;

	
	public ProveedorServiceImpl(ProveedorRepository repository, ProveedorMapper mapper, ProductoClient productoClient) {
		this.repository = repository;
		this.mapper = mapper;
		this.productoClient = productoClient;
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
		boolean isPresent = productoClient.proveedorIsPresent(id);
		if(isPresent) {
			throw new EntidadRelacionadaException("El proveedor esta referenciado en un producto y no puede eliminar");
			
		}
		repository.deleteById(id);
		return mapper.entityToResponse(proveedor);
	}

}
