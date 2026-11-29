package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Documental extends ContenidoAudiovisual {
    private final String tema;
    private final List<Investigador> investigadores;

    public Documental(String titulo, int duracionEnMinutos, String genero, String tema) {
        super(titulo, duracionEnMinutos, genero);
        this.tema = validarTema(tema);
        this.investigadores = new ArrayList<>();
    }

    public Documental(int id, String titulo, int duracionEnMinutos, String genero, String tema) {
        super(id, titulo, duracionEnMinutos, genero);
        this.tema = validarTema(tema);
        this.investigadores = new ArrayList<>();
    }

    private String validarTema(String tema) {
        if (tema == null || tema.isBlank()) {
            throw new IllegalArgumentException("El tema del documental no puede estar vacío.");
        }
        return tema.trim();
    }

    public String getTema() { return tema; }

    public void agregarInvestigador(Investigador investigador) {
        if (investigador != null && !investigadores.contains(investigador)) {
            investigadores.add(investigador);
        }
    }

    public List<Investigador> getInvestigadores() {
        return Collections.unmodifiableList(investigadores);
    }

    @Override
    public String getTipo() {
        return "DOCUMENTAL";
    }

    @Override
    public String obtenerDetalleFormateado() {
        StringBuilder sb = new StringBuilder(construirEncabezadoBase());
        sb.append("
  Tema: ").append(tema);
        sb.append("
  Equipo de investigación:");
        if (investigadores.isEmpty()) {
            sb.append(" (Sin investigadores asignados)");
        } else {
            for (Investigador inv : investigadores) {
                sb.append("
    - ").append(inv);
            }
        }
        return sb.toString();
    }
}
