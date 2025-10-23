package com.minitienda.app;

import com.minitienda.app.domain.Producto;
import com.minitienda.app.exceptions.DatoInvalidoException;
import com.minitienda.app.exceptions.DuplicadoException;
import com.minitienda.app.exceptions.PersistenciaException;
import com.minitienda.app.services.impl.InventarioServiceImpl;

import javax.swing.*;
import java.util.List;

public class Main {

    private static final InventarioServiceImpl service = new InventarioServiceImpl();

    private static int contadorAltas = 0;
    private static int contadorBajas = 0;
    private static int contadorActualizaciones = 0;

    public static void main(String[] args) {
        while (true) {
            String menu = """
                    MINI TIENDA
                    1 - Agregar producto
                    2 - Listar inventario
                    3 - Actualizar producto
                    4 - Eliminar producto
                    5 - Buscar producto
                    6 - Salir
                    """;

            String opcion = JOptionPane.showInputDialog(menu);
            if (opcion == null) break;

            try {
                switch (opcion) {
                    case "1" -> agregarProducto();
                    case "2" -> listarInventario();
                    case "3" -> actualizarProducto();
                    case "4" -> eliminarProducto();
                    case "5" -> buscarProducto();
                    case "6" -> {
                        mostrarResumen();
                        System.exit(0);
                    }
                    default -> JOptionPane.showMessageDialog(null, "Opción inválida");
                }
            } catch (DuplicadoException | DatoInvalidoException | PersistenciaException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Formato numérico inválido", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error inesperado: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static void agregarProducto() throws Exception {
        String nombre = JOptionPane.showInputDialog("Nombre:");
        if (nombre == null) return;

        String precioStr = JOptionPane.showInputDialog("Precio:");
        if (precioStr == null) return;
        double precio = Double.parseDouble(precioStr);

        String stockStr = JOptionPane.showInputDialog("Stock:");
        if (stockStr == null) return;
        int stock = Integer.parseInt(stockStr);

        Producto p = new Producto(0, nombre, precio, stock);
        service.agregarProducto(p);
        contadorAltas++;
        JOptionPane.showMessageDialog(null, "Producto agregado exitosamente.");
    }

    private static void listarInventario() throws Exception {
        List<Producto> productos = service.listarProductos();
        if (productos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Inventario vacío.");
        } else {
            StringBuilder sb = new StringBuilder("Inventario:\n");
            for (Producto p : productos) {
                sb.append(p).append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        }
    }

    private static void actualizarProducto() throws Exception {
        String idStr = JOptionPane.showInputDialog("ID producto a actualizar:");
        if (idStr == null) return;
        int id = Integer.parseInt(idStr);

        String nombre = JOptionPane.showInputDialog("Nuevo nombre:");
        if (nombre == null) return;

        String precioStr = JOptionPane.showInputDialog("Nuevo precio:");
        if (precioStr == null) return;
        double precio = Double.parseDouble(precioStr);

        String stockStr = JOptionPane.showInputDialog("Nuevo stock:");
        if (stockStr == null) return;
        int stock = Integer.parseInt(stockStr);

        Producto p = new Producto(id, nombre, precio, stock);
        service.actualizarProducto(p);
        contadorActualizaciones++;
        JOptionPane.showMessageDialog(null, "Producto actualizado exitosamente.");
    }

    private static void eliminarProducto() throws Exception {
        String idStr = JOptionPane.showInputDialog("ID producto a eliminar:");
        if (idStr == null) return;
        int id = Integer.parseInt(idStr);

        service.eliminarProducto(id);
        contadorBajas++;
        JOptionPane.showMessageDialog(null, "Producto eliminado exitosamente.");
    }

    private static void buscarProducto() throws Exception {
        String nombre = JOptionPane.showInputDialog("Buscar productos por nombre:");
        if (nombre == null) return;

        List<Producto> encontrados = service.buscarPorNombre(nombre);
        if (encontrados.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No se encontraron productos.");
        } else {
            StringBuilder sb = new StringBuilder("Productos encontrados:\n");
            for (Producto p : encontrados) {
                sb.append(p).append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        }
    }

    private static void mostrarResumen() {
        String resumen = String.format("""
                Resumen operaciones:
                Altas: %d
                Bajas: %d
                Actualizaciones: %d
                Gracias por usar MiniTienda!
                """, contadorAltas, contadorBajas, contadorActualizaciones);

        JOptionPane.showMessageDialog(null, resumen);
    }
}