# Diagrama UML de secuencia

```mermaid
sequenceDiagram
 actor Cliente
 participant App as Aplicación
 participant Flujo as Flujo agéntico
 participant Analizador as Agente analizador
 participant Selector as Agente selector
 participant Fabrica as Fábrica concreta
 participant Verificador as Agente verificador
 Cliente->>App: Solicita una prenda
 App->>Flujo: ejecutar(solicitud)
 Flujo->>Analizador: analizar(solicitud)
 Analizador-->>Flujo: tipo de prenda
 Flujo->>Selector: seleccionarFabrica(tipo)
 Selector-->>Flujo: fábrica concreta
 Flujo->>Fabrica: crearPrenda()
 Fabrica-->>Flujo: producto
 Flujo->>Verificador: verificar(producto)
 Verificador-->>Flujo: válido
 Flujo-->>App: prenda creada
 App-->>Cliente: muestra detalles
```
