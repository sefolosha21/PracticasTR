package com.example.productos.services;

import java.util.List;

public interface IService <RQ, RS>{
	
	List<RS> listar();
	
	RS obtenerPorId(Long id);
	
	RS insertar (RQ request);
	
	RS actualizar (RQ request, Long id);
	
	RS eliminar (Long id);


}
