package modelo;

import java.util.Objects;

public class Actor {
    private String nombre;
    private String apellido;
    private String papel;

    public Actor(String nombre, String apellido, String papel) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del actor no puede estar vacío.");
        }
        if (apellido == null || apellido.isBlank()) {
            throw new IllegalArgumentException("El apellido del actor no puede estar vacío.");
        }
        this.nombre = nombre.trim();
        this.apellido = apellido.trim();
        this.papel = (papel == null || papel.isBlank()) ? "Sin asignar" : papel.trim();
    }

    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getPapel() { return papel; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Actor)) return false;
        Actor actor = (Actor) o;
        return nombre.equalsIgnoreCase(actor.nombre)
                && apellido.equalsIgnoreCase(actor.apellido)
                && papel.equalsIgnoreCase(actor.papel);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre.toLowerCase(), apellido.toLowerCase(), papel.toLowerCase());
    }

    @Override
    public String toString() {
        return nombre + " " + apellido + " (Personaje: " + papel + ")";
    }
}
