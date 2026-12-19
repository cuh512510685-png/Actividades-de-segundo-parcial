---
title: SDD - Berserker
---
# Arquitectura
Monolito de consola por capas: app, flujo (orquestador), agentes (reglas locales, sin IA externa), fábrica y modelo. Suficiente para el alcance y sin dependencias externas.

# Componentes, acoplamiento y cohesión
| Componente | Responsabilidad | Acoplamiento y mejora |
|---|---|---|
| AgenteAnalizador | Interpretar texto | Bajo; cohesión alta. Mejora: catálogo de sinónimos |
| AgenteSelector | Elegir fábrica | Conoce las fábricas concretas; concentrado en un mapa |
| FlujoAgentico | Orquestar | Crea sus agentes; mejora: inyectarlos por constructor |

# Patrón Factory Method
Problema: crear prendas sin que el flujo dependa de clases concretas. Creador: FabricaPrendas; concretos: FabricaCamiseta, FabricaPantalon, FabricaSudadera; producto: Prenda.

# Refactorización: de switch a mapa de fábricas
Antes, la selección se resolvía con un `switch` que construía directamente cada fábrica. Después, se usa un `Map<String, Supplier<FabricaPrendas>>` para centralizar el registro. Esto reduce la modificación del selector al incorporar una fábrica, aunque el analizador también debe reconocer el nuevo tipo.

# Datos, seguridad e infraestructura
Sin persistencia: ER, modelo de datos y diccionario no aplican. Se validan entradas; no hay credenciales ni datos personales. Se distribuye como JAR.
