package com.example.productos.controllers;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExcepcionHandler {

	
	private static final Logger LOGGER = Logger.getLogger(GlobalExcepcionHandler.class.getName());

	
	//Validar restricciones de anotaciones como @NotNull, @Min, @Max, etc.....
	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<Map<String, Object>> handleConstraintViolationException(ConstraintViolationException e){
		LOGGER.log(Level.WARNING, "Violacion de restriccion: " + 
	(e.getCause() != null ? e.getCause() : e.getMessage()));
		return ResponseEntity.badRequest().body(Map.of("code", HttpStatus.BAD_REQUEST.value(),
				"response", "Violacion de restriccion: " + e.getMessage()));
	}
	
	//Validar fallas en los dto
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> handleConstraintViolationException(MethodArgumentNotValidException e){
		LOGGER.log(Level.WARNING, "Error de validacion  de argumentos: " + e.getMessage());
		String mensaje = e.getBindingResult().getFieldErrors().stream().map(err -> err.getField() + ":" + err.getDefaultMessage())
				.findFirst()
				.orElse("Error de validacion en los datos anviados");
		return ResponseEntity.badRequest().body(Map.of("code", HttpStatus.BAD_REQUEST.value(),"response", mensaje));
}

	//No se encontró el recurso solicitado
	@ExceptionHandler(NoSuchElementException.class)
	public ResponseEntity<Map<String, Object>> handleConstraintViolationException(NoSuchElementException e){
		LOGGER.log(Level.WARNING, "No se encontró informacion asociada con el identificador ingresado" );
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("response", "No se econtró información asociada con el identificador ingresado "));
	}
	//Errore en la integridad de los datos como PK duplicada, FK, UNIQUE, etc...
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<Map<String, Object>> handleConstraintViolationException(DataIntegrityViolationException e){
		LOGGER.log(Level.SEVERE, "Error en la integirdad de los datos: " + 
	(e.getCause() != null ? e.getCause() : e.getMessage()));
		return ResponseEntity.badRequest().body(Map.of("code", HttpStatus.BAD_REQUEST.value(),
				"response", "Violacion de restriccion: " + e.getMessage()));
	}
	//Cualquier otro error que no esté registrado
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, Object>> handleConstraintViolationException(Exception e){
		LOGGER.log(Level.SEVERE, "Error en la integirdad de los datos: " + 
	(e.getCause() != null ? e.getCause() : e.getMessage()));
		return ResponseEntity.badRequest().body(Map.of("code", HttpStatus.BAD_REQUEST.value(),
				"response", "Violacion de restriccion: " + e.getMessage()));
	}
	
}
