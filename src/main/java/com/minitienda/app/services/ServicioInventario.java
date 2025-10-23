package com.minitienda.app.services;

import com.minitienda.app.models.Producto;

import java.util.List;

public interface ServicioInventario {
    boolean agregarProducto(Producto p) throws Exception;
    boolean actualizarPrecio(int id, double precio) throws Exception;
    boolean actualizarStock(int id, int stock) throws Exception;
    boolean eliminarProducto(int id) throws Exception;
    List<Producto> listarInventario() throws Exception;
    List<Producto> buscarPorNombre(String nombre) throws Exception;
}
