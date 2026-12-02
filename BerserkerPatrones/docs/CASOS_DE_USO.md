# Casos de uso de patrones – Berserker

| Patrón | Actor | Caso de uso | Resultado esperado |
|---|---|---|---|
| Prototype | Diseñador | Duplica una camiseta ya configurada para crear una variante. | La copia tiene sus propios detalles modificables. |
| Dependency Injection | Encargado de inventario | Consulta una prenda a través del servicio con repositorio inyectado. | El servicio no crea ni selecciona su repositorio concreto. |
| Static Factory Method | Vendedor | Solicita una camiseta o sudadera con un método estático descriptivo. | Se obtiene una prenda inicializada. |
| Simple Factory | Vendedor | Solicita una prenda indicando su tipo. | La fábrica selecciona la implementación concreta. |
| Object Pool | Empacador | Solicita y devuelve una bolsa de empaque. | Los objetos liberados pueden reutilizarse. |
| Lazy Initialization | Cliente | Abre el catálogo por primera vez. | Los datos se cargan al primer acceso. |
| Multiton | Administrador | Consulta configuración de una sucursal. | Existe una instancia por clave de sucursal. |
| Service Locator | Aplicación | Localiza el servicio de ventas registrado. | La aplicación obtiene el servicio por su tipo. |

## Alcance
Los ejemplos son demostraciones didácticas en memoria; no conectan con bases de datos ni servicios externos.