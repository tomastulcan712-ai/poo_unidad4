package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pelicula extends ContenidoAudiovisual {
    private final String estudio;
    private final List<Actor> reparto;

    public Pelicula(String titulo, int duracionEnMinutos, String genero, String estudio) {
        super(titulo, duracionEnMinutos, genero);
        this.estudio = validarEstudio(estudio);
        this.reparto = new ArrayList<>();
    }

    public Pelicula(int id, String titulo, int duracionEnMinutos, String genero, String estudio) {
        super(id, titulo, duracionEnMinutos, genero);
        this.estudio = validarEstudio(estudio);
        this.reparto = new ArrayList<>();
    }

    private String validarEstudio(String estudio) {
        if (estudio == null || estudio.isBlank()) {
            throw new IllegalArgumentException("El estudio de la película no puede estar vacío.");
        }
        return estudio.trim();
    }

    public String getEstudio() { return estudio; }

    public void agregarActor(Actor actor) {
        if (actor != null && !reparto.contains(actor)) {
            reparto.add(actor);
        }
    }

    public List<Actor> getReparto() {
        return Collections.unmodifiableList(reparto);
    }

    @Override
    public String getTipo() {
        return "PELICULA";
    }

    @Override
    public String obtenerDetalleFormateado() {
        StringBuilder sb = new StringBuilder(construirEncabezadoBase());
        sb.append("
  Estudio: ").append(estudio);
        sb.append("
  Reparto:");
        if (reparto.isEmpty()) {
            sb.append(" (Sin actores registrados)");
        } else {
            for (Actor actor : reparto) {
                sb.append("
    - ").append(actor);
            }
        }
        return sb.toString();
    }
}
