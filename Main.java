public class Main {
    public static void main(String[] args) {
        try {
            Grafo g = new Grafo();

            String archivo = (args.length >= 1) ? args[0] : "grafo.txt";
            String inicio  = (args.length >= 2) ? args[1] : "A";
            String objetivo= (args.length >= 3) ? args[2] : "F";

            g.cargarDesdeArchivo(archivo);

            System.out.println("=== PRÁCTICA 1: DFS y BFS ===");
            System.out.println("Archivo: " + archivo);
            System.out.println("Inicio: " + inicio + " | Objetivo: " + objetivo);

            System.out.println("\n--- DFS ---");
            Algoritmo.dfs(g, inicio, objetivo);

            System.out.println("\n--- BFS ---");
            Algoritmo.bfs(g, inicio, objetivo);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
