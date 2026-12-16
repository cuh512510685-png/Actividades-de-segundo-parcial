# Documento de Diseño de Software (SDD) — Berserker

## 1. Arquitectura
Aplicación monolítica de consola organizada por capas/paquetes:
- `app`: punto de entrada e interacción de consola.
- `flujo`: orquesta el caso de uso.
- `agentes`: analiza, selecciona y verifica.
- `fabrica`: creador abstracto y fábricas concretas.
- `modelo`: abstracción Prenda y productos concretos.

No hay persistencia, servicios remotos ni integración con IA externa.

## 2. Diseño Factory Method
- Producto: `Prenda`.
- Productos concretos: `Camiseta`, `Pantalon`, `Sudadera`.
- Creador: `FabricaPrendas`.
- Creadores concretos: `FabricaCamiseta`, `FabricaPantalon`, `FabricaSudadera`.
- Cliente/orquestación: `FlujoAgentico` junto con `AgenteSelector`.

El método `crearPrenda()` permite que cada fábrica concreta decida qué clase instanciar.

## 3. Componentes, cohesión y acoplamiento
| Componente | Responsabilidad | Evaluación |
|---|---|---|
| AgenteAnalizador | Normalizar e identificar tipo de prenda | Cohesión alta; conoce palabras clave |
| AgenteSelector | Resolver tipo a fábrica concreta | Acoplamiento explícito con fábricas; centralizado en un mapa |
| FlujoAgentico | Coordinar análisis, creación y verificación | Cohesión alta como orquestador; crea agentes directamente |

Mejoras posibles: inyectar agentes por constructor para desacoplar el flujo y mover sinónimos a un catálogo configurable. Son propuestas, no cambios implementados.

## 4. Refactorización
El selector utiliza un mapa `Map<String, Supplier<FabricaPrendas>>` en lugar de un bloque switch. Agregar una fábrica requiere registrar una entrada en el mapa y ampliar el analizador. La validación de tipo nulo evita una NullPointerException y produce IllegalArgumentException.

## 5. Datos y seguridad
No se almacenan datos ni credenciales. Los precios son constantes en las clases de producto. La validación se limita a la solicitud y a los datos básicos de la prenda.

## 6. Decisiones y limitaciones
Se mantiene una aplicación de consola sin framework ni base de datos para reducir complejidad y dependencias. Los precios son fijos y se procesa una prenda por ejecución.
