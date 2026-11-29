package modelo;

import java.util.Objects;

public class Investigador {
    private final String nombre;
    private final String areaEspecialidad;

    public Investigador(String nombre, String areaEspecialidad) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del investigador no puede estar vacío.");
        }
        this.nombre = nombre.trim();
        this.areaEspecialidad = (areaEspecialidad == null || areaEspecialidad.isBlank())
                ? "General" : areaEspecialidad.trim();
    }

    public String getNombre() { return nombre; }
    public String getAreaEspecialidad() { return areaEspecialidad; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Investigador)) return false;
        Investigador that = (Investigador) o;
        return nombre.equalsIgnoreCase(that.nombre)
                && areaEspecialidad.equalsIgnoreCase(that.areaEspecialidad);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre.toLowerCase(), areaEspecialidad.toLowerCase());
    }

    @Override
    public String toString() {
        return nombre + " (Especialidad: " + areaEspecialidad + ")";
    }
}
