Aquí tienes un README para la última versión de MiniTienda con Arquitectura por Capas y manejo de excepciones personalizadas en Java 21, Maven y MySQL:

***

# README - MiniTienda App (Arquitectura por Capas)

## Descripción

Proyecto MiniTienda desarrollado con Java 21, organizado en capas separadas para presentación, negocio, persistencia y dominio, empleando manejo de excepciones personalizadas para robustez.

Permite gestionar productos de inventario (alta, baja, actualización, búsqueda) con persistencia en MySQL usando JDBC y PreparedStatements. La experiencia usuario es con JOptionPane.

***

## Estructura del Proyecto

```
HU-04-Semana4/
 ├── pom.xml
 └── src/
     ├── main/
     │   ├── java/
     │   │   └── com/minitienda/app/
     │   │        ├── MainApp.java                 # UI y menú principal
     │   │        ├── domain/
     │   │        │   └── Producto.java            # Modelo de dominio
     │   │        ├── dao/
     │   │        │   ├── ProductoDAO.java          # Interface DAO
     │   │        │   └── ProductoDAOImpl.java      # Implementación JDBC con manejo excepciones
     │   │        ├── service/
     │   │        │   ├── InventarioServiceLocal.java   # Interfaz servicio negocio
     │   │        │   └── InventarioServiceImpl.java    # Implementación con validaciones y excepciones
     │   │        ├── exceptions/
     │   │        │   ├── DatoInvalidoException.java
     │   │        │   ├── DuplicadoException.java
     │   │        │   └── PersistenciaException.java
     │   │        └── util/
     │   │            └── ConnectionFactory.java   # Gestión de conexiones DB
     │   └── resources/
     │       └── db.properties                      # Configuraciones JDBC
     └── test/
         └── java/
```

***

## Casos de Uso Principales

### CU01 - Agregar Producto

Solicita nombre, precio y stock con validaciones.  
Valida duplicados lanzando `DuplicadoException`.

### CU02 - Listar Productos

Consulta todos los productos y los muestra en listado.

### CU03 - Actualizar Producto

Permite modificar atributos de producto tras validar datos.

### CU04 - Eliminar Producto

Elimina producto seleccionado por su ID.

### CU05 - Buscar Producto

Búsqueda con coincidencias parciales en nombre.

### CU06 - Salir

Muestra resumen con cantidad de operaciones realizadas exitosamente.

***

## Validaciones y Excepciones

- `DatoInvalidoException`: Datos incorrectos o vacíos.
- `DuplicadoException`: Cuando el nombre ya existe en BD.
- `PersistenciaException`: Errores en capa DAO y BD.
- Validaciones en capa negocio antes de persistir.
- Manejo de errores controlado para buena experiencia usuario.

***

## Uso

- Crear base de datos con tabla `productos` según esquema esperado.
- Configurar conexión en `db.properties`.
- Compilar y ejecutar con Maven:

```
mvn clean compile
mvn exec:java
```

***