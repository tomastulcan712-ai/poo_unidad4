package vista;

import modelo.ContenidoAudiovisual;
import java.util.List;

public interface IVistaContenido {
    int mostrarMenuPrincipal();
    String leerTexto(String etiqueta);
    int leerEnteroPositivo(String etiqueta);
    void mostrarContenidos(List<ContenidoAudiovisual> contenidos);
    void mostrarMensaje(String mensaje);
    void mostrarError(String error);
}
