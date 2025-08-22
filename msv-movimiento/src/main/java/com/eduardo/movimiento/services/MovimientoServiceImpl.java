package com.eduardo.movimiento.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eduardo.commonp.dto.MovimientoRequest;
import com.eduardo.commonp.dto.MovimientoResponse;
import com.eduardo.commonp.exceptions.EntidadRelacionadaException;
import com.eduardo.movimiento.clients.TipoClient;
import com.eduardo.movimiento.entities.Movimiento;
import com.eduardo.movimiento.mappers.MovimientoMapper;
import com.eduardo.movimiento.repositories.MovimientoRepository;

@Service
public class MovimientoServiceImpl implements MovimientoService{
	
	private final MovimientoRepository repository;
	private final MovimientoMapper mapper;
	private final TipoClient tipoClient;
	
	
	
	
	public MovimientoServiceImpl(MovimientoRepository repository, MovimientoMapper mapper, TipoClient tipoClient) {
		this.repository = repository;
		this.mapper = mapper;
		this.tipoClient = tipoClient;
	}

	@Override
	@Transactional(readOnly = true)
	public List<MovimientoResponse>listar(){
		return repository.findAll().stream().map(mapper::entityToResponse).toList();
	}
	
	@Override
	@Transactional(readOnly = true)
	public MovimientoResponse obtenerPorId(Long id) {
		// TODO Auto-generated method stub
		return mapper.entityToResponse(repository.findById(id).orElseThrow());
	}

	@Override
	@Transactional
	public MovimientoResponse insertar(MovimientoRequest request) {
		// TODO Auto-generated method stub
		return mapper.entityToResponse(repository.save(mapper.requestToEntity(request)));
				
	}

	@Override
	@Transactional
	public MovimientoResponse actualizar(MovimientoRequest request, Long id) {
		Movimiento movimiento = repository.findById(id).orElseThrow();
		movimiento.setNombre(request.nombre());
		return mapper.entityToResponse(repository.save(movimiento));
	}

	@Override
	@Transactional
	public MovimientoResponse eliminar(Long id) {
		Movimiento movimiento = repository.findById(id).orElseThrow();
		boolean isPresent = tipoClient.tipoIsPresen(id);
		if (isPresent) {
			throw new EntidadRelacionadaException("El Tipo esta refenciado con un Pokemon y no puede eliminar");
		}
		repository.deleteById(id);
		return mapper.entityToResponse(movimiento);
	}
	
	@Override
	@Transactional(readOnly = true)
	public boolean tipoIsPresent(Long id) {
		return repository.existsById(id);
	}
	
	

}
