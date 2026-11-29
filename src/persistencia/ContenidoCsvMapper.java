package persistencia;

import modelo.*;
import java.util.stream.Collectors;

public class ContenidoCsvMapper {
    public static final String ENCABEZADO = "TIPO,ID,TITULO,DURACION,GENERO,EXTRA1,EXTRA2,EXTRA3,RELACIONES";

    public String aLineaCsv(ContenidoAudiovisual contenido) {
        String base = String.join(",",
                contenido.getTipo(),
                String.valueOf(contenido.getId()),
                limpiar(contenido.getTitulo()),
                String.valueOf(contenido.getDuracionEnMinutos()),
                limpiar(contenido.getGenero())
        );

        if (contenido instanceof Pelicula) {
            Pelicula p = (Pelicula) contenido;
            String actores = p.getReparto().stream()
                    .map(a -> limpiar(a.getNombre()) + "|" + limpiar(a.getApellido()) + "|" + limpiar(a.getPapel()))
                    .collect(Collectors.joining(";"));
            return String.join(",", base, limpiar(p.getEstudio()), "", "", actores);
        }
        if (contenido instanceof SerieDeTV) {
            SerieDeTV s = (SerieDeTV) contenido;
            String temporadas = s.getTemporadas().stream()
                    .map(t -> t.getNumeroTemporada() + "|" + t.getCantidadEpisodios())
                    .collect(Collectors.joining(";"));
            return String.join(",", base, "", "", "", temporadas);
        }
        if (contenido instanceof Documental) {
            Documental d = (Documental) contenido;
            String invs = d.getInvestigadores().stream()
                    .map(i -> limpiar(i.getNombre()) + "|" + limpiar(i.getAreaEspecialidad()))
                    .collect(Collectors.joining(";"));
            return String.join(",", base, limpiar(d.getTema()), "", "", invs);
        }
        if (contenido instanceof Videoclip) {
            Videoclip v = (Videoclip) contenido;
            return String.join(",", base, limpiar(v.getArtista()), limpiar(v.getAlbum()), limpiar(v.getResolucion()), "");
        }
        if (contenido instanceof TransmisionEnVivo) {
            TransmisionEnVivo t = (TransmisionEnVivo) contenido;
            return String.join(",", base, limpiar(t.getStreamer()), limpiar(t.getPlataforma()),
                    String.valueOf(t.getPicoEspectadores()), "");
        }
        throw new IllegalArgumentException("Tipo de contenido no soportado para CSV: " + contenido.getTipo());
    }

    public ContenidoAudiovisual desdeLineaCsv(String linea) {
        String[] campos = linea.split(",", -1);
        if (campos.length < 9) {
            throw new IllegalArgumentException("Línea CSV incompleta: " + linea);
        }

        String tipo = campos[0].trim().toUpperCase();
        int id = Integer.parseInt(campos[1].trim());
        String titulo = campos[2].trim();
        int duracion = Integer.parseInt(campos[3].trim());
        String genero = campos[4].trim();
        String extra1 = campos[5].trim();
        String extra2 = campos[6].trim();
        String extra3 = campos[7].trim();
        String relaciones = campos[8].trim();

        switch (tipo) {
            case "PELICULA":
                Pelicula pelicula = new Pelicula(id, titulo, duracion, genero, extra1);
                cargarActores(pelicula, relaciones);
                return pelicula;
            case "SERIE":
                SerieDeTV serie = new SerieDeTV(id, titulo, duracion, genero);
                cargarTemporadas(serie, relaciones);
                return serie;
            case "DOCUMENTAL":
                Documental documental = new Documental(id, titulo, duracion, genero, extra1);
                cargarInvestigadores(documental, relaciones);
                return documental;
            case "VIDEOCLIP":
                return new Videoclip(id, titulo, duracion, genero, extra1, extra2, extra3);
            case "TRANSMISION":
                int espectadores = Integer.parseInt(extra3);
                return new TransmisionEnVivo(id, titulo, duracion, genero, extra1, extra2, espectadores);
            default:
                throw new IllegalArgumentException("Tipo de contenido desconocido en CSV: " + tipo);
        }
    }

    private void cargarActores(Pelicula pelicula, String relaciones) {
        if (relaciones.isEmpty()) return;
        for (String item : relaciones.split(";")) {
            String[] partes = item.split("\|");
            if (partes.length == 3) {
                pelicula.agregarActor(new Actor(partes[0], partes[1], partes[2]));
            }
        }
    }

    private void cargarTemporadas(SerieDeTV serie, String relaciones) {
        if (relaciones.isEmpty()) return;
        for (String item : relaciones.split(";")) {
            String[] partes = item.split("\|");
            if (partes.length == 2) {
                serie.agregarTemporada(Integer.parseInt(partes[0].trim()), Integer.parseInt(partes[1].trim()));
            }
        }
    }

    private void cargarInvestigadores(Documental documental, String relaciones) {
        if (relaciones.isEmpty()) return;
        for (String item : relaciones.split(";")) {
            String[] partes = item.split("\|");
            if (partes.length == 2) {
                documental.agregarInvestigador(new Investigador(partes[0], partes[1]));
            }
        }
    }

    private String limpiar(String texto) {
        return texto == null ? "" : texto.replace(",", " ").replace(";", " ").replace("|", " ").trim();
    }
}
