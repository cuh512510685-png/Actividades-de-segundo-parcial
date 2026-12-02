# Flujo agéntico de implementación

## Objetivo
Construir ejemplos pequeños y ejecutables de patrones aplicados al dominio de Berserker, una tienda de ropa deportiva.

## Etapas
1. **Agente analizador:** identifica el problema del dominio y el patrón adecuado.
2. **Agente diseñador:** define responsabilidades, interfaces y relaciones entre clases.
3. **Agente implementador:** genera las clases Java con nombres y mensajes en español.
4. **Agente verificador:** revisa compilación, ejecución y comportamiento esperado.

## Casos de uso
- Crear una variante de camiseta desde un prototipo sin compartir su lista mutable (Prototype).
- Consultar inventario usando un repositorio inyectado (Dependency Injection).
- Construir prendas mediante métodos estáticos descriptivos (Static Factory Method).
- Solicitar una prenda por tipo a una fábrica central (Simple Factory).
- Reutilizar bolsas de empaque disponibles (Object Pool).
- Cargar el catálogo al primer acceso (Lazy Initialization).
- Mantener configuración independiente por sucursal (Multiton).
- Localizar el servicio de ventas registrado (Service Locator).

## Validación
Cada clase incluye un método `main` para ejecutar el caso de uso. Se compilan en conjunto con JDK 17 o superior mediante el comando del README. Prototype demuestra copia independiente de una colección mutable.