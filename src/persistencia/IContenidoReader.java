package persistencia;

import modelo.ContenidoAudiovisual;
import java.util.List;

public interface IContenidoReader {
    List<ContenidoAudiovisual> cargarTodos() throws PersistenciaException;
}
