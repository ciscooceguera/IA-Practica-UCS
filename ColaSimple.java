import java.util.ArrayList;
import java.util.List;

public class ColaSimple<T> {
    private Nodo frente;
    private Nodo fin;
    private int tam;

    public ColaSimple() {
        this.frente = null;
        this.fin = null;
        this.tam = 0;
    }

    public void encolar(T valor) {
        Nodo n = new Nodo(valor);
        if (fin == null) {
            frente = fin = n;
        } else {
            fin.siguiente = n;
            fin = n;
        }
        tam++;
    }

    public T desencolar() {
        if (frente == null) {
            return null;
        }
        T v = (T) frente.valor;
        frente = frente.siguiente;
        if (frente == null) fin = null;
        tam--;
        return v;
    }

    public T peek() {
        if (frente == null) {
            return null;
        }
        return (T) frente.valor;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int size() {
        return tam;
    }

    public List<T> aLista() {
        ArrayList<T> out = new ArrayList<>();
        Nodo cur = frente;
        while (cur != null) {
            out.add((T) cur.valor);
            cur = cur.siguiente;
        }
        return out;
    }
}