# README - MiniTienda App

## Descripción

MiniTienda es una aplicación sencilla desarrollada en **Java 21** bajo Maven, usando **Interfaces**, **JDBC básico** con PreparedStatement y menús interactivos con **JOptionPane**, que permite gestionar un inventario completo de productos en base de datos.

El proyecto está pensado para aprender integración de lógica de negocio desacoplada mediante interfaces, acceso a datos con JDBC y experiencia gráfica básica.

***

## 📁 Estructura del Proyecto

```
HU-03-Semana3/
 ├── pom.xml
 └── src/
     ├── main/
     │   ├── java/
     │   │   └── com/
     │   │       └── minitienda/
     │   │           ├── MiniTiendaApp.java            # Clase principal con menú y lógica UI
     │   │           ├── model/
     │   │           │   └── Producto.java             # POJO modelo Producto
     │   │           ├── repository/
     │   │           │   ├── RepositorioT.java         # Interfaz genérica CRUD
     │   │           │   └── ProductoRepositorio.java  # Implementación CRUD JDBC
     │   │           ├── service/
     │   │           │   ├── ServicioInventario.java    # Interfaz lógica negocio
     │   │           │   └── ServicioInventarioImpl.java # Implementación negocio con repositorio
     │   │           └── util/
     │   │               └── ConnectionFactory.java    # Manejo conexión base de datos
     │   └── resources/
     │       └── db.properties                          # Configuración JDBC URL usuario password driver
     └── test/
         └── java/ (pruebas unitarias opcionales)
```

***

## 🛠 Instalación y Uso

### Requisitos

- Java JDK 21 configurado en el entorno.
- MySQL u otro RDBMS con tabla `productos` creada:
  ```sql
  CREATE TABLE productos (
      id INT PRIMARY KEY AUTO_INCREMENT,
      nombre VARCHAR(100) UNIQUE NOT NULL,
      precio DECIMAL(10,2) NOT NULL,
      stock INT NOT NULL
  );
  ```
- Archivo `db.properties` correctamente configurado con URL, usuario y contraseña.

### Comandos Maven

- Compilar:
  ```
  mvn clean compile
  ```

- Ejecutar:
  ```
  mvn exec:java
  ```

- Empaquetar:
  ```
  mvn package
  java -jar target/minitienda-app-1.0.0.jar
  ```

***

## 🧩 Casos de Uso

### CU01 - Agregar Producto

- El usuario ingresa nombre, precio y stock, validando que no haya duplicados.
- Guarda el producto en base de datos.

### CU02 - Listar Inventario

- Muestra todos los productos con sus atributos actuales desde la BD.

### CU03 - Actualizar Precio

- Modifica el precio de un producto identificado por ID.

### CU04 - Actualizar Stock

- Modifica el stock para un producto dado.

### CU05 - Eliminar Producto

- Borra el producto identificado para mantener inventario actualizado.

### CU06 - Buscar Producto por Nombre

- Permite buscar productos mediante texto parcial en nombres, mostrando resultados coincidentes.

### CU07 - Salir

- Muestra resumen con conteo de altas, bajas y modificaciones realizadas durante la sesión.

***

## 📋 Validaciones y Manejo de Errores

- Control exhaustivo de entradas numéricas y vacías, con mensajes de error amigables.
- Gestiona errores SQL mostrando mensajes de excepción precisos.
- Usa `try-with-resources` para manejo seguro de conexiones y sentencias.
- Unified feedback a usuario vía JOptionPane.

***

## 🔒 Buenas Prácticas

- Diseño modular con interfaces para desacoplar lógica de negocio y acceso a datos.
- Uso de PreparedStatement para evitar inyección SQL.
- Código limpio, con manejo centralizado de excepciones.

***