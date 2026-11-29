package modelo;

public abstract class ContenidoAudiovisual {
    private static int contadorId = 1;
    private final int id;
    private String titulo;
    private int duracionEnMinutos;
    private String genero;

    protected ContenidoAudiovisual(String titulo, int duracionEnMinutos, String genero) {
        this(contadorId++, titulo, duracionEnMinutos, genero);
    }

    protected ContenidoAudiovisual(int id, String titulo, int duracionEnMinutos, String genero) {
        validarDatosBase(titulo, duracionEnMinutos, genero);
        this.id = id;
        if (id >= contadorId) {
            contadorId = id + 1;
        }
        this.titulo = titulo.trim();
        this.duracionEnMinutos = duracionEnMinutos;
        this.genero = genero.trim();
    }

    private void validarDatosBase(String titulo, int duracionEnMinutos, String genero) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío.");
        }
        if (duracionEnMinutos <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor a cero minutos.");
        }
        if (genero == null || genero.isBlank()) {
            throw new IllegalArgumentException("El género no puede estar vacío.");
        }
    }

    public static void reiniciarContadorId() {
        contadorId = 1;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public int getDuracionEnMinutos() { return duracionEnMinutos; }
    public String getGenero() { return genero; }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío.");
        }
        this.titulo = titulo.trim();
    }

    public void setDuracionEnMinutos(int duracionEnMinutos) {
        if (duracionEnMinutos <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor a cero.");
        }
        this.duracionEnMinutos = duracionEnMinutos;
    }

    public void setGenero(String genero) {
        if (genero == null || genero.isBlank()) {
            throw new IllegalArgumentException("El género no puede estar vacío.");
        }
        this.genero = genero.trim();
    }

    public abstract String getTipo();

    public abstract String obtenerDetalleFormateado();

    protected String construirEncabezadoBase() {
        return String.format("[%s] ID: %d | Título: %s | Duración: %d min | Género: %s",
                getTipo(), id, titulo, duracionEnMinutos, genero);
    }
}
