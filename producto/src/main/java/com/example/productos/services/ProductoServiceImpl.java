package com.example.productos.services;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.productos.dto.ProductoRequest;
import com.example.productos.dto.ProductoResponse;
import com.example.productos.entities.Producto;
import com.example.productos.entities.Proveedor;
import com.example.productos.mappers.ProductoMapper;
import com.example.productos.repositories.CategoriaRepository;
import com.example.productos.repositories.ProductoRepository;
import com.example.productos.repositories.ProveedorRepository;

@Service
public class ProductoServiceImpl implements ProductoService{

	private final ProductoRepository repository;
	
	private final ProveedorRepository proveedorRepository;
	
	private final CategoriaRepository categoriaRepository;
	
	private final ProductoMapper mapper;

	

	public ProductoServiceImpl(ProductoRepository repository, ProveedorRepository proveedorRepository,
			CategoriaRepository categoriaRepository, ProductoMapper mapper) {
		this.repository = repository;
		this.proveedorRepository = proveedorRepository;
		this.categoriaRepository = categoriaRepository;
		this.mapper = mapper;
	}

	@Override
	@Transactional(readOnly = true)
	public List<ProductoResponse> listar() {
		// TODO Auto-generated method stub
		return repository.findAll().stream().map(mapper::entityToResponse).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public ProductoResponse obtenerPorId(Long id) {
		// TODO Auto-generated method stub
		return mapper.entityToResponse(repository.findById(id).orElseThrow());
	}

	@Override
	@Transactional
	public ProductoResponse insertar(ProductoRequest request) {
		// TODO Auto-generated method stub
		return mapper.entityToResponse(repository.save(mapper.requestToEntity(request)));
				
	}

	@Override
	@Transactional
	public ProductoResponse actualizar(ProductoRequest request, Long id) {
		Producto producto = repository.findById(id).orElseThrow();
		producto.setNombre(request.nombre());
		producto.setDescripcion(request.descripcion());
		producto.setPrecio(request.precio());
		producto.setStock(request.stock());
		producto.setCategoria(categoriaRepository.findById(request.idCategoria())
				.orElseThrow());
		Set<Proveedor> provedores = new HashSet<>();
		request.idProvedores().forEach(idProv ->{
			provedores.add(proveedorRepository.findById(idProv).orElseThrow());
		});
		producto.setProveedores(provedores);
		return mapper.entityToResponse(repository.save(producto));
	}

	@Override
	public ProductoResponse eliminar(Long id) {
		Producto producto = repository.findById(id).orElseThrow();
		repository.deleteById(id);
		return mapper.entityToResponse(producto);
	}
	
	

}
