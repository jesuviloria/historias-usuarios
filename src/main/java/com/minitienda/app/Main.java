package com.minitienda.app;

import com.minitienda.app.models.Producto;
import com.minitienda.app.services.ServicioInventario;
import com.minitienda.app.services.impl.ServicioInventarioImpl;

import javax.swing.*;
import java.util.List;

public class Main {

    private static ServicioInventario servicio = new ServicioInventarioImpl();

    private static int contadorAltas = 0;
    private static int contadorBajas = 0;
    private static int contadorActualizaciones = 0;

    public static void main(String[] args) {
        while (true) {
            String menu = """
                    MINI TIENDA - Menú
                    1. Agregar producto
                    2. Listar inventario
                    3. Actualizar precio
                    4. Actualizar stock
                    5. Eliminar producto
                    6. Buscar producto por nombre
                    7. Salir
                    """;

            String opcion = JOptionPane.showInputDialog(menu);
            if (opcion == null) break;

            try {
                switch (opcion) {
                    case "1" -> agregarProducto();
                    case "2" -> listarInventario();
                    case "3" -> actualizarPrecio();
                    case "4" -> actualizarStock();
                    case "5" -> eliminarProducto();
                    case "6" -> buscarProducto();
                    case "7" -> {
                        mostrarResumen();
                        System.exit(0);
                    }
                    default -> JOptionPane.showMessageDialog(null, "Opción inválida.");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        }
    }

    private static void agregarProducto() throws Exception {
        String nombre = JOptionPane.showInputDialog("Nombre:");
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre obligatorio");

        String precioStr = JOptionPane.showInputDialog("Precio:");
        double precio = Double.parseDouble(precioStr);
        if (precio < 0) throw new IllegalArgumentException("Precio no puede ser negativo");

        String stockStr = JOptionPane.showInputDialog("Stock:");
        int stock = Integer.parseInt(stockStr);
        if (stock < 0) throw new IllegalArgumentException("Stock no puede ser negativo");

        Producto p = new Producto(0, nombre, precio, stock);
        if (servicio.agregarProducto(p)) {
            contadorAltas++;
            JOptionPane.showMessageDialog(null, "Producto agregado.");
        } else {
            JOptionPane.showMessageDialog(null, "No se pudo agregar.");
        }
    }

    private static void listarInventario() throws Exception {
        List<Producto> lista = servicio.listarInventario();
        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Inventario vacío.");
        } else {
            StringBuilder sb = new StringBuilder("Inventario:\n");
            for (Producto p : lista) {
                sb.append(p).append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        }
    }

    private static void actualizarPrecio() throws Exception {
        String idStr = JOptionPane.showInputDialog("ID producto a actualizar precio:");
        int id = Integer.parseInt(idStr);
        String precioStr = JOptionPane.showInputDialog("Nuevo precio:");
        double precio = Double.parseDouble(precioStr);
        if (precio < 0) throw new IllegalArgumentException("Precio no puede ser negativo");

        if (servicio.actualizarPrecio(id, precio)) {
            contadorActualizaciones++;
            JOptionPane.showMessageDialog(null, "Precio actualizado.");
        } else {
            JOptionPane.showMessageDialog(null, "Producto no encontrado.");
        }
    }

    private static void actualizarStock() throws Exception {
        String idStr = JOptionPane.showInputDialog("ID producto a actualizar stock:");
        int id = Integer.parseInt(idStr);
        String stockStr = JOptionPane.showInputDialog("Nuevo stock:");
        int stock = Integer.parseInt(stockStr);
        if (stock < 0) throw new IllegalArgumentException("Stock no puede ser negativo");

        if (servicio.actualizarStock(id, stock)) {
            contadorActualizaciones++;
            JOptionPane.showMessageDialog(null, "Stock actualizado.");
        } else {
            JOptionPane.showMessageDialog(null, "Producto no encontrado.");
        }
    }

    private static void eliminarProducto() throws Exception {
        String idStr = JOptionPane.showInputDialog("ID producto a eliminar:");
        int id = Integer.parseInt(idStr);
        if (servicio.eliminarProducto(id)) {
            contadorBajas++;
            JOptionPane.showMessageDialog(null, "Producto eliminado.");
        } else {
            JOptionPane.showMessageDialog(null, "Producto no encontrado.");
        }
    }

    private static void buscarProducto() throws Exception {
        String texto = JOptionPane.showInputDialog("Buscar productos por nombre (texto parcial):");
        if (texto == null || texto.isBlank()) return;

        List<Producto> encontrados = servicio.buscarPorNombre(texto);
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
                Resumen de operaciones realizadas:
                Altas: %d
                Bajas: %d
                Actualizaciones: %d
                Gracias por usar MiniTienda!
                """, contadorAltas, contadorBajas, contadorActualizaciones);

        JOptionPane.showMessageDialog(null, resumen);
    }
}