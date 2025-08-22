package com.eduardo.productos.mappers;


import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.eduardo.commons.dto.CategoriaResponse;
import com.eduardo.commons.dto.ProductoRequest;
import com.eduardo.commons.dto.ProductoResponse;
import com.eduardo.commons.dto.ProveedorResponse;
import com.eduardo.commons.mappers.CommonMapper;
import com.eduardo.productos.clients.CategoriaClient;
import com.eduardo.productos.clients.ProveedorClient;
import com.eduardo.productos.entities.Producto;
import com.eduardo.productos.entities.Proveedor;

@Component
public class ProductoMapper extends CommonMapper<ProductoRequest, ProductoResponse, Producto>{

	private CategoriaClient categoriaClient;
	private ProveedorClient proveedorClient;
	
	
	public ProductoMapper(CategoriaClient categoriaClient, ProveedorClient proveedorClient) {
		this.categoriaClient = categoriaClient;
		this.proveedorClient = proveedorClient;
	}

	/*private final CategoriaRepository categoriaRepository;
	
	private final ProveedorRepository proveedorRepository;*/
		
	/*public ProductoMapper(CategoriaRepository categoriaRepository, ProveedorRepository proveedorRepository) {
		this.categoriaRepository = categoriaRepository;
		this.proveedorRepository = proveedorRepository;
	}*/

	public Producto requestToEntity(ProductoRequest request) {
		if(request == null) {
			return null;
		}
		Producto producto = new Producto();
		producto.setNombre(request.nombre());
		producto.setDescripcion(request.descripcion());
		producto.setPrecio(request.precio());
		producto.setStock(request.stock());
		producto.setIdCategoria(request.idCategoria());
		
		Set<Proveedor> proveedores = new HashSet<>();
		request.idProveedores().forEach(id -> {
			Proveedor proveedor = this.proveedorResponseIdProveedor(proveedorClient.getProveedorById(id));
			proveedores.add(proveedor);
		});
		producto.setProveedores(proveedores);
		/*producto.setCategoria(categoriaRepository.findById(request.idCategoria()).orElseThrow());
		Set<Proveedor> proveedores = new HashSet<>();
		request.idProvedores().forEach(id ->{
			proveedores.add(proveedorRepository.findById(id).orElseThrow());
			
		});
		producto.setProveedores(proveedores);*/
		return producto;	
	}
	
	@Override
	public ProductoResponse entityToResponse(Producto entity) {
		if (entity == null) {
			return null;
		}
		
		/*Categoria categoria = entity.getCategoria();
		String nombreCategoria = categoria.getNombre() != null ? 
				categoria.getNombre() : "Sin categoria";
		Set<Proveedor> proveedores = entity.getProveedores();
		Set<String> nombresProveedores = proveedores.stream()
				.map(Proveedor::getNombre).collect(Collectors.toSet());*/
		
		CategoriaResponse categoria = categoriaClient.getCategoriaById(entity.getIdCategoria());
		
		Set<String> proveedores = entity.getProveedores().stream()
				.map(Proveedor::getNombre)
				.collect(Collectors.toSet());
		
		ProductoResponse response = new ProductoResponse(
				entity.getId(),
				entity.getNombre(), 
				entity.getDescripcion(), 
				entity.getPrecio(),
				entity.getStock(),
				categoria.nombre(),
				
				proveedores);
		return response;
	}
	
	private Proveedor proveedorResponseIdProveedor(ProveedorResponse response) {
		if(response == null) {
			return null;
		}
		
		Proveedor proveedor = new Proveedor();
		proveedor.setId(response.id());
		proveedor.setNombre(response.nombre());
		proveedor.setDireccion(response.direccion());
		return proveedor;
		
	}

}
