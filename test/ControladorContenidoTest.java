import controlador.ControladorContenido;
import modelo.*;
import persistencia.IContenidoRepositorio;
import persistencia.PersistenciaException;
import vista.IVistaContenido;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class ControladorContenidoTest {

    private static class RepositorioEnMemoria implements IContenidoRepositorio {
        List<ContenidoAudiovisual> datos = new ArrayList<>();
        boolean lanzarError = false;

        @Override
        public List<ContenidoAudiovisual> cargarTodos() throws PersistenciaException {
            if (lanzarError) throw new PersistenciaException("Fallo simulado de lectura");
            return new ArrayList<>(datos);
        }

        @Override
        public void guardarTodos(List<ContenidoAudiovisual> contenidos) throws PersistenciaException {
            if (lanzarError) throw new PersistenciaException("Fallo simulado de escritura");
            datos = new ArrayList<>(contenidos);
        }
    }

    private static class VistaStub implements IVistaContenido {
        String ultimoMensaje = "";
        String ultimoError = "";

        @Override public int mostrarMenuPrincipal() { return 0; }
        @Override public String leerTexto(String etiqueta) { return "Dato"; }
        @Override public int leerEnteroPositivo(String etiqueta) { return 10; }
        @Override public void mostrarContenidos(List<ContenidoAudiovisual> contenidos) {}
        @Override public void mostrarMensaje(String mensaje) { this.ultimoMensaje = mensaje; }
        @Override public void mostrarError(String error) { this.ultimoError = error; }
    }

    @Test
    void cargarYGuardarUsaInyeccionDeDependenciasCorrectamente() {
        CatalogoAudiovisual catalogo = new CatalogoAudiovisual();
        RepositorioEnMemoria repo = new RepositorioEnMemoria();
        VistaStub vista = new VistaStub();
        repo.datos.add(new Pelicula(1, "Interstellar", 169, "Ciencia Ficción", "Paramount"));

        ControladorContenido controlador = new ControladorContenido(catalogo, repo, vista);
        controlador.cargarDesdeRepositorio();

        assertEquals(1, catalogo.totalContenidos());
        assertTrue(vista.ultimoMensaje.contains("Se cargaron 1"));

        controlador.registrarContenido(new SerieDeTV(2, "Chernobyl", 60, "Drama"));
        controlador.guardarEnRepositorio();

        assertEquals(2, repo.datos.size());
        assertTrue(vista.ultimoMensaje.contains("guardado exitosamente"));
    }

    @Test
    void manejaExcepcionDePersistenciaSinDetenerElSistema() {
        CatalogoAudiovisual catalogo = new CatalogoAudiovisual();
        RepositorioEnMemoria repo = new RepositorioEnMemoria();
        repo.lanzarError = true;
        VistaStub vista = new VistaStub();

        ControladorContenido controlador = new ControladorContenido(catalogo, repo, vista);
        controlador.cargarDesdeRepositorio();

        assertTrue(vista.ultimoError.contains("Fallo simulado de lectura"));
    }
}
