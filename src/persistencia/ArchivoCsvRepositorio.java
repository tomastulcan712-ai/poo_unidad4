package persistencia;

import modelo.ContenidoAudiovisual;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ArchivoCsvRepositorio implements IContenidoRepositorio {
    private final Path rutaArchivo;
    private final ContenidoCsvMapper mapper;

    public ArchivoCsvRepositorio(Path rutaArchivo) {
        this(rutaArchivo, new ContenidoCsvMapper());
    }

    public ArchivoCsvRepositorio(Path rutaArchivo, ContenidoCsvMapper mapper) {
        this.rutaArchivo = rutaArchivo;
        this.mapper = mapper;
    }

    @Override
    public List<ContenidoAudiovisual> cargarTodos() throws PersistenciaException {
        List<ContenidoAudiovisual> contenidos = new ArrayList<>();
        if (!Files.exists(rutaArchivo)) {
            return contenidos;
        }

        try (BufferedReader reader = Files.newBufferedReader(rutaArchivo, StandardCharsets.UTF_8)) {
            String linea;
            boolean primeraLinea = true;
            while ((linea = reader.readLine()) != null) {
                if (primeraLinea) {
                    primeraLinea = false;
                    continue;
                }
                if (!linea.isBlank()) {
                    contenidos.add(mapper.desdeLineaCsv(linea));
                }
            }
            return contenidos;
        } catch (IOException | RuntimeException e) {
            throw new PersistenciaException("Error al leer el archivo CSV: " + rutaArchivo, e);
        }
    }

    @Override
    public void guardarTodos(List<ContenidoAudiovisual> contenidos) throws PersistenciaException {
        try {
            if (rutaArchivo.getParent() != null) {
                Files.createDirectories(rutaArchivo.getParent());
            }
            try (BufferedWriter writer = Files.newBufferedWriter(rutaArchivo, StandardCharsets.UTF_8)) {
                writer.write(ContenidoCsvMapper.ENCABEZADO);
                writer.newLine();
                for (ContenidoAudiovisual contenido : contenidos) {
                    writer.write(mapper.aLineaCsv(contenido));
                    writer.newLine();
                }
            }
        } catch (IOException | RuntimeException e) {
            throw new PersistenciaException("Error al guardar el archivo CSV: " + rutaArchivo, e);
        }
    }
}
