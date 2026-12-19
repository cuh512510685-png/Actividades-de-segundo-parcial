# Berserker — Factory Method en Java

Aplicación de consola que identifica una solicitud de prenda, selecciona una fábrica concreta y crea una camiseta, pantalón o sudadera mediante el patrón **Factory Method**.

## Requisitos
- JDK 17 o superior.
- Bash (Linux, macOS o Git Bash en Windows).

## Compilar, probar y ejecutar
Desde la carpeta `Berserker`:

```bash
bash 03_Software/scripts/build.sh
bash 03_Software/scripts/test.sh
java -jar 03_Software/build/dist/berserker.jar
```

## Estructura
- `01_Documentacion_Tecnica/`: SRS, SDD, UML e infografía.
- `02_Gestion_CI_CD/`: despliegue y rollback.
- `03_Software/`: código Java, scripts y pruebas.
- `04_Manual_de_Usuario/`: manual.
- `05_Pruebas_y_Calidad/`: matriz de calidad y evidencias locales.

## Automatización
El workflow `.github/workflows/berserker-ci.yml` compila con JDK 17 y ejecuta 13 pruebas. Al publicar una etiqueta `v*`, prepara una GitHub Release con el JAR.

## Estado de los entregables
Consulta [PENDIENTES.md](PENDIENTES.md). Las entrevistas, capturas, video, validación humana y colaboraciones deben completarse con evidencia auténtica.

## Uso de IA
Se utilizó asistencia de IA para apoyar la revisión y preparación de código/documentación. El equipo debe revisar, comprender y validar el material antes de entregarlo.
