package com.mx.MicroservicioProductos.service;

import java.util.List;

import com.mx.MicroservicioProductos.entity.Productos;

public interface ProductoServ {
	public List<Productos> listar();
	public Productos guardar(Productos producto);
	public Productos buscar(int idProducto);
	//Buscarmos qué producto tiene la tienda--- buscar por tiendaId
	public List<Productos> listProducTiendaId(int tiendaId);

}
