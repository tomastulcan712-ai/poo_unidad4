package persistencia;

import modelo.ContenidoAudiovisual;
import java.util.List;

public interface IContenidoWriter {
    void guardarTodos(List<ContenidoAudiovisual> contenidos) throws PersistenciaException;
}
