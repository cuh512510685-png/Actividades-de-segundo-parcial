# Flujo agéntico – Patrones estructurales

## Objetivo
Diseñar, implementar y comprobar seis casos de uso Java para la tienda deportiva Berserker: Adapter, Decorator, Composite, Business Delegate, Role Object y Extension Object.

## Entradas
- Requisitos de la actividad y criterios de aceptación.
- Dominio del proyecto Berserker (venta y administración de ropa deportiva).
- JDK 17 o superior.
- Código existente del repositorio, que se conserva sin modificaciones.

## Pasos y agentes/herramientas
1. **Agente analizador:** separa el problema, el cliente y los componentes involucrados.
2. **Agente diseñador:** define roles, contratos y relaciones de cada patrón.
3. **Agente implementador:** escribe clases Java independientes, con nombres y mensajes en español.
4. **Agente documental:** prepara README, casos de uso y diagramas SVG.
5. **Agente verificador:** compila y ejecuta los seis programas; contrasta la salida con el caso esperado.
6. **Validación humana:** el equipo revisa que los ejemplos correspondan a Berserker, que el adaptador no modifique el proveedor y que los diagramas describan el código.

## Archivos generados
- `src/com/berserker/adapter/PruebaAdapter.java`
- `src/com/berserker/decorator/PruebaDecorator.java`
- `src/com/berserker/composite/PruebaComposite.java`
- `src/com/berserker/businessdelegate/PruebaBusinessDelegate.java`
- `src/com/berserker/roleobject/PruebaRoleObject.java`
- `src/com/berserker/extensionobject/PruebaExtensionObject.java`
- `docs/uml/estructurales/` con diagramas de clases y secuencia en SVG.
- `docs/infografia_patrones_estructurales.pdf`

## Validación
Cada programa tiene un método `main` y se compila con JDK 17. Adapter demuestra que el cliente depende de `ProcesadorPago`; el adaptador convierte el código del producto a mayúsculas y el total de pesos a centavos, y delega al proveedor antiguo sin modificar su clase. Los demás casos demuestran composición de decoradores, árbol de productos, delegación de pedidos, asignación múltiple de roles y extensiones opcionales.

La validación humana final debe comprobar las salidas, leer los diagramas y revisar el PDF antes de entregar en Classroom.