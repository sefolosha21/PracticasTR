package com.eduardo.commonp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegionRequest(
		@NotBlank(message = "El nombre es requerido")
		@Size(min = 1, max = 30, message = "El nombre debe tener maximo 30 caracteres")
		String nombre) {

}
