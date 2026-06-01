package RutaCasanare;

import java.util.*;

public class Grafo<V> {
    private Map<V, Nodo<V>> nodos;
    private boolean dirigido;

    public Grafo(boolean dirigido) {
        this.nodos = new HashMap<>();
        this.dirigido = dirigido;
    }

    public void agregarNodo(V valor) {
        if (!nodos.containsKey(valor)) {
            nodos.put(valor, new Nodo<>(valor));
        }
    }

    public void agregarArista(V origen, V destino, double peso) {
        agregarNodo(origen);
        agregarNodo(destino);

        Nodo<V> nodoOrigen = nodos.get(origen);
        Arista<V> nuevaArista = new Arista<>(origen, destino, peso);
        nodoOrigen.agregarArista(nuevaArista);

        if (!dirigido) {
            Nodo<V> nodoDestino = nodos.get(destino);
            Arista<V> aristaInversa = new Arista<>(destino, origen, peso);
            nodoDestino.agregarArista(aristaInversa);
        }
    }

    public void agregarArista(V origen, V destino) {
        agregarArista(origen, destino, 1.0);
    }

    public boolean existeNodo(V valor) {
        return nodos.containsKey(valor);
    }

    public boolean existeArista(V origen, V destino) {
        if (!nodos.containsKey(origen)) return false;
        Nodo<V> nodoOrigen = nodos.get(origen);
        return nodoOrigen.getAristas().stream().anyMatch(a -> a.getDestino().equals(destino));
    }

    public int grado(V vertice) {
        if (!nodos.containsKey(vertice)) return -1;
        return nodos.get(vertice).getAristas().size();
    }

    public List<V> obtenerVecinos(V vertice) {
        List<V> vecinos = new ArrayList<>();
        if (!nodos.containsKey(vertice)) return vecinos;
        for (Arista<V> arista : nodos.get(vertice).getAristas()) {
            vecinos.add(arista.getDestino());
        }
        return vecinos;
    }

    public int getNumNodos() {
        return nodos.size();
    }

    public List<V> bfs(V inicio) {
        List<V> recorrido = new ArrayList<>();
        Set<V> visitados = new HashSet<>();
        Queue<V> cola = new LinkedList<>();

        if (!nodos.containsKey(inicio)) return recorrido;

        cola.add(inicio);
        visitados.add(inicio);

        while (!cola.isEmpty()) {
            V actual = cola.poll();
            recorrido.add(actual);

            for (V vecino : obtenerVecinos(actual)) {
                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    cola.add(vecino);
                }
            }
        }
        return recorrido;
    }

    public List<V> dfs(V inicio) {
        List<V> recorrido = new ArrayList<>();
        Set<V> visitados = new HashSet<>();
        Stack<V> pila = new Stack<>();

        if (!nodos.containsKey(inicio)) return recorrido;

        pila.push(inicio);

        while (!pila.isEmpty()) {
            V actual = pila.pop();
            if (!visitados.contains(actual)) {
                visitados.add(actual);
                recorrido.add(actual);

                for (V vecino : obtenerVecinos(actual)) {
                    if (!visitados.contains(vecino)) {
                        pila.push(vecino);
                    }
                }
            }
        }
        return recorrido;
    }

    public void imprimir() {
        for (V clave : nodos.keySet()) {
            System.out.print(clave + " → ");
            for (Arista<V> arista : nodos.get(clave).getAristas()) {
                System.out.print(arista.getDestino() + "(" + arista.getPeso() + "km) ");
            }
            System.out.println();
        }
    }
}