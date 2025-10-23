package com.minitienda.app.dao;

import com.minitienda.app.domain.Producto;
import com.minitienda.app.exceptions.PersistenciaException;

import java.util.List;

public interface ProductoDAO {
    boolean crear(Producto p) throws PersistenciaException;
    Producto buscarPorId(int id) throws PersistenciaException;
    Producto buscarPorNombre(String nombre) throws PersistenciaException;
    List<Producto> buscarTodos() throws PersistenciaException;
    boolean actualizar(Producto p) throws PersistenciaException;
    boolean eliminar(int id) throws PersistenciaException;
}
