package com.carlos.pokemon.entities;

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
	private Set<Tipo>tipos;
	
	@ElementCollection
	@CollectionTable(name = "POKEMON_REGIONES", joinColumns = @JoinColumn(name = "ID_POKEMON"))
	private Set<Region>regiones;
	
	@ElementCollection
	@CollectionTable(name = "POKEMON_MOVIMIENTOS", joinColumns = @JoinColumn(name = "ID_POKEMON"))
	private Set<Movimiento>movimientos;
	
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



	

	public Set<Tipo> getTipos() {
		return tipos;
	}

	public void setTipos(Set<Tipo> tipos) {
		this.tipos = tipos;
	}

	public Set<Region> getRegiones() {
		return regiones;
	}

	public void setRegiones(Set<Region> regiones) {
		this.regiones = regiones;
	}

	public Set<Movimiento> getMovimientos() {
		return movimientos;
	}

	public void setMovimientos(Set<Movimiento> movimientos) {
		this.movimientos = movimientos;
	}

	public Long getIdEvolucion() {
		return idEvolucion;
	}

	public void setIdEvolucion(Long idEvolucion) {
		this.idEvolucion = idEvolucion;
	}	
	
	

}
