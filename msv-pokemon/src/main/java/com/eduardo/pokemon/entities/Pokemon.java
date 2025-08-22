package com.eduardo.pokemon.entities;

import java.util.Set;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "POKEMONES")
public class Pokemon {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "POKEMONES_SEQ")
	@SequenceGenerator(name= "POKEMONES_SEQ", sequenceName = "POKEMONES_SEQ", allocationSize = 1)
	
	@Column(name = "ID_POKEMON")
	private Long id;
	
	@Column(name = "NOMBRE", nullable = false, length = 30)
	private String nombre;
	
	@Column(name = "ATAQUE")
	private Short ataque;
	
	@Column(name = "DEFENSA")
	private Short defensa;
	
	@Column(name = "VELOCIDAD")
	private Short velocidad;
	
	@ElementCollection
	@CollectionTable(name = "POKEMON_TIPOS", joinColumns = @JoinColumn(name = "ID_POKEMON"))
	@Column(name="ID_TIPOS")
	private Set<Tipo>IdTipos;
	
	@ElementCollection
	@CollectionTable(name = "POKEMON_REGIONES", joinColumns = @JoinColumn(name = "ID_POKEMON"))
	@Column(name="ID_REGIONES")
	private Set<Region>IdRegiones;
	
	@ElementCollection
	@CollectionTable(name = "POKEMON_MOVIMIENTOS", joinColumns = @JoinColumn(name = "ID_POKEMON"))
	@Column(name="ID_MOVIMIENTOS")
	private Set<Movimiento>IdMovimientos;
	
	@Column(name = "ID_EVOLUCION")
	private Long idEvolucion;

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

	public Short getAtaque() {
		return ataque;
	}

	public void setAtaque(Short ataque) {
		this.ataque = ataque;
	}

	public Short getDefensa() {
		return defensa;
	}

	public void setDefensa(Short defensa) {
		this.defensa = defensa;
	}

	public Short getVelocidad() {
		return velocidad;
	}

	public void setVelocidad(Short velocidad) {
		this.velocidad = velocidad;
	}

	public Set<Tipo> getIdTipos() {
		return IdTipos;
	}

	public void setIdTipos(Set<Tipo> idTipos) {
		IdTipos = idTipos;
	}

	public Set<Region> getIdRegiones() {
		return IdRegiones;
	}

	public void setIdRegiones(Set<Region> idRegiones) {
		IdRegiones = idRegiones;
	}

	public Set<Movimiento> getIdMovimientos() {
		return IdMovimientos;
	}

	public void setIdMovimientos(Set<Movimiento> idMovimientos) {
		IdMovimientos = idMovimientos;
	}

	public Long getIdEvolucion() {
		return idEvolucion;
	}

	public void setIdEvolucion(Long idEvolucion) {
		this.idEvolucion = idEvolucion;
	}

	

}
