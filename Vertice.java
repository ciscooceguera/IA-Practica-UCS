import java.util.ArrayList;

public class Vertice {
    public String nombre;
    public ArrayList<String> vecinos;

    public Vertice(String nombre) {
        this.nombre = nombre;
        this.vecinos = new ArrayList<>();
    }
}