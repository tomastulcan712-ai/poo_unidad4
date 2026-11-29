package modelo;

public class TransmisionEnVivo extends ContenidoAudiovisual {
    private final String streamer;
    private final String plataforma;
    private final int picoEspectadores;

    public TransmisionEnVivo(String titulo, int duracionEnMinutos, String genero,
                             String streamer, String plataforma, int picoEspectadores) {
        super(titulo, duracionEnMinutos, genero);
        this.streamer = validarTexto(streamer, "streamer");
        this.plataforma = validarTexto(plataforma, "plataforma");
        this.picoEspectadores = validarEspectadores(picoEspectadores);
    }

    public TransmisionEnVivo(int id, String titulo, int duracionEnMinutos, String genero,
                             String streamer, String plataforma, int picoEspectadores) {
        super(id, titulo, duracionEnMinutos, genero);
        this.streamer = validarTexto(streamer, "streamer");
        this.plataforma = validarTexto(plataforma, "plataforma");
        this.picoEspectadores = validarEspectadores(picoEspectadores);
    }

    private String validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El campo " + campo + " no puede estar vacío.");
        }
        return valor.trim();
    }

    private int validarEspectadores(int espectadores) {
        if (espectadores < 0) {
            throw new IllegalArgumentException("El pico de espectadores no puede ser negativo.");
        }
        return espectadores;
    }

    public String getStreamer() { return streamer; }
    public String getPlataforma() { return plataforma; }
    public int getPicoEspectadores() { return picoEspectadores; }

    @Override
    public String getTipo() {
        return "TRANSMISION";
    }

    @Override
    public String obtenerDetalleFormateado() {
        return construirEncabezadoBase()
                + "
  Streamer: " + streamer
                + " | Plataforma: " + plataforma
                + " | Pico de espectadores: " + picoEspectadores;
    }
}
