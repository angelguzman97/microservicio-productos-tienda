package com.mx.MicroservicioProductos.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.MicroservicioProductos.entity.Productos;

public interface ProductosDao extends JpaRepository<Productos, Integer>{
	///Para saber cuántos productos tiene una tienda
public List<Productos> findByTiendaId(int tiendaId);
}
