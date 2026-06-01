package RutaCasanare;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Nodo<V> {
    private V dato;
    private List<Arista<V>> aristas;

    public Nodo(V dato) {
        this.dato = dato;
        this.aristas = new ArrayList<>();
    }

    public V getDato() {
        return dato;
    }

    public List<Arista<V>> getAristas() {
        return aristas;
    }

    public void agregarArista(Arista<V> arista) {
        this.aristas.add(arista);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Nodo<?> nodo = (Nodo<?>) o;
        return Objects.equals(dato, nodo.dato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dato);
    }

    @Override
    public String toString() {
        return dato.toString();
    }
}