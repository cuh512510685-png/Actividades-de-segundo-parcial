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