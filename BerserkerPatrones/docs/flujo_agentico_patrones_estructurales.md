# Flujo agéntico – Patrones estructurales complementarios y GoF

## Objetivo
Analizar, diseñar e implementar seis casos de uso Java para Berserker: DTO, Remote Facade, Facade, Proxy, Bridge y Flyweight. Se busca separar responsabilidades, controlar la información expuesta, simplificar el acceso a subsistemas y reutilizar objetos compartidos.

## Entradas
- Enunciado y criterios de aceptación de la actividad.
- Dominio del proyecto académico Berserker, tienda de ropa deportiva.
- Código Java existente del portafolio, que se conserva.
- JDK 17 o superior.

## Pasos, agentes y herramientas
1. **Agente analizador:** identifica el problema y los participantes de cada caso.
2. **Agente diseñador:** define roles, contratos, estado compartido y límites entre capas.
3. **Agente implementador:** crea una clase Java ejecutable por patrón, con nombres, variables y mensajes en español.
4. **Agente documental:** incorpora instrucciones al README y genera diagramas de clases y secuencia SVG.
5. **Agente verificador:** revisa compilación, ejecución y criterios observables; en DTO verifica que el JSON no incluya contraseña ni el nombre del campo sensible.
6. **Herramientas:** Java/JDK, compilador javac, consola, repositorio GitHub y asistencia generativa para proponer código y documentación.
7. **Validación humana:** el equipo inspecciona el código, comprueba las salidas, confirma que los diagramas coincidan con las clases y revisa que no se filtren datos sensibles.

## Archivos generados
- src/com/berserker/dto/PruebaDTO.java
- src/com/berserker/remotefacade/PruebaRemoteFacade.java
- src/com/berserker/facade/PruebaFacade.java
- src/com/berserker/proxy/PruebaProxy.java
- src/com/berserker/bridge/PruebaBridge.java
- src/com/berserker/flyweight/PruebaFlyweight.java
- docs/uml/: doce diagramas SVG (clases y secuencia para cada patrón).
- docs/infografia_patron.pdf

## Validación humana y criterios
- **DTO:** comprobar que Usuario conserva la contraseña internamente, UsuarioMapper solo copia nombre y correo, y UsuarioDTO.aJson() serializa exclusivamente esos dos campos. El main lanza una excepción si la contraseña o el campo contrasena aparecen en la respuesta.
- **Remote Facade:** verificar que una sola operación pública coordina inventario, precios y pedidos.
- **Facade:** verificar que la compra coordina inventario, pago y envío desde un punto de entrada sencillo.
- **Proxy:** comprobar el rechazo de un usuario no autorizado y la carga diferida del reporte para el autorizado.
- **Bridge:** comprobar que dos tipos de notificación pueden utilizar canales distintos.
- **Flyweight:** comprobar que dos registros reutilizan la misma instancia de modelo, aunque mantengan existencias y sucursal distintas.

La revisión final debe ejecutarse con JDK 17 y comparar la salida real con estos criterios. El flujo asistido propone y organiza el material; la aceptación académica corresponde a la revisión del equipo.