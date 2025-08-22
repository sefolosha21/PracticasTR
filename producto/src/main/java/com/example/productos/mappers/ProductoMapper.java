package com.example.productos.mappers;


import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.productos.dto.ProductoRequest;
import com.example.productos.dto.ProductoResponse;
import com.example.productos.entities.Categoria;
import com.example.productos.entities.Producto;
import com.example.productos.entities.Proveedor;
import com.example.productos.repositories.CategoriaRepository;
import com.example.productos.repositories.ProveedorRepository;

@Component
public class ProductoMapper  extends CommonMapper<ProductoRequest, ProductoResponse, Producto>{

	private final CategoriaRepository categoriaRepository;
	
	private final ProveedorRepository proveedorRepository;
	
	
	
	
	
	public ProductoMapper(CategoriaRepository categoriaRepository, ProveedorRepository proveedorRepository) {
		this.categoriaRepository = categoriaRepository;
		this.proveedorRepository = proveedorRepository;
	}

	@Override
	public Producto requestToEntity(ProductoRequest request) {
		if(request == null) {
			return null;
		}
		Producto producto = new Producto();
		producto.setNombre(request.nombre());
		producto.setDescripcion(request.descripcion());
		producto.setPrecio(request.precio());
		producto.setStock(request.stock());
		producto.setCategoria(categoriaRepository.findById(request.idCategoria()).orElseThrow());
		Set<Proveedor> proveedores = new HashSet<>();
		request.idProvedores().forEach(id ->{
			proveedores.add(proveedorRepository.findById(id).orElseThrow());
			
		});
		producto.setProveedores(proveedores);
		return producto;
		
	}
	
	@Override
	public ProductoResponse entityToResponse(Producto entity) {
		if (entity == null) {
			return null;
		}
		Categoria categoria = entity.getCategoria();
		String nombreCategoria = categoria.getNombre() != null ? 
				categoria.getNombre() : "Sin categoria";
		Set<Proveedor> proveedores = entity.getProveedores();
		Set<String> nombresProveedores = proveedores.stream()
				.map(Proveedor::getNombre).collect(Collectors.toSet());
		ProductoResponse response = new ProductoResponse(entity.getId(),
				entity.getNombre(), 
				entity.getDescripcion(), 
				entity.getPrecio(),
				entity.getStock(),
				nombreCategoria,
				nombresProveedores);
		return response;
	}

}
