# Repositorio de Historias de Usuario

Este repositorio contiene múltiples historias de usuario, donde cada rama representa una historia de usuario diferente.

## 📋 Estructura del Repositorio

Cada rama en este repositorio corresponde a una historia de usuario específica. Esto permite:

- **Desarrollo aislado**: Trabajar en cada historia sin afectar otras funcionalidades
- **Revisión independiente**: Revisar y aprobar cada historia por separado
- **Historial claro**: Mantener un registro organizado de cada implementación
- **Flexibilidad**: Poder integrar historias en diferentes momentos según prioridades

## 🌿 Convención de Nombres de Ramas

Las ramas siguen la siguiente nomenclatura:

```
feature/HU-[número]-[descripción-corta]
```

**Ejemplo:**
- `feature/HU-01-Semana1`
- `feature/HU-02-Semana2`
- `feature/HU-03-Semana3`

## 🚀 Cómo Trabajar con las Ramas

### Ver todas las historias disponibles
```bash
git branch -a
```

### Cambiar a una historia específica
```bash
git checkout feature/HU-01-Semana1
```

### Crear una nueva historia de usuario
```bash
git checkout -b feature/HU-XXX-nombre-historia
```

### Actualizar tu rama con los últimos cambios
```bash
git pull origin main
git checkout feature/HU-XXX-nombre-historia
git merge main
```

## 📝 Proceso de Integración

1. Desarrollar la historia en su rama correspondiente
2. Realizar commits descriptivos del progreso
3. Crear un Pull Request hacia la rama `main`
4. Solicitar revisión de código
5. Una vez aprobado, mergear a `main`

## 🔍 Lista de Historias de Usuario

| Rama                    | Estado | Descripción |
|-------------------------|--------|-------------|
| `feature/HU-01-ejemplo` | En desarrollo | Descripción de la historia |
| `feature/HU-02-ejemplo` | Pendiente | Descripción de la historia |

> **Nota**: Esta tabla debe actualizarse conforme se agreguen nuevas historias

## 📌 Importante

- No hacer commits directamente en `main`
- Cada historia debe tener su propia rama
- Mantener las ramas actualizadas con `main` regularmente
- Eliminar ramas remotas después de integrarlas (opcional)

## 🤝 Contribución

Para contribuir con una nueva historia de usuario:

1. Crea una nueva rama siguiendo la convención de nombres
2. Desarrolla la funcionalidad
3. Documenta los cambios
4. Crea un Pull Request con descripción detallada

---

**Última actualización**: Octubre 2025