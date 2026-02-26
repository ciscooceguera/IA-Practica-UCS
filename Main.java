public class Main {
    public static void main(String[] args) {
        Grafo g = new Grafo();

        // ---- Lista de adyacencia por código ----
        // Ejemplo:
        // A: B, C
        // B: D, E
        // C: F
        // E: F

        g.agregarArista("A", "B");
        g.agregarArista("A", "C");

        g.agregarArista("B", "D");
        g.agregarArista("B", "E");

        g.agregarArista("C", "F");

        g.agregarArista("E", "F");

        // (Asegurar nodos aislados si quieres)
        g.agregarVertice("D");
        g.agregarVertice("F");

        String inicio = "A";
        String objetivo = "F";

        System.out.println("=== PRÁCTICA 1: DFS y BFS ===");
        System.out.println("Inicio: " + inicio + " | Objetivo: " + objetivo);

        System.out.println("\n-----------------------------");
        Algoritmo.dfs(g, inicio, objetivo);
        Algoritmo.bfs(g, inicio, objetivo);
    }
}
