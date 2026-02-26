public class Arista<T> {
    private Nodo origen, destino;
    public int valor;
    public Arista(Nodo origen, Nodo destino, int valor) {
        this.valor = valor;
        this.origen = origen;
        this.destino = destino;
    }
    public int getValor() {
        return valor;
    }
    public Nodo getOrigen() {
        return origen;
    }
    public Nodo getDestino() {
        return destino;
    }
}
