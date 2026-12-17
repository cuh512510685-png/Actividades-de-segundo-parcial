# Especificación de Requisitos de Software (SRS) — Berserker

## 1. Propósito
Definir los requisitos verificables de una aplicación de consola que recibe una solicitud de prenda y devuelve un producto creado mediante Factory Method.

## 2. Alcance
El sistema reconoce camiseta/playera, pantalón y sudadera; selecciona una fábrica, crea el producto, valida sus datos y muestra nombre, descripción y precio en MXN. Quedan fuera de alcance pagos, inventario, persistencia, interfaz gráfica y gestión de pedidos.

## 3. Usuarios y entorno
- Usuario principal: operador que introduce una solicitud en consola.
- Entorno: Java 17 o superior, sin dependencias externas.
- Interfaz: entrada y salida estándar.

## 4. Requisitos funcionales
| ID | Requisito | Prioridad | Criterio de aceptación |
|---|---|---|---|
| RF01 | Identificar camiseta, playera, pantalón o sudadera en el texto | Alta | El analizador devuelve el tipo canónico correcto |
| RF02 | Seleccionar la fábrica concreta correspondiente | Alta | El selector devuelve la fábrica del tipo reconocido |
| RF03 | Crear el producto mediante Factory Method | Alta | La fábrica crea un objeto de la clase de producto correcta |
| RF04 | Verificar que el producto, nombre y precio sean válidos | Media | Un producto nulo o con datos inválidos no se acepta |
| RF05 | Mostrar nombre, descripción y precio | Alta | El resultado presenta los tres datos |
| RF06 | Rechazar entradas vacías o tipos no soportados con error controlado | Alta | Se informa el error sin mostrar una prenda inexistente |

## 5. Requisitos no funcionales
| ID | Requisito | Prioridad | Criterio |
|---|---|---|---|
| RNF01 | Reconocer entradas en mayúsculas y minúsculas | Media | `SUDADERA` se reconoce |
| RNF02 | Ejecutarse en JDK 17 sin dependencias externas | Media | Compilación y pruebas CI con JDK 17 |
| RNF03 | Mantener responsabilidades separadas por paquetes | Media | App, flujo, agentes, fábrica y modelo separados |

## 6. Reglas y restricciones
- Precio mayor que cero.
- Una prenda por solicitud.
- Los tipos no soportados deben rechazarse.
- Java 17 o superior.

## 7. Trazabilidad
RF01: AgenteAnalizador / CP01–CP04. RF02: AgenteSelector / CP05. RF03: fábricas / CP06. RF04: AgenteVerificador / CP07–CP08. RF05: FlujoAgentico / CP09. RF06: analizador y selector / CP10–CP13. Regla «una prenda por solicitud»: analizador / CP14–CP16. RNF02 queda pendiente de evidencia de ejecución CI.

## 8. Validación pendiente
Los requisitos se derivan del enunciado académico y de la implementación recibida. Falta una validación documentada con un usuario/representante del cliente; no se afirma que se haya realizado.
