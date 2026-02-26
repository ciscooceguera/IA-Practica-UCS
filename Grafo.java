import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Grafo {
    private ArrayList<Vertice> vertices;

    public Grafo() {
        vertices = new ArrayList<>();
    }

    public void agregarVertice(String nombre) {
        if (buscarVertice(nombre) != null) return; // evitar duplicados
        vertices.add(new Vertice(nombre));
    }

    public void agregarArista(String desde, String hacia) {
        agregarVertice(desde);
        agregarVertice(hacia);

        Vertice v = buscarVertice(desde);
        if (!v.vecinos.contains(hacia)) {
            v.vecinos.add(hacia);
        }
    }

    public ArrayList<String> vecinosDe(String nombre) {
        Vertice v = buscarVertice(nombre);
        if (v == null) return new ArrayList<>();
        return v.vecinos;
    }

    public boolean existe(String nombre) {
        return buscarVertice(nombre) != null;
    }

    private Vertice buscarVertice(String nombre) {
        for (Vertice v : vertices) {
            if (v.nombre.equals(nombre)) return v;
        }
        return null;
    }

    public void cargarDesdeArchivo(String ruta) throws IOException {
        vertices.clear();

        BufferedReader br = new BufferedReader(new FileReader(ruta));
        String linea;

        ArrayList<String> nodos = new ArrayList<>();
        ArrayList<ArrayList<String>> listas = new ArrayList<>();

        while ((linea = br.readLine()) != null) {
            linea = linea.trim();
            if (linea.isEmpty() || linea.startsWith("#")) continue;

            int idx = linea.indexOf(':');
            if (idx < 0) throw new IllegalArgumentException("Línea inválida (falta ':'): " + linea);

            String nodo = linea.substring(0, idx).trim();
            String vecinosStr = linea.substring(idx + 1).trim();

            if (nodo.isEmpty()) throw new IllegalArgumentException("Nodo vacío en línea: " + linea);

            ArrayList<String> vecinos = new ArrayList<>();
            if (!vecinosStr.isEmpty()) {
                String[] parts = vecinosStr.split(",");
                for (String p : parts) {
                    String v = p.trim();
                    if (!v.isEmpty()) vecinos.add(v);
                }
            }

            nodos.add(nodo);
            listas.add(vecinos);

            agregarVertice(nodo);
            for (String v : vecinos) agregarVertice(v);
        }
        br.close();

        for (int i = 0; i < nodos.size(); i++) {
            String desde = nodos.get(i);
            ArrayList<String> vecinos = listas.get(i);
            for (String hacia : vecinos) {
                agregarArista(desde, hacia);
            }
        }
    }
}