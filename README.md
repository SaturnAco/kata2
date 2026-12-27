# Kata 2: entrada, salida y carga de datos

Ingeniería de Software 2 (ULPGC) · HOUYAME LIAZIDI DAOUDI

## Objetivo

Leer un TSV de empleados desde un `InputStream`, convertir cada fila en un objeto, contar empleados por género y escribir el resumen en un `OutputStream`.

## Vídeo explicativo

https://youtu.be/BVDAYIi4yCU

## Dependencias

- JDK 27
- Maven (incluido en IntelliJ IDEA)
- Conexión a internet para `Main2` y para leer desde URL

## Compilar y ejecutar

1. Abrir el proyecto en IntelliJ IDEA con JDK 27.
2. Ejecutar `Main2` para descargar `employees.tsv` (ya incluido en el repositorio).
3. Ejecutar `Main`. Sin argumentos lee `employees.tsv`; admite como argumento otra ruta o una URL.
4. Ejecutar `MemoryDemo` para la prueba en memoria.

Salida de ejemplo (consola y `summary.txt`):

```
Male: 16
Female: 8
Unknown: 1
```

## Dataset

`employees.tsv`, obtenido de [sachin365123/CSV-files-for-Data-Science-and-Machine-Learning](https://github.com/sachin365123/CSV-files-for-Data-Science-and-Machine-Learning). Se usan el nombre (columna 1) y el género (columna 6).

## Estructura (`software.ulpgc.katas`)

- `model.Employee`, `model.Gender`: entidad de dominio. Un género vacío se registra como `Unknown`.
- `model.GenderSummary`: cuenta empleados por género, sin conocer origen ni destino.
- `io.EmployeeReader`: interfaz de carga.
- `io.FileEmployeeReader`, `io.UrlEmployeeReader`: orígenes fichero y URL.
- `io.TsvEmployeeParser`: convierte un `InputStream` TSV en empleados.
- `io.SummaryWriter`: escribe el resumen en cualquier `OutputStream`.
- `Main`: conecta lectura, resumen y escritura.
- `Main2`: copia los datos de la URL a un fichero.
- `MemoryDemo`: entrada y salida en memoria.

Para añadir un origen se crea otro `EmployeeReader` y se selecciona en `Main`. Para otro destino se pasa otro `OutputStream` a `SummaryWriter`.

## Flujo Git

Trabajo en `develop` e integración en `main` con merge `--no-ff`.

## Repeticiones

| Repetición | Variación |
|---|---|
| 1 | Construcción desde cero |
| 2 | Repositorio clonado |
| 3 | Versión final, grabada en vídeo |

Los commits llevan el prefijo `Rep 1:`, `Rep 2:` o `Rep 3:`.

## Verificación manual

- [ ] Fichero correcto: `Male: 16`, `Female: 8`, `Unknown: 1`.
- [ ] URL: mismo resumen que con fichero.
- [ ] Salida en consola y en `summary.txt`.
- [ ] `MemoryDemo`: mismo resumen al reordenar las filas (`true`).
