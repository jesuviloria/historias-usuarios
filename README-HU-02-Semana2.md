# README - MiniTienda App

## Descripción

MiniTienda es una aplicación sencilla desarrollada en **Java 21** usando **Maven** y el paquete base `com.minitienda.app`.  
Utiliza principios de Programación Orientada a Objetos (POO), estructuras de datos (ArrayList, HashMap) y menús interactivos con **JOptionPane** para gestionar un inventario de productos que incluye alimentos y electrodomésticos.

***

## 📁 Estructura del proyecto

```
HU-02-Semana2/
 ├── pom.xml
 └── src/
     ├── main/
     │   ├── java/
     │   │   └── com/
     │   │       └── minitienda/
     │   │           ├── Main.java
     │   │           └── model/
     │   │               ├── Producto.java
     │   │               ├── Alimento.java
     │   │               └── Electrodomestico.java
     │   └── resources/
     └── test/
         └── java/
```

- `model`: Contiene la clase abstracta `Producto` y sus subclases `Alimento` y `Electrodomestico`.
- `Main.java`: Contiene la lógica principal con menús, gestión de inventario, compras y estadísticas.

***

## 🔧 Uso y ejecución

1. Construir el proyecto con Maven:
   ```
   mvn clean package
   ```
2. Ejecutar la aplicación:
   ```
   mvn exec:java
   ```
   o
   ```
   java -jar target/Main-app-1.0.0.jar
   ```

***

## 🧩 Casos de uso principales

### CU01 – Agregar producto

- El usuario selecciona tipo (Alimento o Electrodoméstico).
- Ingresa nombre, precio y stock (validados para no permitir duplicados, vacío ni valores negativos).
- Se añade el producto al inventario (`ArrayList`) y su stock al `HashMap`.

### CU02 – Listar inventario

- Muestra todos los productos actuales con nombre, precio, stock y descripción (usando polimorfismo con `getDescripcion()`).

### CU03 – Comprar producto

- Pide nombre y cantidad a comprar.
- Valida existencia y stock suficiente en `HashMap`.
- Actualiza stock y agrega entrada al carrito de compras.

### CU04 – Mostrar estadísticas

- Encuentra y muestra el producto más caro y el más barato del inventario.

### CU05 – Buscar producto

- Permite búsqueda por coincidencias parciales en nombres, mostrando resultados detallados.

### CU06 – Salir y mostrar ticket final

- Al salir, se muestra un resumen con todos los productos comprados, cantidades y total a pagar.

***

## ✅ Validaciones y manejo de errores

- Se captura `NumberFormatException` para entradas numéricas usando `try/catch`.
- No se aceptan campos vacíos o con valores negativos para precios o stock.
- Mensajes de error y confirmación se muestran con `JOptionPane.showMessageDialog`.
- Evita duplicación de productos previniendo agregados con el mismo nombre.

***

## Buenas prácticas implementadas

- Uso de **encapsulación**: atributos privados y getters/setters en las clases.
- **Herencia** y **polimorfismo** para la clase `Producto` y sus subclases.
- Uso adecuado de **estructuras de datos** para inventario y stock (`ArrayList`, `HashMap`).
- Separación clara de responsabilidades: modelo de datos en `model`, lógica y UI en `MiniTiendaApp`.
- Menús interactivos simplificados y entendibles.

***