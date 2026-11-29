package controlador;

import modelo.*;
import persistencia.IContenidoRepositorio;
import persistencia.PersistenciaException;
import vista.IVistaContenido;
import java.util.List;

public class ControladorContenido {
    private final CatalogoAudiovisual catalogo;
    private final IContenidoRepositorio repositorio;
    private final IVistaContenido vista;

    public ControladorContenido(CatalogoAudiovisual catalogo,
                                IContenidoRepositorio repositorio,
                                IVistaContenido vista) {
        this.catalogo = catalogo;
        this.repositorio = repositorio;
        this.vista = vista;
    }

    public void iniciar() {
        cargarDesdeRepositorio();
        boolean activo = true;
        while (activo) {
            int opcion = vista.mostrarMenuPrincipal();
            switch (opcion) {
                case 1:
                    vista.mostrarContenidos(catalogo.obtenerTodos());
                    break;
                case 2:
                    registrarPeliculaInteractiva();
                    break;
                case 3:
                    registrarSerieInteractiva();
                    break;
                case 4:
                    registrarDocumentalInteractivo();
                    break;
                case 5:
                    guardarEnRepositorio();
                    break;
                case 6:
                    cargarDesdeRepositorio();
                    break;
                case 0:
                    guardarEnRepositorio();
                    vista.mostrarMensaje("Sistema finalizado correctamente.");
                    activo = false;
                    break;
                default:
                    vista.mostrarError("Opción no reconocida.");
            }
        }
    }

    public void cargarDesdeRepositorio() {
        try {
            List<ContenidoAudiovisual> cargados = repositorio.cargarTodos();
            catalogo.reemplazarTodos(cargados);
            vista.mostrarMensaje("Se cargaron " + cargados.size() + " contenidos desde el archivo.");
        } catch (PersistenciaException e) {
            vista.mostrarError("No se pudieron cargar los datos: " + e.getMessage());
        }
    }

    public void guardarEnRepositorio() {
        try {
            repositorio.guardarTodos(catalogo.obtenerTodos());
            vista.mostrarMensaje("Catálogo guardado exitosamente (" + catalogo.totalContenidos() + " elementos).");
        } catch (PersistenciaException e) {
            vista.mostrarError("No se pudieron guardar los datos: " + e.getMessage());
        }
    }

    public void registrarContenido(ContenidoAudiovisual contenido) {
        catalogo.agregar(contenido);
    }

    private void registrarPeliculaInteractiva() {
        String titulo = vista.leerTexto("Título de la película: ");
        int duracion = vista.leerEnteroPositivo("Duración en minutos: ");
        String genero = vista.leerTexto("Género: ");
        String estudio = vista.leerTexto("Estudio productor: ");
        Pelicula pelicula = new Pelicula(titulo, duracion, genero, estudio);

        String nombreActor = vista.leerTexto("Nombre del actor principal: ");
        String apellidoActor = vista.leerTexto("Apellido del actor principal: ");
        String papel = vista.leerTexto("Personaje que interpreta: ");
        pelicula.agregarActor(new Actor(nombreActor, apellidoActor, papel));

        registrarContenido(pelicula);
        vista.mostrarMensaje("Película registrada con ID " + pelicula.getId() + ".");
    }

    private void registrarSerieInteractiva() {
        String titulo = vista.leerTexto("Título de la serie: ");
        int duracion = vista.leerEnteroPositivo("Duración promedio por episodio (min): ");
        String genero = vista.leerTexto("Género: ");
        SerieDeTV serie = new SerieDeTV(titulo, duracion, genero);

        int numTemporadas = vista.leerEnteroPositivo("Cantidad de temporadas a registrar: ");
        for (int i = 1; i <= numTemporadas; i++) {
            int episodios = vista.leerEnteroPositivo("Episodios de la temporada " + i + ": ");
            serie.agregarTemporada(i, episodios);
        }

        registrarContenido(serie);
        vista.mostrarMensaje("Serie registrada con ID " + serie.getId() + ".");
    }

    private void registrarDocumentalInteractivo() {
        String titulo = vista.leerTexto("Título del documental: ");
        int duracion = vista.leerEnteroPositivo("Duración en minutos: ");
        String genero = vista.leerTexto("Género: ");
        String tema = vista.leerTexto("Tema principal: ");
        Documental documental = new Documental(titulo, duracion, genero, tema);

        String nombreInv = vista.leerTexto("Nombre del investigador principal: ");
        String especialidad = vista.leerTexto("Área de especialidad: ");
        documental.agregarInvestigador(new Investigador(nombreInv, especialidad));

        registrarContenido(documental);
        vista.mostrarMensaje("Documental registrado con ID " + documental.getId() + ".");
    }
}
