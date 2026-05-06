package com.mx.MicroservicioProductos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.MicroservicioProductos.entity.Productos;
import com.mx.MicroservicioProductos.service.ProductoServImp;

@RestController
@RequestMapping(path = "ProductoWs")
@CrossOrigin
public class ProductoWs {
	@Autowired
	ProductoServImp productoServImp;
	
	//http://localhost:8031/ProductoWs/listar
	@GetMapping
	public List<Productos> listar(){
		return productoServImp.listar();
	}
	
	//http://localhost:8031/ProductoWs
	@PostMapping
	private ResponseEntity<Productos> guardarProducto(@RequestBody Productos producto){
		return new ResponseEntity<>(productoServImp.guardar(producto), HttpStatus.CREATED);
	}
	
	//http://localhost:8031/ProductoWs/tienda/{idProducto}
	//http://localhost:8031/ProductoWs/tienda/1
	@GetMapping(path = "/tienda/{idProducto}")
	public Productos buscarXIdProduct(@PathVariable("idProducto") int idProducto) {
		return productoServImp.buscar(idProducto);
	}

	//http://localhost:8031/ProductoWs/{tiendaId}
	//http://localhost:8031/ProductoWs/2
	@GetMapping(path = "/tienda/{tiendaId}")
	public List<Productos> listProductXTiendaId(@PathVariable("tiendaId") int tiendaId){
		return productoServImp.listProducTiendaId(tiendaId);
	}
}
