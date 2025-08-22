package com.eduardo.productos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.eduardo.productos.entities.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
	
	boolean existsByIdCategoria(Long idCategoria);
	
	@Query(nativeQuery = true, value = "SELECT COUNT(*) FROM PRODUCTO_PROVEEDORES"
			+ " WHERE ID = :idProveedor")
	int existsByIdIsProveedor(@Param("idProveedor") Long idProveedor);
	
}
