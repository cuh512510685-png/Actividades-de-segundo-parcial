# Berserker – Patrones de creación y gestión de objetos

Proyecto académico en Java 17 con ejemplos independientes basados en la tienda ficticia de ropa deportiva Berserker.

## Patrones incluidos
1. **Prototype:** clona una camiseta configurada. La copia duplica también la lista mutable de detalles.
2. **Dependency Injection:** inyecta el repositorio de prendas en el servicio mediante constructor.
3. **Static Factory Method:** ofrece métodos estáticos con nombre para crear prendas.
4. **Simple Factory:** centraliza la elección de la clase concreta según el tipo solicitado.
5. **Object Pool:** reutiliza bolsas de empaque liberadas al conjunto de objetos disponibles.
6. **Lazy Initialization:** carga el catálogo solamente cuando se consulta por primera vez.
7. **Multiton:** conserva una instancia de configuración por sucursal.
8. **Service Locator:** registra y localiza servicios mediante su tipo.

## Ejecutar
Desde la raíz del repositorio:

```bash
javac -d out $(find BerserkerPatrones/src -name "*.java")
java -cp out com.berserker.prototype.PruebaPrototype
java -cp out com.berserker.dependencyinjection.PruebaInyeccion
java -cp out com.berserker.staticfactorymethod.PruebaMetodoFabrica
java -cp out com.berserker.simplefactory.PruebaFabricaSimple
java -cp out com.berserker.objectpool.PruebaObjectPool
java -cp out com.berserker.lazyinitialization.PruebaCargaDiferida
java -cp out com.berserker.multiton.PruebaMultiton
java -cp out com.berserker.servicelocator.PruebaLocalizador
```

## Nota de clasificación
Prototype es un patrón creacional GoF. Dependency Injection es una técnica de inversión de control; Static Factory Method, Simple Factory, Object Pool, Lazy Initialization, Multiton y Service Locator son patrones o técnicas relacionados con creación, ciclo de vida o localización de objetos, pero no forman todos parte de los 23 patrones GoF.

## Estructura
Cada ejemplo está separado en su propio paquete y contiene una clase ejecutable con `main`. Los comentarios y mensajes están en español.

## Flujo agéntico
Consulta [docs/flujo_agentico.md](docs/flujo_agentico.md) para ver el proceso de análisis, diseño, implementación y validación.

# Patrones estructurales GoF y complementarios

Se agregaron seis casos de uso independientes en Java para el proyecto Berserker:

| Patrón | Caso de uso |
|---|---|
| Adapter | Integra un proveedor de cobro antiguo cuya interfaz usa SKU, unidades y centavos. El cliente depende de `ProcesadorPago`; el adaptador traduce los datos y delega sin modificar al proveedor. |
| Decorator | Añade estampado y empaque premium a una camiseta, incluyendo sus costos. |
| Composite | Agrupa productos y paquetes de prendas bajo una interfaz común y calcula el total. |
| Business Delegate | El cliente web envía pedidos mediante un delegado que selecciona el servicio de negocio. |
| Role Object | Un usuario puede asumir roles de vendedor y administrador. |
| Extension Object | Una prenda recibe extensiones opcionales de garantía e instrucciones de cuidado. |

## Estructura adicional

```text
src/com/berserker/
  adapter/
  decorator/
  composite/
  businessdelegate/
  roleobject/
  extensionobject/
docs/
  flujo_agentico_estructurales.md
  uml/estructurales/
    adapter_clases.svg
    adapter_secuencia.svg
    decorator_clases.svg
    decorator_secuencia.svg
    composite_clases.svg
    composite_secuencia.svg
    businessdelegate_clases.svg
    businessdelegate_secuencia.svg
    roleobject_clases.svg
    roleobject_secuencia.svg
    extensionobject_clases.svg
    extensionobject_secuencia.svg
  infografia_patrones_estructurales.pdf
```

## Requisitos y ejecución

- JDK 17 o superior.
- Desde la raíz del repositorio, compilar todos los ejemplos:

```bash
javac -d out $(find BerserkerPatrones/src -name "*.java")
```

- Ejecutar cada caso:

```bash
java -cp out com.berserker.adapter.PruebaAdapter
java -cp out com.berserker.decorator.PruebaDecorator
java -cp out com.berserker.composite.PruebaComposite
java -cp out com.berserker.businessdelegate.PruebaBusinessDelegate
java -cp out com.berserker.roleobject.PruebaRoleObject
java -cp out com.berserker.extensionobject.PruebaExtensionObject
```

## Diagramas e infografía

Los diagramas de clases y secuencia están en formato SVG dentro de `docs/uml/estructurales/`. La infografía PDF reúne definición, funcionamiento, cuándo usar cada patrón, ventajas y limitaciones.

## Alcance de los patrones

Adapter, Decorator y Composite son patrones estructurales GoF. Business Delegate, Role Object y Extension Object son patrones estructurales complementarios y no pertenecen al catálogo clásico de 23 patrones GoF.

Consulta `docs/flujo_agentico_estructurales.md` para el objetivo, entradas, etapas, agentes, archivos generados y validación humana.


### Detalle del caso Adapter (criterio de aceptación)

**Incompatibilidad resuelta:** la tienda necesita procesar un `Pedido` con código de producto, cantidad y total expresado en pesos (`BigDecimal`). El proveedor existente `SistemaCobroAntiguo` no ofrece esa interfaz: recibe un SKU, unidades y el importe entero en centavos. El proveedor se conserva sin modificaciones.

**Responsabilidades:**
- **Cliente (`ClienteTienda`):** utiliza únicamente la interfaz objetivo `ProcesadorPago` y entrega el pedido. No conoce la clase incompatible.
- **Adaptador (`PasarelaPagoAdapter`):** implementa `ProcesadorPago`, recibe el proveedor antiguo, normaliza el SKU, convierte pesos a centavos y delega la operación.
- **Proveedor (`SistemaCobroAntiguo`):** ejecuta el cobro con su contrato original; no conoce al cliente ni al adaptador.

**Ejecución demostrativa:** el método `main` crea el proveedor, lo envuelve con el adaptador y entrega un pedido por medio de `ClienteTienda`. La consola muestra el SKU normalizado, la cantidad y los centavos recibidos por el proveedor.

**Limitación principal:** cada diferencia de interfaz debe traducirse y mantenerse en el adaptador. Si el proveedor cambia su contrato o aparecen muchos casos especiales, la capa de adaptación puede crecer y requerir pruebas adicionales.


# Patrones estructurales complementarios y GoF (segunda entrega)

Se incorporan seis casos ejecutables adicionales:

| Patrón | Caso de uso |
|---|---|
| DTO | Convierte la entidad Usuario en UsuarioDTO. La entidad conserva la contraseña, pero el mapper solo transfiere nombre y correo; la respuesta JSON comprueba que el dato sensible no se expone. |
| Remote Facade | Una operación de la fachada remota coordina inventario, precios y pedidos para un cliente/API. |
| Facade | Simplifica el proceso de compra coordinando inventario, pago y envío. |
| Proxy | Controla permisos y carga de forma diferida un reporte de ventas. |
| Bridge | Separa tipos de notificación de los canales Correo y SMS. |
| Flyweight | Comparte modelos de prendas y mantiene stock/sucursal como estado externo. |

## Estructura adicional

- Java: `src/com/berserker/dto/`, `remotefacade/`, `facade/`, `proxy/`, `bridge/` y `flyweight/`.
- Flujo agéntico: [docs/flujo_agentico_patrones_estructurales.md](docs/flujo_agentico_patrones_estructurales.md).
- UML: doce archivos SVG (clases y secuencia por patrón) en [docs/uml/](docs/uml/).
- Infografía: [docs/infografia_patron.pdf](docs/infografia_patron.pdf).

## Requisitos y ejecución

Se requiere JDK 17 o superior. Desde la raíz del repositorio:

```bash
javac -d out $(find BerserkerPatrones/src -name "*.java")
java -cp out com.berserker.dto.PruebaDTO
java -cp out com.berserker.remotefacade.PruebaRemoteFacade
java -cp out com.berserker.facade.PruebaFacade
java -cp out com.berserker.proxy.PruebaProxy
java -cp out com.berserker.bridge.PruebaBridge
java -cp out com.berserker.flyweight.PruebaFlyweight
```

## Límite entre entidad y DTO

La entidad pertenece al dominio y puede contener estado interno y reglas propias del modelo. El DTO pertenece al contrato de comunicación y contiene únicamente los campos simples que la interfaz/API necesita. En este ejemplo, Usuario conserva nombre, correo y contraseña; UsuarioDTO contiene solo nombre y correo. UsuarioMapper realiza la conversión explícita, por lo que la contraseña no forma parte de la respuesta serializada.

Este límite reduce el acoplamiento entre el modelo interno y el formato externo, y disminuye el riesgo de exponer información privada. El costo es mantener el mapper cuando cambian los campos de la entidad o del DTO, y probar que los campos requeridos se copien y los sensibles se omitan.

## Clasificación

DTO y Remote Facade son patrones complementarios de transferencia/acceso remoto; Facade, Proxy, Bridge y Flyweight son patrones estructurales GoF. Los seis ejemplos se mantienen independientes y utilizan nombres y mensajes en español.
