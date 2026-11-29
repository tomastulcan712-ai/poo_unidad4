package modelo;

import java.util.Objects;

public class Temporada {
    private final int numeroTemporada;
    private final int cantidadEpisodios;

    public Temporada(int numeroTemporada, int cantidadEpisodios) {
        if (numeroTemporada <= 0) {
            throw new IllegalArgumentException("El número de temporada debe ser mayor a cero.");
        }
        if (cantidadEpisodios <= 0) {
            throw new IllegalArgumentException("La cantidad de episodios debe ser mayor a cero.");
        }
        this.numeroTemporada = numeroTemporada;
        this.cantidadEpisodios = cantidadEpisodios;
    }

    public int getNumeroTemporada() { return numeroTemporada; }
    public int getCantidadEpisodios() { return cantidadEpisodios; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Temporada)) return false;
        Temporada that = (Temporada) o;
        return numeroTemporada == that.numeroTemporada;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroTemporada);
    }

    @Override
    public String toString() {
        return "Temporada " + numeroTemporada + " [" + cantidadEpisodios + " episodios]";
    }
}
