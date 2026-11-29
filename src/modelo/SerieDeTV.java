package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SerieDeTV extends ContenidoAudiovisual {
    private final List<Temporada> temporadas;

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero) {
        super(titulo, duracionEnMinutos, genero);
        this.temporadas = new ArrayList<>();
    }

    public SerieDeTV(int id, String titulo, int duracionEnMinutos, String genero) {
        super(id, titulo, duracionEnMinutos, genero);
        this.temporadas = new ArrayList<>();
    }

    public void agregarTemporada(int numeroTemporada, int cantidadEpisodios) {
        Temporada nueva = new Temporada(numeroTemporada, cantidadEpisodios);
        if (!temporadas.contains(nueva)) {
            temporadas.add(nueva);
        }
    }

    public List<Temporada> getTemporadas() {
        return Collections.unmodifiableList(temporadas);
    }

    public int getCantidadTemporadas() {
        return temporadas.size();
    }

    @Override
    public String getTipo() {
        return "SERIE";
    }

    @Override
    public String obtenerDetalleFormateado() {
        StringBuilder sb = new StringBuilder(construirEncabezadoBase());
        sb.append("
  Temporadas totales: ").append(getCantidadTemporadas());
        if (temporadas.isEmpty()) {
            sb.append("
    (Sin temporadas registradas)");
        } else {
            for (Temporada temporada : temporadas) {
                sb.append("
    - ").append(temporada);
            }
        }
        return sb.toString();
    }
}
