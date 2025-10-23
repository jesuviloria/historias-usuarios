Aquí tienes un README profesional para tu proyecto académico en **Java 21 con Maven y Swing**, incluyendo la estructura completa del proyecto y los casos de uso derivados de las historias de usuario HU01–HU05 (registro, cálculo, visualización, persistencia y login).[1][4][5]

***

# Sistema Académico Swing – Java 21 (Maven)

Aplicación de escritorio para la gestión de estudiantes, diseñada con **Java 21**, **Swing** y **Maven**.  
Permite registrar estudiantes, calcular promedios, visualizar la lista completa, guardar y cargar datos en archivos CSV, y gestionar el acceso mediante un login simple.

***

## 📁 Estructura del Proyecto

```
sistema-academico-swing/
 ├── pom.xml
 └── src/
     ├── main/
     │   ├── java/
     │   │   └── app/
     │   │       ├── Main.java
     │   │       ├── model/
     │   │       │    └── Estudiante.java
     │   │       ├── service/
     │   │       │    ├── ArchivoService.java
     │   │       │    ├── CalculoService.java
     │   │       │    └── UsuarioService.java
     │   │       └── view/
     │   │            ├── LoginFrame.java
     │   │            └── RegistroEstudianteFrame.java
     │   └── resources/
     └── test/
         └── java/
```

### Descripción de paquetes

| Paquete | Descripción |
|----------|--------------|
| `app.model` | Contiene las clases de entidades. En este caso, `Estudiante`. |
| `app.service` | Implementa la lógica de negocio, validaciones y utilidades (cálculos, autenticación, persistencia de datos). |
| `app.view` | Contiene las interfaces gráficas (`LoginFrame`, `RegistroEstudianteFrame`), construidas con Swing. |
| `app` | Contiene la clase `Main.java`, punto de entrada del sistema. |

***

## ⚙️ Tecnologías Utilizadas

- **Java 21**
- **Maven** (gestión de dependencias y build)
- **Swing** (interfaz gráfica)
- **CSV (IO estándar)** para persistencia
- **Modelo MVC** estructurado por capas

***

## 🚀 Ejecución

Compila y ejecuta el proyecto desde la raíz:

```bash
mvn clean package
mvn exec:java -Dexec.mainClass="app.Main"
```

El programa abrirá la pantalla de **Login**, que valida las credenciales del usuario.  
Por defecto:
```
Usuario: admin
Contraseña: 1234
```

***

## 🧩 Casos de Uso Principales

### **CU01 – Registro de estudiante**

**Actor:** Usuario (Administrador o Profesor)  
**Objetivo:** Registrar datos básicos y calificaciones del estudiante.  
**Flujo principal:**
1. El usuario completa los campos de nombre, edad y tres notas.
2. Presiona “Guardar”.
3. El sistema valida los valores y agrega el registro a la tabla.
4. La tabla se actualiza en pantalla.

**Validaciones:**
- Campos obligatorios.
- Notas numéricas entre 0 y 5.

***

### **CU02 – Cálculo de estadísticas**

**Actor:** Usuario  
**Objetivo:** Obtener información del rendimiento del estudiante.  
**Flujo:**
1. El usuario selecciona el botón “Calcular”.
2. El sistema toma el último registro ingresado y calcula:
    - Promedio general
    - Nota máxima
    - Estado (aprobado/reprobado)
3. Muestra los resultados en un `JOptionPane`.

***

### **CU03 – Visualización de lista**

**Actor:** Usuario  
**Objetivo:** Ver todos los estudiantes registrados.  
**Flujo:**
1. Cada vez que se agrega o carga un estudiante, la tabla (`JTable`) se refresca automáticamente.
2. Se permite comparar de forma visual las notas de los estudiantes.

***

### **CU04 – Persistencia CSV**

**Actor:** Usuario  
**Objetivo:** Guardar o cargar la información en un archivo CSV.  
**Flujo de guardar:**
1. El usuario selecciona “Guardar CSV”.
2. Escoge la ruta mediante un `JFileChooser`.
3. El sistema genera un archivo con encabezados: `id, nombre, edad, nota1, nota2, nota3`.

**Flujo de carga:**
1. El usuario selecciona “Cargar CSV”.
2. Selecciona un archivo válido.
3. El sistema valida estructura y carga los datos en memoria.
4. Se actualiza la tabla.

***

### **CU05 – Inicio de sesión**

**Actor:** Usuario (Administrador)  
**Objetivo:** Controlar el acceso a la aplicación.  
**Flujo:**
1. El usuario ingresa su nombre y contraseña.
2. Si las credenciales son correctas, se accede al frame de registro.
3. Si son incorrectas, se muestra un mensaje de error.

**Datos por defecto:**
- Usuario: `admin`
- Contraseña: `1234`

***

## 🔒 Buenas Prácticas Aplicadas

- Validaciones exhaustivas en formularios y carga de archivos.
- Separación entre capa lógica (`service`) y presentación (`view`).
- Limpieza de contraseñas en memoria.
- Comentarios claros y código documentado.
- Uso de `try/catch` con mensajes descriptivos.

***

## 📚 Próximos pasos

- Implementar eliminación y edición de estudiantes.
- Integrar persistencia con base de datos (MySQL o H2).
- Agregar roles múltiples al sistema (administrador, docente, estudiante).
- Incluir reportes en PDF y gráficas de rendimiento.

***