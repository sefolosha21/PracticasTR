package com.example.productos.entities;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "PROVEEDOR")
public class Proveedor {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PROVEEDOR_SEQ")
	@SequenceGenerator(name= "PROVEEDOR_SEQ", sequenceName = "PROVEEDOR_SEQ", allocationSize = 1)
	
	@Column(name = "ID_PROVEEDOR")
	private Long id;
	
	@Column(name = "NOMBRE", nullable = false, length = 30)
	private String nombre;
	
	@Column(name = "DIRECCION", nullable = false, length = 50)
	private String direccion;
	
	@ManyToMany(mappedBy = "proveedor")
	private Set<Producto> productos;
	
	

	public Proveedor() {
		
	}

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

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	
	

}
