# Manual de usuario — Berserker

## Requisitos
- Java JDK/JRE 17 o superior.
- Terminal o consola.
- Descargar el JAR desde la sección Releases cuando exista una release publicada, o compilar el proyecto localmente.

## Inicio
Desde la raíz del repositorio:
```bash
bash Berserker/03_Software/scripts/build.sh
java -jar Berserker/03_Software/build/dist/berserker.jar
```

## Uso
Cuando aparezca la pregunta, escribe una prenda admitida y presiona Enter:
- `camiseta` o `playera`
- `pantalón` o `pantalon`
- `sudadera`

El sistema analiza la solicitud, selecciona una fábrica, crea la prenda, verifica el producto y muestra nombre, descripción y precio.

## Errores frecuentes
- Solicitud vacía: introduce el nombre de una prenda.
- Tipo no reconocido: utiliza uno de los términos admitidos.
- Más de una prenda en la misma solicitud: escribe solo una y repite la ejecución para la otra.
- `java` no se reconoce: instala Java 17+ y configura PATH.

## Limitaciones
Se procesa una prenda por ejecución; los precios son fijos; no se guardan pedidos.

## Evidencia visual pendiente
Añadir capturas propias de la ejecución real en consola, incluyendo un caso correcto y una entrada inválida. Las capturas no se han generado en esta documentación.
