package com.carlos.pokemon.controller;

import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.carlos.commonp.controllers.GlobalExceptionHandler;





public class LocalExceptionHandler {
	
	private static final Logger LOGGER = Logger.getLogger(GlobalExceptionHandler.class.getName());

	//Errore en la integridad de los datos como PK duplicada, FK, UNIQUE, etc...
		@ExceptionHandler(DataIntegrityViolationException.class)
		public ResponseEntity<Map<String, Object>> handleConstraintViolationException(DataIntegrityViolationException e){
			LOGGER.log(Level.SEVERE, "Error en la integirdad de los datos: " + 
		(e.getCause() != null ? e.getCause() : e.getMessage()));
			return ResponseEntity.badRequest().body(Map.of("code", HttpStatus.BAD_REQUEST.value(),
					"response", "Violacion de restriccion: " + e.getMessage()));
	}

}
