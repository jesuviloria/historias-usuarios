package com.minitienda.app.repositories;

import java.util.List;

public interface RepositorioT<T> {
    boolean crear(T obj) throws Exception;
    T buscarPorId(int id) throws Exception;
    List<T> buscarTodos() throws Exception;
    boolean actualizar(T obj) throws Exception;
    boolean eliminar(int id) throws Exception;
}
