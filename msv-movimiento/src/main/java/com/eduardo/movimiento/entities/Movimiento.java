package com.eduardo.movimiento.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "MOVIMIENTOS")
public class Movimiento {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "MOVIMIENTOS_SEQ")
	@SequenceGenerator(name= "MOVIMIENTOS_SEQ", sequenceName = "MOVIMIENTOS_SEQ", allocationSize = 1)
	
	@Column(name = "ID_MOVIMIENTO")
	private Long id;
	
	@Column(name = "NOMBRE", nullable = false, length = 30)
	private String nombre;
	
	@Column(name = "PUNTOS_PODER")
	private Short puntosPoder;
	
	@Column(name = "ID_TIPO")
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
