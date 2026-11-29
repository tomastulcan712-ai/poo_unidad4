import modelo.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ModeloAudiovisualTest {

    @BeforeEach
    void setUp() {
        ContenidoAudiovisual.reiniciarContadorId();
    }

    @Test
    void peliculaAgregaActoresSinDuplicados() {
        Pelicula pelicula = new Pelicula("Inception", 148, "Ciencia Ficción", "Warner Bros");
        Actor actor1 = new Actor("Leonardo", "DiCaprio", "Dom Cobb");
        Actor actorDuplicado = new Actor("leonardo", "dicaprio", "dom cobb");

        pelicula.agregarActor(actor1);
        pelicula.agregarActor(actorDuplicado);

        assertEquals(1, pelicula.getReparto().size());
        assertEquals("PELICULA", pelicula.getTipo());
        assertTrue(pelicula.obtenerDetalleFormateado().contains("Warner Bros"));
    }

    @Test
    void serieDeTVGestionaTemporadasPorComposicion() {
        SerieDeTV serie = new SerieDeTV("Breaking Bad", 50, "Drama");
        serie.agregarTemporada(1, 7);
        serie.agregarTemporada(2, 13);
        serie.agregarTemporada(1, 7); // duplicada

        assertEquals(2, serie.getCantidadTemporadas());
        assertEquals("SERIE", serie.getTipo());
    }

    @Test
    void documentalAgregaInvestigadoresCorrectamente() {
        Documental doc = new Documental("Cosmos", 45, "Ciencia", "Astronomía");
        doc.agregarInvestigador(new Investigador("Carl Sagan", "Astrofísica"));

        assertEquals(1, doc.getInvestigadores().size());
        assertEquals("DOCUMENTAL", doc.getTipo());
    }

    @Test
    void lanzaExcepcionCuandoDatosBaseSonInvalidos() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pelicula("", 120, "Acción", "Sony"));
        assertThrows(IllegalArgumentException.class,
                () -> new Pelicula("Matrix", 0, "Ciencia Ficción", "Warner"));
        assertThrows(IllegalArgumentException.class,
                () -> new TransmisionEnVivo("Stream", 60, "Gaming", "Host", "Twitch", -5));
    }

    @Test
    void catalogoPermiteAgregarBuscarYEliminar() {
        CatalogoAudiovisual catalogo = new CatalogoAudiovisual();
        Videoclip clip = new Videoclip("Thriller", 14, "Pop", "Michael Jackson", "Thriller", "4K");
        catalogo.agregar(clip);

        assertEquals(1, catalogo.totalContenidos());
        assertTrue(catalogo.buscarPorId(clip.getId()).isPresent());
        assertTrue(catalogo.eliminarPorId(clip.getId()));
        assertEquals(0, catalogo.totalContenidos());
    }
}
