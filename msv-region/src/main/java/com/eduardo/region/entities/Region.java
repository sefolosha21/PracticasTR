package com.eduardo.region.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "REGIONES")
public class Region {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "REGIONES_SEQ")
	@SequenceGenerator(name= "REGIONES_SEQ", sequenceName = "REGIONES_SEQ", allocationSize = 1)
	
	@Column(name = "ID_REGION")
	private Long id;
	
	@Column(name = "NOMBRE", nullable = false, length = 30)
	private String nombre;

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
	
	

}
