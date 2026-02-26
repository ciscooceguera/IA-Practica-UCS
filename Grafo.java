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
        // Asegura que ambos existan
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
}