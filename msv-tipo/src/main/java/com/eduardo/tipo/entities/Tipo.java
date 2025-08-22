package com.eduardo.tipo.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "TIPOS")
public class Tipo {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TIPOS_SEQ")
	@SequenceGenerator(name= "TIPOS_SEQ", sequenceName = "TIPOS_SEQ", allocationSize = 1)
	
	@Column(name = "ID_TIPO")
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
