package RutaCasanare;

import java.util.Objects;

public class Arista<V> {
    private V origen;
    private V destino;
    private double peso;

    public Arista(V origen, V destino, double peso) {
        this.origen = origen;
        this.destino = destino;
        this.peso = peso;
    }

    public Arista(V origen, V destino) {
        this(origen, destino, 1.0);
    }

    public V getOrigen() {
        return origen;
    }

    public V getDestino() {
        return destino;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Arista<?> arista = (Arista<?>) o;
        return Double.compare(arista.peso, peso) == 0 &&
                Objects.equals(origen, arista.origen) &&
                Objects.equals(destino, arista.destino);
    }

    @Override
    public String toString() {
        return origen + " → " + destino + " (" + peso + " km)";
    }
}