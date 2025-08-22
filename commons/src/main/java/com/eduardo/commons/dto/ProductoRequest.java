package com.eduardo.commons.dto;

import java.util.Set;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ProductoRequest(
		@NotBlank(message = "El nombre es requerido")
		@Size(min = 1, max = 30, message = "El nombre debe tener maximo 30 caracteres")
		String nombre,
		
		@NotBlank(message = "La descripcion es requerido")
		@Size(min = 1, max = 50, message = "La descripciond debe tener maximo 50 caracteres")
		String descripcion,
		
		@NotNull(message = "El precio es requerido")
		@Positive(message = "El precio debe ser positivo")
		Double precio,
		
		@NotNull(message = "El stock es requerido")
		@Min(value = 0, message = "El stock debe ser positivo o 0")
		Integer stock,
		
		@NotNull(message = "La categoria es requerida")
		@Positive(message = "La categoria de ser ")
		Long idCategoria,
		
		@NotNull(message = "Los provedores son requeridos")		
		@Size(min = 1, message = "Debe haber al menos 1 proveedor")
		Set<Long> idProveedores)
		

{

}
