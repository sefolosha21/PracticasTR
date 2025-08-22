package com.eduardo.productos.entities;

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
@Table(name = "PRODUCTOS")
public class Producto {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PORDUCTOS_SEQ")
	@SequenceGenerator(name= "PRODUCTOS_SEQ", sequenceName = "PRODUCTOS_SEQ", allocationSize = 1)
	
	@Column(name = "ID_PRODUCTO")
	private Long id;
	
	@Column(name = "NOMBRE", nullable = false, length = 30)
	private String nombre;
	
	@Column(name = "DESCRIPCION", nullable = false, length = 50)
	private String descripcion;
	
	@Column(name = "PRECIO", nullable = false)
	private Double precio;
	
	@Column(name = "STOCK", nullable = false)
	private Integer stock;
	
	@Column(name = "ID_CATEGORIA")
	private Long idCategoria;
	
	@ElementCollection
	@CollectionTable(name = "PRODUCTO_PROVEEDORES", joinColumns = @JoinColumn(name = "ID_PRODUCTO"))
	private Set<Proveedor>proveedores;
	
	
	
	/*public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}*/

	/*public Set<Proveedor> getProveedores() {
		return proveedores;
	}

	public void setProveedores(Set<Proveedor> proveedores) {
		this.proveedores = proveedores;
	}*/

	/*@ManyToOne
	@JoinColumn(name="ID_CATEGORIA", referencedColumnName = "ID_CATEGORIA")
	private Categoria categoria;*/
	
	
	/*@ManyToMany(cascade = CascadeType.MERGE)
	@JoinTable(
			name = "PRODUCTO_PROVEEDOR",
			joinColumns = @JoinColumn(name = "ID_PRODUCTO"),
			inverseJoinColumns = @JoinColumn(name = "ID_PROVEEDOR")
			)
	
	private Set<Proveedor>proveedores;
	public Producto() {
		this.proveedores = new HashSet<>();
	}*/

	public Set<Proveedor> getProveedores() {
		return proveedores;
	}

	public void setProveedores(Set<Proveedor> proveedores) {
		this.proveedores = proveedores;
	}

	public Long getIdCategoria() {
		return idCategoria;
	}

	public void setIdCategoria(Long categoria) {
		this.idCategoria = categoria;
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

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	public Integer getStock() {
		return stock;
	}

	public void setStock(Integer stock) {
		this.stock = stock;
	}
	
}
