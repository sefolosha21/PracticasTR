package com.example.productos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoriaRequest(
		@NotBlank(message = "El nombre es requerido")
		@Size(min = 1, max = 30, message = "El nombre debe tener maximo 30 caracteres")
		String nombre,
		
		@NotBlank(message = "La descripcion es requerido")
		@Size(min = 1, max = 50, message = "La descripciond debe tener maximo 50 caracteres")
		String descripcion) {

}
