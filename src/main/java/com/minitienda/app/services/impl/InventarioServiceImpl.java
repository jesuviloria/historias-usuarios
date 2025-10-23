package com.minitienda.app.services.impl;

import com.minitienda.app.dao.ProductoDAO;
import com.minitienda.app.dao.impl.ProductoDAOImpl;
import com.minitienda.app.domain.Producto;
import com.minitienda.app.exceptions.DatoInvalidoException;
import com.minitienda.app.exceptions.DuplicadoException;
import com.minitienda.app.exceptions.PersistenciaException;
import com.minitienda.app.services.InventarioServiceLocal;

import java.util.List;
import java.util.stream.Collectors;

public class InventarioServiceImpl implements InventarioServiceLocal {

    private final ProductoDAO dao = new ProductoDAOImpl();

    @Override
    public void agregarProducto(Producto p) throws DatoInvalidoException, DuplicadoException, PersistenciaException {
        validarProducto(p);
        Producto existente = dao.buscarPorNombre(p.getNombre());
        if (existente != null) {
            throw new DuplicadoException("Producto con ese nombre ya existe.");
        }
        dao.crear(p);
    }

    @Override
    public void actualizarProducto(Producto p) throws DatoInvalidoException, PersistenciaException {
        validarProducto(p);
        dao.actualizar(p);
    }

    @Override
    public void eliminarProducto(int id) throws PersistenciaException {
        dao.eliminar(id);
    }

    @Override
    public List<Producto> listarProductos() throws PersistenciaException {
        return dao.buscarTodos();
    }

    @Override
    public List<Producto> buscarPorNombre(String nombre) throws PersistenciaException {
        List<Producto> lista = dao.buscarTodos();
        String filtro = nombre.toLowerCase();
        return lista.stream()
                .filter(p -> p.getNombre().toLowerCase().contains(filtro))
                .collect(Collectors.toList());
    }

    private void validarProducto(Producto p) throws DatoInvalidoException {
        if (p.getNombre() == null || p.getNombre().isBlank()) {
            throw new DatoInvalidoException("Nombre no puede estar vacío.");
        }
        if (p.getPrecio() < 0) {
            throw new DatoInvalidoException("Precio no puede ser negativo.");
        }
        if (p.getStock() < 0) {
            throw new DatoInvalidoException("Stock no puede ser negativo.");
        }
    }
}
