package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class CatalogoAudiovisual {
    private final List<ContenidoAudiovisual> contenidos = new ArrayList<>();

    public void agregar(ContenidoAudiovisual contenido) {
        if (contenido == null) {
            throw new IllegalArgumentException("No se puede agregar un contenido nulo.");
        }
        contenidos.add(contenido);
    }

    public void reemplazarTodos(List<ContenidoAudiovisual> nuevosContenidos) {
        contenidos.clear();
        if (nuevosContenidos != null) {
            contenidos.addAll(nuevosContenidos);
        }
    }

    public Optional<ContenidoAudiovisual> buscarPorId(int id) {
        return contenidos.stream()
                .filter(c -> c.getId() == id)
                .findFirst();
    }

    public boolean eliminarPorId(int id) {
        return contenidos.removeIf(c -> c.getId() == id);
    }

    public List<ContenidoAudiovisual> obtenerTodos() {
        return Collections.unmodifiableList(contenidos);
    }

    public int totalContenidos() {
        return contenidos.size();
    }
}
