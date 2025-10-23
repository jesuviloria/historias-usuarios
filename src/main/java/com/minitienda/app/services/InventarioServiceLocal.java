package com.minitienda.app.services;

import com.minitienda.app.domain.Producto;
import com.minitienda.app.exceptions.DatoInvalidoException;
import com.minitienda.app.exceptions.DuplicadoException;
import com.minitienda.app.exceptions.PersistenciaException;

import java.util.List;

public interface InventarioServiceLocal {

    void agregarProducto(Producto p) throws DatoInvalidoException, DuplicadoException, PersistenciaException;
    void actualizarProducto(Producto p) throws DatoInvalidoException, PersistenciaException;
    void eliminarProducto(int id) throws PersistenciaException;
    List<Producto> listarProductos() throws PersistenciaException;
    List<Producto> buscarPorNombre(String nombre) throws PersistenciaException;
}
