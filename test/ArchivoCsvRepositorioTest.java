import modelo.*;
import persistencia.ArchivoCsvRepositorio;
import persistencia.PersistenciaException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class ArchivoCsvRepositorioTest {

    @TempDir
    Path directorioTemporal;

    @Test
    void guardaYCargaTodosLosTiposDeContenidoCorrectamente() throws PersistenciaException {
        Path archivo = directorioTemporal.resolve("contenidos_test.csv");
        ArchivoCsvRepositorio repo = new ArchivoCsvRepositorio(archivo);

        Pelicula pelicula = new Pelicula(1, "Avatar", 192, "Ciencia Ficción", "20th Century");
        pelicula.agregarActor(new Actor("Sam", "Worthington", "Jake Sully"));

        SerieDeTV serie = new SerieDeTV(2, "Dark", 55, "Suspenso");
        serie.agregarTemporada(1, 10);
        serie.agregarTemporada(2, 8);

        Documental doc = new Documental(3, "Planeta Tierra", 50, "Naturaleza", "Biología");
        doc.agregarInvestigador(new Investigador("David Attenborough", "Historia Natural"));

        Videoclip clip = new Videoclip(4, "Bohemian Rhapsody", 6, "Rock", "Queen", "A Night at the Opera", "4K");
        TransmisionEnVivo stream = new TransmisionEnVivo(5, "Final Mundial", 180, "Esports", "Ibai", "Twitch", 1500000);

        repo.guardarTodos(List.of(pelicula, serie, doc, clip, stream));
        List<ContenidoAudiovisual> cargados = repo.cargarTodos();

        assertEquals(5, cargados.size());
        assertTrue(cargados.get(0) instanceof Pelicula);
        assertEquals(1, ((Pelicula) cargados.get(0)).getReparto().size());
        assertEquals(2, ((SerieDeTV) cargados.get(1)).getCantidadTemporadas());
        assertEquals(1, ((Documental) cargados.get(2)).getInvestigadores().size());
        assertEquals("Queen", ((Videoclip) cargados.get(3)).getArtista());
        assertEquals(1500000, ((TransmisionEnVivo) cargados.get(4)).getPicoEspectadores());
    }

    @Test
    void retornaListaVaciaSiArchivoNoExiste() throws PersistenciaException {
        Path inexistente = directorioTemporal.resolve("no_existe.csv");
        ArchivoCsvRepositorio repo = new ArchivoCsvRepositorio(inexistente);

        List<ContenidoAudiovisual> resultado = repo.cargarTodos();
        assertTrue(resultado.isEmpty());
    }

    @Test
    void lanzaPersistenciaExceptionCuandoCsvEstaCorrupto() throws Exception {
        Path corrupto = directorioTemporal.resolve("corrupto.csv");
        Files.writeString(corrupto, "TIPO,ID,TITULO
LINEA_INVALIDA_SIN_CAMPOS");
        ArchivoCsvRepositorio repo = new ArchivoCsvRepositorio(corrupto);

        assertThrows(PersistenciaException.class, repo::cargarTodos);
    }
}
