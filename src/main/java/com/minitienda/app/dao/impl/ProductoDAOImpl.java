package com.minitienda.app.dao.impl;

import com.minitienda.app.domain.Producto;
import com.minitienda.app.exceptions.PersistenciaException;
import com.minitienda.app.utils.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAOImpl implements ProductoDAO {

    @Override
    public boolean crear(Producto p) throws PersistenciaException {
        var sql = "INSERT INTO productos (nombre, precio, stock) VALUES (?, ?, ?)";
        try (var conn = ConnectionFactory.getConnection();
             var ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getStock());
            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            throw new PersistenciaException("Error al crear producto", e);
        }
    }

    @Override
    public Producto buscarPorId(int id) throws PersistenciaException {
        var sql = "SELECT id, nombre, precio, stock FROM productos WHERE id = ?";
        try (var conn = ConnectionFactory.getConnection();
             var ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (var rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Producto(rs.getInt("id"), rs.getString("nombre"),
                            rs.getDouble("precio"), rs.getInt("stock"));
                }
            }
            return null;

        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar producto por ID", e);
        }
    }

    @Override
    public Producto buscarPorNombre(String nombre) throws PersistenciaException {
        var sql = "SELECT id, nombre, precio, stock FROM productos WHERE nombre = ?";
        try (var conn = ConnectionFactory.getConnection();
             var ps = conn.prepareStatement(sql)) {

            ps.setString(1, nombre);
            try (var rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Producto(rs.getInt("id"), rs.getString("nombre"),
                            rs.getDouble("precio"), rs.getInt("stock"));
                }
            }
            return null;

        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar producto por nombre", e);
        }
    }

    @Override
    public List<Producto> buscarTodos() throws PersistenciaException {
        var lista = new ArrayList<Producto>();
        var sql = "SELECT id, nombre, precio, stock FROM productos";
        try (var conn = ConnectionFactory.getConnection();
             var ps = conn.prepareStatement(sql);
             var rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Producto(rs.getInt("id"), rs.getString("nombre"),
                        rs.getDouble("precio"), rs.getInt("stock")));
            }
            return lista;

        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar productos", e);
        }
    }

    @Override
    public boolean actualizar(Producto p) throws PersistenciaException {
        var sql = "UPDATE productos SET nombre = ?, precio = ?, stock = ? WHERE id = ?";
        try (var conn = ConnectionFactory.getConnection();
             var ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getStock());
            ps.setInt(4, p.getId());

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar producto", e);
        }
    }

    @Override
    public boolean eliminar(int id) throws PersistenciaException {
        var sql = "DELETE FROM productos WHERE id = ?";
        try (var conn = ConnectionFactory.getConnection();
             var ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar producto", e);
        }
    }
}
