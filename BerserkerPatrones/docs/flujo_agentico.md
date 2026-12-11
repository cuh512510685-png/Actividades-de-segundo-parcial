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

## Ampliación: patrones estructurales complementarios y GoF

### Objetivo
Incorporar seis casos de uso nuevos al mismo proyecto Berserker: DTO, Remote Facade, Facade, Proxy, Bridge y Flyweight, manteniendo los ejemplos anteriores.

### Entradas
- Requisitos y criterios de aceptación de la actividad.
- Dominio de la tienda deportiva Berserker.
- Código existente del portafolio y JDK 17 o superior.

### Agentes, herramientas y pasos
1. **Analizador:** identifica las responsabilidades y el problema que resuelve cada patrón.
2. **Diseñador:** establece las colaboraciones y los límites entre capas.
3. **Implementador:** crea seis programas Java ejecutables, con nombres, variables y mensajes en español.
4. **Documentador:** actualiza el README, genera diagramas SVG de clases y secuencia y prepara la infografía PDF.
5. **Verificador:** revisa los criterios de aceptación y prepara la compilación y ejecución con javac/java.
6. **Herramientas:** JDK, javac, consola, Git/GitHub y asistencia generativa para proponer y organizar los artefactos.
7. **Validación humana:** el equipo debe compilar, ejecutar, revisar las salidas y confirmar que los diagramas representan las clases reales.

### Archivos generados
- src/com/berserker/dto/PruebaDTO.java
- src/com/berserker/remotefacade/PruebaRemoteFacade.java
- src/com/berserker/facade/PruebaFacade.java
- src/com/berserker/proxy/PruebaProxy.java
- src/com/berserker/bridge/PruebaBridge.java
- src/com/berserker/flyweight/PruebaFlyweight.java
- docs/uml/: seis diagramas de clases y seis de secuencia en SVG.
- docs/infografia_patron.pdf
- README.md y este documento de flujo.

### Validación humana y criterio DTO
Usuario contiene nombre, correo y contraseña. UsuarioMapper copia expresamente nombre y correo a UsuarioDTO. La ejecución serializa el DTO y comprueba que ni el valor de la contraseña ni el nombre del campo sensible aparezcan en el JSON. También debe revisarse que el mapper se mantenga cuando cambien los campos del dominio o del contrato DTO.

### Validación de los demás patrones
- Remote Facade: una operación coordina inventario, precios y pedidos.
- Facade: una compra coordina inventario, pago y envío.
- Proxy: niega el acceso no autorizado y carga el reporte cuando se autoriza.
- Bridge: combina distintos avisos con canales de correo y SMS.
- Flyweight: reutiliza una instancia de modelo y conserva stock/sucursal fuera del objeto compartido.

El flujo asistido no sustituye la revisión del equipo. Antes de entregar, se debe ejecutar la compilación completa indicada en el README y revisar la salida de los seis programas.
