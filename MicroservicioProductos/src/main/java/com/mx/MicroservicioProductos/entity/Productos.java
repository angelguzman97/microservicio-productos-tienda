package com.mx.MicroservicioProductos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name="PRODUCTLS")
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Data
public class Productos {
	
	@Id
	@Column(name="ID_PRODUCTO")
	private Integer indProducto;
	
	@Column(name="NOMBRE")
	private String nombre;
	@Column(name="PRECIO")
	private float precio;
	@Column(name="TIENDA_ID")
	private int tiendaId;

}
