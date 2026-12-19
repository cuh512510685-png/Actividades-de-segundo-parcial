# Diagrama UML de clases

```mermaid
classDiagram
 class Prenda { <<interface>> +obtenerNombre() String +obtenerDescripcion() String +obtenerPrecio() double }
 class Camiseta
 class Pantalon
 class Sudadera
 Prenda <|.. Camiseta
 Prenda <|.. Pantalon
 Prenda <|.. Sudadera
 class FabricaPrendas { <<abstract>> +crearPrenda()* Prenda +procesarSolicitud() void }
 class FabricaCamiseta
 class FabricaPantalon
 class FabricaSudadera
 FabricaPrendas <|-- FabricaCamiseta
 FabricaPrendas <|-- FabricaPantalon
 FabricaPrendas <|-- FabricaSudadera
 FabricaPrendas ..> Prenda : crea
 class AgenteAnalizador
 class AgenteSelector
 class AgenteVerificador
 class FlujoAgentico
 FlujoAgentico --> AgenteAnalizador
 FlujoAgentico --> AgenteSelector
 FlujoAgentico --> AgenteVerificador
 AgenteSelector ..> FabricaPrendas
 AgenteVerificador ..> Prenda
```
