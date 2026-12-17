# Berserker — Factory Method en Java

Aplicación de consola que interpreta una solicitud y fabrica una camiseta, pantalón o sudadera mediante el patrón **Factory Method**. El flujo se organiza en tres agentes locales: analizador, selector de fábrica y verificador. No utiliza IA externa ni dependencias de terceros.

## Requisitos
- JDK 17 o superior.
- Bash para ejecutar los scripts incluidos (Linux, macOS o Git Bash en Windows).

## Compilar, probar y ejecutar
Desde la raíz del repositorio:

```bash
bash Berserker/03_Software/scripts/build.sh
bash Berserker/03_Software/scripts/test.sh
java -jar Berserker/03_Software/build/dist/berserker.jar
```

La aplicación solicita una prenda. Ejemplos admitidos: `camiseta`, `playera`, `pantalón` y `sudadera`.

## Estructura
- `01_Documentacion_Tecnica/`: SRS, diseño y diagramas.
- `02_Gestion_CI_CD/`: despliegue y mantenimiento.
- `03_Software/`: código Java, scripts y pruebas.
- `04_Manual_de_Usuario/`: guía de operación.
- `05_Pruebas_y_Calidad/`: matriz de pruebas y trazabilidad.

## Patrón aplicado
`FabricaPrendas` define el método abstracto `crearPrenda()`; las fábricas concretas crean los productos que implementan `Prenda`. El cliente trabaja con la abstracción del producto.

## Calidad
La suite local incluida contiene 16 casos (CP01–CP16). En la integración continua se compila con JDK 17, se ejecutan las pruebas y se verifica la salida del JAR. Los resultados del pipeline deben consultarse en la pestaña **Actions** del repositorio; no se consideran aprobados hasta que exista una ejecución registrada.

## Entregables y pendientes
Consulta `PENDIENTES.md` antes de entregar. La documentación y los artefactos existentes deben completarse con validación de una persona, capturas reales, video demostrativo y evidencias de colaboración.

## Uso de IA
Se utilizó asistencia de IA para apoyar la preparación y revisión de documentación y código. El responsable del proyecto debe revisar, comprender y validar el contenido antes de presentarlo.
