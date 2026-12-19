---
title: SRS - Berserker
---
# Alcance
Aplicación de consola que fabrica una prenda (camiseta, pantalón o sudadera) a partir de una solicitud escrita. Fuera de alcance: pagos, inventario, interfaz gráfica y base de datos.

# Requisitos
Origen de todos: enunciado académico y código inicial; deben confirmarse con una persona usuaria.

| ID | Requisito | Prioridad | Criterio | Estado |
|---|---|---|---|---|
| RF01 | Identificar camiseta, pantalón o sudadera en el texto | Alta | Devuelve el tipo correcto | Implementado |
| RF02 | Seleccionar la fábrica concreta | Alta | Fábrica del tipo pedido | Implementado |
| RF03 | Crear la prenda mediante Factory Method | Alta | Nombre del producto correcto | Implementado |
| RF04 | Verificar nombre y precio | Media | Rechaza productos inválidos | Implementado |
| RF05 | Entregar la prenda con descripción y precio | Alta | Flujo completo correcto | Implementado |
| RF06 | Rechazar entradas vacías o no soportadas | Alta | Error controlado | Implementado |
| RNF01 | Aceptar mayúsculas y minúsculas | Media | SUDADERA se reconoce | Implementado |
| RNF02 | Ejecutar con JDK 17 sin dependencias externas | Media | Pipeline con JDK 17 en verde | Pendiente de CI |

# Restricciones y reglas de negocio
Java 17 o superior. Precio mayor que cero. Se atiende una prenda por solicitud.
