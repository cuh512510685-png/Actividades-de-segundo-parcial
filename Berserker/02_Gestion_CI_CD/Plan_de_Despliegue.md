---
title: Despliegue y rollback
---
# Despliegue
Después de revisar y fusionar el Pull Request en main, ejecutar el pipeline y confirmar que compilación y pruebas pasan. Crear la etiqueta v1.0.0 y publicarla; el workflow compila, prueba y adjunta el JAR a la GitHub Release.

# Rollback
Identificar la última versión estable, descargar su JAR desde Releases y restaurar el código con `git revert` del commit defectuoso. Ejecutar pruebas y publicar una nueva versión correctiva. La prueba de rollback debe realizarse y documentarse; el procedimiento escrito no demuestra que ya se haya ejecutado.

# Mantenimiento
Registrar cada defecto como issue, agregar una prueba de regresión y liberar una versión nueva después de validar el pipeline.
