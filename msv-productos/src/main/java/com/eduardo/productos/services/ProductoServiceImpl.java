package com.eduardo.productos.services;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eduardo.commons.dto.ProductoRequest;
import com.eduardo.commons.dto.ProductoResponse;
import com.eduardo.commons.dto.ProveedorResponse;
import com.eduardo.productos.clients.CategoriaClient;
import com.eduardo.productos.clients.ProveedorClient;
import com.eduardo.productos.entities.Producto;
import com.eduardo.productos.entities.Proveedor;
import com.eduardo.productos.mappers.ProductoMapper;
import com.eduardo.productos.repositories.ProductoRepository;

@Service
public class ProductoServiceImpl implements ProductoService{

	/*private final ProveedorRepository proveedorRepository;
	
	private final CategoriaRepository categoriaRepository;*/
	
	private final CategoriaClient categoriaClient;
	private final ProveedorClient proveedorClient;
	
	private final ProductoRepository repository;
	
	private final ProductoMapper mapper;
	



	public ProductoServiceImpl(CategoriaClient categoriaClient, ProveedorClient proveedorClient,
			ProductoRepository repository, ProductoMapper mapper) {
		this.categoriaClient = categoriaClient;
		this.proveedorClient = proveedorClient;
		this.repository = repository;
		this.mapper = mapper;
	}

	/*public ProductoServiceImpl(ProductoRepository repository, ProveedorRepository proveedorRepository,
			CategoriaRepository categoriaRepository, ProductoMapper mapper) {
		this.repository = repository;
		this.proveedorRepository = proveedorRepository;
		this.categoriaRepository = categoriaRepository;
		this.mapper = mapper;
	}*/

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
		producto.setIdCategoria(request.idCategoria());
		Set<Proveedor> proveedores = new HashSet<>();
		request.idProveedores().forEach(idProv -> {
			ProveedorResponse response = proveedorClient.getProveedorById(idProv);
			Proveedor proveedor = new Proveedor();
			proveedor.setId(response.id());
			proveedor.setNombre(response.nombre());
			proveedor.setDireccion(response.direccion());
			proveedores.add(proveedor);
		});
		/*producto.setCategoria(categoriaRepository.findById(request.idCategoria())
				.orElseThrow());
		Set<Proveedor> provedores = new HashSet<>();
		request.idProvedores().forEach(idProv ->{
			provedores.add(proveedorRepository.findById(idProv).orElseThrow());
		});
		producto.setProveedores(provedores);*/
		producto.setProveedores(proveedores);
		return mapper.entityToResponse(repository.save(producto));
	}

	@Override
	@Transactional
	public ProductoResponse eliminar(Long id) {
		Producto producto = repository.findById(id).orElseThrow();
		repository.deleteById(id);
		return mapper.entityToResponse(producto);
	}

	@Override
	@Transactional(readOnly = true)
	public boolean categoriaIsPresent(Long id) {
		return repository.existsByIdCategoria(id);
	}

	@Override
	@Transactional(readOnly = true)
	public boolean proveedorIsPresent(Long id) {
		return repository.existsByIdIsProveedor(id)>0;
	}
	
	

}
