package modelo;

public class Videoclip extends ContenidoAudiovisual {
    private final String artista;
    private final String album;
    private final String resolucion;

    public Videoclip(String titulo, int duracionEnMinutos, String genero,
                     String artista, String album, String resolucion) {
        super(titulo, duracionEnMinutos, genero);
        this.artista = validarCampo(artista, "artista");
        this.album = validarCampo(album, "álbum");
        this.resolucion = validarCampo(resolucion, "resolución");
    }

    public Videoclip(int id, String titulo, int duracionEnMinutos, String genero,
                     String artista, String album, String resolucion) {
        super(id, titulo, duracionEnMinutos, genero);
        this.artista = validarCampo(artista, "artista");
        this.album = validarCampo(album, "álbum");
        this.resolucion = validarCampo(resolucion, "resolución");
    }

    private String validarCampo(String valor, String nombreCampo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El campo " + nombreCampo + " no puede estar vacío.");
        }
        return valor.trim();
    }

    public String getArtista() { return artista; }
    public String getAlbum() { return album; }
    public String getResolucion() { return resolucion; }

    @Override
    public String getTipo() {
        return "VIDEOCLIP";
    }

    @Override
    public String obtenerDetalleFormateado() {
        return construirEncabezadoBase()
                + "
  Artista: " + artista
                + " | Álbum: " + album
                + " | Resolución: " + resolucion;
    }
}
