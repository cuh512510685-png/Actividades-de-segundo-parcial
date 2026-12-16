# Diagrama de actividades

```mermaid
flowchart TD
 A([Inicio]) --> B[Leer solicitud] --> C{¿Reconocida?}
 C -- No --> E[Mostrar error] --> F([Fin])
 C -- Sí --> D[Crear prenda] --> V{¿Válida?}
 V -- No --> E
 V -- Sí --> M[Mostrar prenda] --> F
```

# Flujo CI/CD

```mermaid
flowchart LR
 Push --> Build --> Pruebas --> Artefacto --> Etiqueta{¿Tag v*?}
 Etiqueta -- Sí --> Release
```
