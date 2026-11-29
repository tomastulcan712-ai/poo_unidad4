# Sistema de Gestión de Contenidos Audiovisuales (POO - Unidad 4)

Proyecto refactorizado para la **Unidad 4: Programación Limpia** de la asignatura *Programación Orientada a Objetos* (Universidad Politécnica Salesiana).

## Mejoras Implementadas

1. **Persistencia en Archivos CSV (`persistencia/`):**
   - Lectura y escritura eficiente mediante `BufferedReader`/`BufferedWriter` con `try-with-resources` y codificación UTF-8.
   - Serialización y deserialización de `Pelicula` (con `Actor`), `SerieDeTV` (con `Temporada`), `Documental` (con `Investigador`), `Videoclip` y `TransmisionEnVivo`.
   - Manejo controlado de errores mediante `PersistenciaException`.
2. **Código Limpio y Refactorización:**
   - Eliminación de `System.out.println` dentro de las clases del modelo (ahora devuelven cadenas formateadas mediante `obtenerDetalleFormateado()`).
   - Validaciones de invariantes en constructores y setters, métodos cortos y reutilizables, y sobrescritura de `equals`/`hashCode` para evitar duplicados.
3. **Principios SOLID:**
   - **SRP:** Separación estricta entre modelo de dominio, mapeo CSV (`ContenidoCsvMapper`), acceso a archivos (`ArchivoCsvRepositorio`), vista y controlador.
   - **OCP & LSP:** Jerarquía polimórfica extensible desde `ContenidoAudiovisual`.
   - **ISP:** Interfaces segregadas (`IContenidoReader`, `IContenidoWriter`, `IContenidoRepositorio`, `IVistaContenido`).
   - **DIP:** `ControladorContenido` recibe sus dependencias por constructor mediante interfaces.
4. **Patrón MVC:** Paquetes independientes `modelo`, `vista`, `controlador` y `persistencia`.
5. **Pruebas Unitarias con JUnit 5 (`test/`):** Cobertura de modelo, persistencia CSV (incluyendo casos límite y archivos corruptos) y controlador con repositorios en memoria.

## Estructura del Proyecto

```text
poo_unidad4/
├── data/
│   └── contenidos.csv
├── docs/
│   ├── diagrama_clases.png
│   └── diagrama_clases.puml
├── src/
│   ├── app/Main.java
│   ├── controlador/ControladorContenido.java
│   ├── modelo/
│   ├── persistencia/
│   └── vista/
└── test/
    ├── ArchivoCsvRepositorioTest.java
    ├── ControladorContenidoTest.java
    └── ModeloAudiovisualTest.java
```

## Cómo Clonar y Ejecutar en Eclipse IDE

1. Clonar el repositorio:
   ```bash
   git clone <URL_DEL_REPOSITORIO>
   ```
2. Abrir **Eclipse IDE** → `File` → `Open Projects from File System...` y seleccionar la carpeta del proyecto.
3. Verificar que `src` y `test` estén configurados como *Source Folders* y agregar la librería **JUnit 5** (`Build Path` → `Add Libraries` → `JUnit` → `JUnit 5`).
4. Para ejecutar la aplicación: clic derecho sobre `src/app/Main.java` → `Run As` → `Java Application`.
5. Para ejecutar las pruebas unitarias: clic derecho sobre la carpeta `test/` → `Run As` → `JUnit Test`.
