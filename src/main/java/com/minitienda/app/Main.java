package com.minitienda.app;

import com.minitienda.app.models.*;

import javax.swing.*;
import java.util.*;

public class Main {

    private final List<Producto> listaProductos = new ArrayList<>();
    private final Map<String, Integer> stock = new HashMap<>();
    private final Map<Producto, Integer> carrito = new HashMap<>();

    public void iniciar() {
        String menu = """
                MINI TIENDA - Menú principal
                1 - Agregar producto
                2 - Listar inventario
                3 - Comprar producto
                4 - Estadísticas
                5 - Buscar producto
                6 - Salir
                """;

        while (true) {
            String opcion = JOptionPane.showInputDialog(menu);
            if (opcion == null) break;

            try {
                switch (opcion) {
                    case "1" -> agregarProducto();
                    case "2" -> listarInventario();
                    case "3" -> comprarProducto();
                    case "4" -> mostrarEstadisticas();
                    case "5" -> buscarProducto();
                    case "6" -> {
                        mostrarTicketFinal();
                        return;
                    }
                    default -> JOptionPane.showMessageDialog(null, "Opción inválida.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        }
    }

    private void agregarProducto() {
        String tipo = JOptionPane.showInputDialog("Tipo de producto (Alimento o Electrodoméstico):");
        if (tipo == null || tipo.isBlank()) throw new IllegalArgumentException("Tipo requerido");

        tipo = tipo.toLowerCase(Locale.ROOT);

        if (!tipo.equals("alimento") && !tipo.equals("electrodoméstico")) {
            JOptionPane.showMessageDialog(null, "Debe ser Alimento o Electrodoméstico");
            return;
        }

        String nombre = JOptionPane.showInputDialog("Nombre del producto:");
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre requerido");

        if (existeProducto(nombre)) {
            JOptionPane.showMessageDialog(null, "Producto ya existe en inventario.");
            return;
        }

        String precioStr = JOptionPane.showInputDialog("Precio:");
        double precio = Double.parseDouble(precioStr);
        if (precio < 0) throw new IllegalArgumentException("Precio no puede ser negativo");

        String stockStr = JOptionPane.showInputDialog("Stock:");
        int cantidadStock = Integer.parseInt(stockStr);
        if (cantidadStock < 0) throw new IllegalArgumentException("Stock no puede ser negativo");

        Producto p;
        if ("alimento".equals(tipo)) {
            p = new Alimento(nombre, precio);
        } else {
            p = new Electrodomestico(nombre, precio);
        }

        listaProductos.add(p);
        stock.put(nombre, cantidadStock);

        JOptionPane.showMessageDialog(null, "Producto agregado: " + p.getDescripcion());
    }

    private boolean existeProducto(String nombre) {
        return listaProductos.stream()
                .anyMatch(p -> p.getNombre().equalsIgnoreCase(nombre));
    }

    private void listarInventario() {
        if (listaProductos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Inventario vacío.");
            return;
        }
        StringBuilder sb = new StringBuilder("Inventario actual:\n");
        for (Producto p : listaProductos) {
            int stk = stock.getOrDefault(p.getNombre(), 0);
            sb.append(String.format("%s - Precio: %.2f - Stock: %d - %s\n",
                    p.getNombre(), p.getPrecio(), stk, p.getDescripcion()));
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    private void comprarProducto() {
        String nombre = JOptionPane.showInputDialog("Nombre del producto a comprar:");
        if (nombre == null || nombre.isBlank()) return;

        Producto p = buscarPorNombre(nombre);
        if (p == null) {
            JOptionPane.showMessageDialog(null, "Producto no encontrado");
            return;
        }

        String cantidadStr = JOptionPane.showInputDialog("Cantidad:");
        int cantidad = Integer.parseInt(cantidadStr);

        int stk = stock.getOrDefault(p.getNombre(), 0);
        if (cantidad <= 0) {
            JOptionPane.showMessageDialog(null, "Cantidad debe ser positiva");
            return;
        }

        if (cantidad > stk) {
            JOptionPane.showMessageDialog(null, "No hay suficiente stock, disponible: " + stk);
            return;
        }

        stock.put(p.getNombre(), stk - cantidad);
        carrito.put(p, carrito.getOrDefault(p, 0) + cantidad);

        JOptionPane.showMessageDialog(null, "Producto comprado: " + p.getNombre() + " x" + cantidad);
    }

    private Producto buscarPorNombre(String nombre) {
        return listaProductos.stream()
                .filter(p -> p.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElse(null);
    }

    private void mostrarEstadisticas() {
        if (listaProductos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos en inventario.");
            return;
        }
        Producto max = listaProductos.stream().max((a, b) -> Double.compare(a.getPrecio(), b.getPrecio())).orElse(null);
        Producto min = listaProductos.stream().min((a, b) -> Double.compare(a.getPrecio(), b.getPrecio())).orElse(null);

        JOptionPane.showMessageDialog(null,
                "Producto más caro: " + max.getNombre() + " ($" + max.getPrecio() + ")\n" +
                        "Producto más barato: " + min.getNombre() + " ($" + min.getPrecio() + ")");
    }

    private void buscarProducto() {
        String texto = JOptionPane.showInputDialog("Buscar productos (coincidencias parciales por nombre):");
        if (texto == null || texto.isBlank()) return;

        StringBuilder sb = new StringBuilder("Productos encontrados:\n");
        texto = texto.toLowerCase(Locale.ROOT);

        boolean encontrado = false;
        for (Producto p : listaProductos) {
            if (p.getNombre().toLowerCase(Locale.ROOT).contains(texto)) {
                int stk = stock.getOrDefault(p.getNombre(), 0);
                sb.append(String.format("%s - Precio: %.2f - Stock: %d - %s\n",
                        p.getNombre(), p.getPrecio(), stk, p.getDescripcion()));
                encontrado = true;
            }
        }
        if (!encontrado) {
            sb = new StringBuilder("No se encontraron productos.");
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    private void mostrarTicketFinal() {
        if (carrito.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No realizó compras.");
            return;
        }
        double total = 0.0;
        StringBuilder sb = new StringBuilder("Ticket final:\n");
        for (Map.Entry<Producto, Integer> entry : carrito.entrySet()) {
            Producto p = entry.getKey();
            int cant = entry.getValue();
            double subtotal = p.getPrecio() * cant;
            total += subtotal;
            sb.append(String.format("%s x%d = $%.2f\n", p.getNombre(), cant, subtotal));
        }
        sb.append(String.format("Total a pagar: $%.2f\n", total));
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Main().iniciar();
        });
    }
}