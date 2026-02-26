import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class Pila<T> {
    private Nodo<T> tope;
    private int tam;

    public Pila() {
        this.tope = null;
        this.tam = 0;
    }

    public void push(T valor) {
        Nodo<T> n = new Nodo<>(valor);
        n.siguiente = tope;
        tope = n;
        tam++;
    }

    public T pop() {
        if (tope == null) {
            return null;
        }
        T v = tope.valor;
        tope = tope.siguiente;
        tam--;
        return v;
    }

    public T peek() {
        if (tope == null) {
            return null;
        }
        return tope.valor;
    }

    public boolean estaVacia() {
        return tope == null;
    }

    public int size() {
        return tam;
    }
    public List<T> aLista() {
        ArrayList<T> out = new ArrayList<>();
        Nodo<T> cur = tope;
        while (cur != null) {
            out.add(cur.valor);
            cur = cur.siguiente;
        }
        return out;
    }
}