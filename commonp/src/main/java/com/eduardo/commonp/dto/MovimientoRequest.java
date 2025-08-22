package com.eduardo.commonp.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record MovimientoRequest(
		
		@NotBlank(message = "El nombre es requerido")
		@Size(min = 1, max = 30, message = "El nombre debe tener maximo 30 caracteres")
		String nombre,
		
		@Min(value = 5, message = "El poder debe ser mínimo 5")
		@Max(value = 40, message = "El poder debe ser máximo 40")
		Short puntosPoder,
		
		@NotNull(message = "El tipo es requerido")
		@Positive(message = "El tipo debe ser ")
		Long idTipo) {

}
