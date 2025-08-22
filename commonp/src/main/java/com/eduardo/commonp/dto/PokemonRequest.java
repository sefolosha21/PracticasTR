package com.eduardo.commonp.dto;

import java.util.Set;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record PokemonRequest(
		
		@NotBlank(message = "El nombre es requerido")
	    @Size(max = 30, message = "El nombre debe tener máximo 30 caracteres")
		String nombre,
		
		@NotNull(message = "El ataque es requerido")
	    @Min(value = 5, message = "El ataque debe ser mínimo 5")
	    @Max(value = 500, message = "El ataque debe ser máximo 500")
		Short ataque,
		
		@NotNull(message = "La defensa es requerida")
	    @Min(value = 5, message = "La defensa debe ser mínimo 5")
	    @Max(value = 500, message = "La defensa debe ser máximo 500")
		Short defensa,
		
		@NotNull(message = "La velocidad es requerida")
	    @Min(value = 5, message = "La velocidad debe ser mínimo 5")
	    @Max(value = 500, message = "La velocidad debe ser máximo 500")
		Short velocidad,
		
		@NotNull(message = "Los tipos son requeridos")
	    @Size(min = 1, max = 2, message = "Debe haber entre 1 y 2 tipos")
		Set<Long> idTipos,
		
		@NotNull(message = "Las regiones son requeridas")
	    @Size(min = 1, max = 9, message = "Debe haber entre 1 y 9 regiones")
		Set<Long> idRegiones,
		
		@NotNull(message = "Los movimientos son requeridos")
	    @Size(min = 1, max = 4, message = "Debe haber entre 1 y 4 movimientos")
		Set<Long> idMovimientos,
		
		@Positive(message = "La evolución debe ser un ID válido (positivo)")
		Long idEvolucion) {

}
