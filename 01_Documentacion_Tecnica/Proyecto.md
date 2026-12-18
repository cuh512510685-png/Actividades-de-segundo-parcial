# Proyecto integrador Berserker

## 1. Visión y problema
Berserker es una tienda de ropa urbana con identidad visual oscura, roja y motivos de lobo/luna roja. Un catálogo digital permite consultar prendas, filtrar por tipo y preparar una selección sin depender de atención manual.

## 2. Objetivo
Diseñar un prototipo web ligero que muestre el catálogo de Berserker y permita preparar un pedido demostrativo.

## 3. Alcance
Incluye catálogo, búsqueda, filtro, carrito, cálculo de total y aviso de confirmación. No incluye backend, autenticación, persistencia, inventario conectado, facturación, pagos ni logística real.

## 4. Usuarios
- Cliente/visitante: explora, busca, filtra y prepara el carrito.
- Administrador de catálogo: modifica los datos de productos en el código.
- Equipo técnico: mantiene, prueba y documenta el sistema.

## 5. Requisitos funcionales
| ID | Requisito | Prioridad |
|---|---|---|
| RF-01 | Mostrar prendas con nombre, categoría, descripción, tallas y precio | Alta |
| RF-02 | Buscar por texto | Alta |
| RF-03 | Filtrar por categoría | Alta |
| RF-04 | Agregar artículos al carrito | Alta |
| RF-05 | Incrementar y reducir cantidades | Alta |
| RF-06 | Eliminar artículos | Media |
| RF-07 | Calcular total en MXN | Alta |
| RF-08 | Mostrar aviso de pedido demostrativo | Media |
| RF-09 | Adaptar la interfaz a móvil y escritorio | Alta |

## 6. Requisitos no funcionales
- Rendimiento: aplicación estática sin dependencias externas.
- Usabilidad: controles visibles y mensajes claros.
- Compatibilidad: navegadores modernos con JavaScript.
- Mantenibilidad: código sencillo y documentado.
- Seguridad: no recopilar información personal ni bancaria.

## 7. Reglas de negocio
1. Los precios se muestran en pesos mexicanos.
2. La cantidad no puede ser negativa.
3. Los identificadores de productos son únicos.
4. Productos y precios son datos ficticios.
5. Confirmar solo presenta un mensaje; no procesa pagos.

## 8. Casos de uso
**CU-01 Consultar catálogo:** el visitante abre la página y visualiza las prendas.
**CU-02 Buscar:** escribe un término y ve coincidencias.
**CU-03 Filtrar:** selecciona una categoría y se actualiza el catálogo.
**CU-04 Agregar:** pulsa agregar y aumenta la cantidad del carrito.
**CU-05 Modificar:** cambia cantidades o elimina una línea; el total se recalcula.
**CU-06 Confirmar:** solicita confirmación y recibe un aviso que aclara que es una simulación.

## 9. Diseño técnico
Arquitectura cliente estática: HTML para estructura, CSS para presentación y JavaScript para catálogo, filtros y carrito. El modelo contiene Producto (id, nombre, categoría, precio, tallas, descripción), LíneaCarrito (productoId, cantidad) y Carrito (líneas, subtotal, total).

### Diagrama de casos de uso (PlantUML)
```plantuml
@startuml
left to right direction
actor Visitante
rectangle Berserker {
 usecase "Consultar catálogo" as A
 usecase "Buscar prendas" as B
 usecase "Filtrar categoría" as C
 usecase "Agregar al carrito" as D
 usecase "Modificar pedido" as E
 usecase "Confirmar demostración" as F
}
Visitante --> A
Visitante --> B
Visitante --> C
Visitante --> D
Visitante --> E
Visitante --> F
@enduml
```

### Diagrama de clases (PlantUML)
```plantuml
@startuml
class Producto { id; nombre; categoria; precio; tallas }
class LineaCarrito { productoId; cantidad }
class Carrito { lineas; agregar(); cambiarCantidad(); total() }
Carrito "1" o-- "*" LineaCarrito
LineaCarrito --> Producto
@enduml
```

## 10. Plan de trabajo
1. Levantamiento de necesidades.
2. Especificación de requisitos y casos de uso.
3. Diseño visual y modelo de dominio.
4. Implementación del catálogo y carrito.
5. Pruebas funcionales y responsivas.
6. Documentación y liberación.

## 11. Riesgos y trabajo futuro
La falta de backend impide persistir pedidos y administrar inventario. Para producción se necesitarían API, base de datos, autenticación segura, panel administrativo, validación de existencias, proveedor de pago certificado, avisos de privacidad y pruebas de seguridad.

## 12. Conclusión
El prototipo cubre el flujo académico básico de exploración y preparación de un pedido. No debe presentarse como plataforma transaccional de producción.
