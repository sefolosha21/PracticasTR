package com.eduardo.pokemon.entities;

import jakarta.persistence.Embeddable;

@Embeddable
public class Movimiento {
	
	private Long id;
	private String nombre;
	private Short puntosPoder;
	private Long idTipo;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Short getPuntosPoder() {
		return puntosPoder;
	}
	public void setPuntosPoder(Short puntosPoder) {
		this.puntosPoder = puntosPoder;
	}
	public Long getIdTipo() {
		return idTipo;
	}
	public void setIdTipo(Long idTipo) {
		this.idTipo = idTipo;
	}
	
}
