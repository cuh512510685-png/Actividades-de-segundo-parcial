# Plan de despliegue, liberación y mantenimiento

## Entorno
JDK 17 o superior. El artefacto ejecutable se genera en `03_Software/build/dist/berserker.jar`.

## Construcción local
```bash
bash Berserker/03_Software/scripts/build.sh
bash Berserker/03_Software/scripts/test.sh
java -jar Berserker/03_Software/build/dist/berserker.jar
```

## Integración continua
El workflow `.github/workflows/ci.yml` compila, ejecuta las pruebas y comprueba una ejecución básica del JAR en pushes y pull requests. La evidencia de éxito debe obtenerse en GitHub Actions después de ejecutar el workflow.

## Liberación propuesta
1. Revisar que CI esté verde.
2. Revisar cambios y documentación.
3. Crear una etiqueta versionada (por ejemplo, v1.0.0) cuando el responsable autorice la entrega.
4. Adjuntar el JAR construido a la release y conservar notas de versión.

No se declara una release publicada hasta que exista en GitHub.

## Rollback
Ante una regresión, identificar la release estable anterior, recuperar su JAR y revertir el commit defectuoso con `git revert`. Ejecutar nuevamente las pruebas y publicar una versión correctiva. La prueba de rollback debe documentarse con una incidencia y evidencia real.

## Mantenimiento
Registrar defectos como Issues; vincular cada corrección con una prueba; revisar dependencias/JDK; actualizar manual y notas de versión.
