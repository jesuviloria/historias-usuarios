package com.minitienda.app.services.impl;

import com.minitienda.app.models.Producto;
import com.minitienda.app.repositories.ProductoRepositorio;
import com.minitienda.app.services.ServicioInventario;

import java.util.List;
import java.util.stream.Collectors;

public class ServicioInventarioImpl implements ServicioInventario {

    private final ProductoRepositorio repositorio = new ProductoRepositorio();

    @Override
    public boolean agregarProducto(Producto p) throws Exception {
        return repositorio.crear(p);
    }

    @Override
    public boolean actualizarPrecio(int id, double precio) throws Exception {
        Producto p = repositorio.buscarPorId(id);
        if (p == null) return false;
        p.setPrecio(precio);
        return repositorio.actualizar(p);
    }

    @Override
    public boolean actualizarStock(int id, int stock) throws Exception {
        Producto p = repositorio.buscarPorId(id);
        if (p == null) return false;
        p.setStock(stock);
        return repositorio.actualizar(p);
    }

    @Override
    public boolean eliminarProducto(int id) throws Exception {
        return repositorio.eliminar(id);
    }

    @Override
    public List<Producto> listarInventario() throws Exception {
        return repositorio.buscarTodos();
    }

    @Override
    public List<Producto> buscarPorNombre(String nombre) throws Exception {
        List<Producto> lista = listarInventario();
        String filtro = nombre.toLowerCase();
        return lista.stream()
                .filter(p -> p.getNombre().toLowerCase().contains(filtro))
                .collect(Collectors.toList());
    }
}
