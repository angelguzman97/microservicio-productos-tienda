package com.mx.MicroservicioProductos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.MicroservicioProductos.dao.ProductosDao;
import com.mx.MicroservicioProductos.entity.Productos;

@Service // Consumir el servicio
public class ProductoServImp implements ProductoServ {
	@Autowired
	ProductosDao productosDao;

	@Transactional(readOnly = true)
	@Override
	public List<Productos> listar() {
		// TODO Auto-generated method stub
		return productosDao.findAll();
	}

	@Transactional
	@Override
	public Productos guardar(Productos producto) {
		// TODO Auto-generated method stub
		return productosDao.save(producto);
	}

	@Transactional(readOnly = true)
	@Override
	public Productos buscar(int idProducto) {
		// TODO Auto-generated method stub
		return productosDao.findById(idProducto).orElse(null);
	}

	@Transactional(readOnly = true)
	@Override
	public List<Productos> listProducTiendaId(int tiendaId) {
		// TODO Auto-generated method stub
		return productosDao.findByTiendaId(tiendaId);
	}

}
