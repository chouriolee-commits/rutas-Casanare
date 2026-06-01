package RutaCasanare;

public class Main {
    public static void main(String[] args) {
        // Crear grafo no dirigido y ponderado
        Grafo<String> rutas = new Grafo<>(false);

        // Agregar aristas con distancias reales (km)
        rutas.agregarArista("Yopal", "Aguazul", 27);
        rutas.agregarArista("Yopal", "Tauramena", 68);
        rutas.agregarArista("Yopal", "Monterrey", 80);
        rutas.agregarArista("Yopal", "Paz de Ariporo", 94);
        rutas.agregarArista("Yopal", "Villanueva", 147);

        rutas.agregarArista("Aguazul", "Tauramena", 48);
        rutas.agregarArista("Aguazul", "Villanueva", 59);

        rutas.agregarArista("Tauramena", "Monterrey", 47);

        rutas.agregarArista("Monterrey", "Villanueva", 30);

        rutas.agregarArista("Paz de Ariporo", "Hato Corozal", 72);
        rutas.agregarArista("Paz de Ariporo", "Trinidad", 163);

        rutas.agregarArista("Hato Corozal", "Trinidad", 108);

        // Mostrar el grafo
        System.out.println("=== GRAFO RUTACASANARE ===");
        rutas.imprimir();

        // BFS desde Yopal
        System.out.println("\n=== BFS desde Yopal ===");
        System.out.println(rutas.bfs("Yopal"));

        // DFS desde Yopal
        System.out.println("\n=== DFS desde Yopal ===");
        System.out.println(rutas.dfs("Yopal"));

        // Verificar conexión directa
        System.out.println("\n=== ¿Aguazul y Trinidad conectados directamente? ===");
        System.out.println(rutas.existeArista("Aguazul", "Trinidad"));

        System.out.println("\n=== ¿Yopal y Aguazul conectados directamente? ===");
        System.out.println(rutas.existeArista("Yopal", "Aguazul"));

        // Grado de un vértice
        System.out.println("\n=== Grado de Yopal ===");
        System.out.println(rutas.grado("Yopal"));

        // Vecinos de Yopal
        System.out.println("\n=== Vecinos de Yopal ===");
        System.out.println(rutas.obtenerVecinos("Yopal"));
    }
}