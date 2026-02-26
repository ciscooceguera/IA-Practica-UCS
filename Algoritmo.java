import java.util.ArrayList;
import java.util.Scanner;

public class Algoritmo {
    public static void impresion (ArrayList<String> estructura,
                                  ArrayList<String> visitados, String actual){
        System.out.println("Estado actual: \nEstructura de dats: " + estructura +
                "\nVisitados:" + visitados + "\nNodo Actual: " + actual + "\n");
        Scanner sc = new Scanner(System.in);
        sc.nextLine();
    }
    public static boolean dfs (Grafo g, String inicio, String objetivo){

        Pila<String> pila = new Pila<>();
        ArrayList<String> visitados = new ArrayList<>();

        pila.push(inicio);
        impresion((ArrayList<String>) pila.aLista(),visitados,null);

        while (!pila.estaVacia()){
            String actual = pila.pop();
                visitados.add(actual);
                if (actual.equals(objetivo)){
                    System.out.println("Encontrado: " + visitados);
                    return true;
                }

                ArrayList<String> hijos = g.vecinosDe(actual);

                for (int i = hijos.size()-1; i>=0; i--){
                    String v = hijos.get(i);
                    if (!visitados.contains(v)){
                        pila.push(v);
                    }
                }
                impresion((ArrayList<String>) pila.aLista(),visitados,actual);

        }

        System.out.println("No encontrado!");
        return false;
    }

    public static boolean bfs (Grafo g, String inicio, String objetivo){
        ColaSimple<String> cola = new ColaSimple<>();
        ArrayList<String> visitados = new ArrayList<>();

        cola.encolar(inicio);
        impresion((ArrayList<String>) cola.aLista(),visitados,null);

        while (!cola.estaVacia()){
            String actual = cola.desencolar();

            if (!visitados.contains(actual)){
                visitados.add(actual);

                if (actual.equals(objetivo)){
                    System.out.println("Encontrado: " + visitados);
                    return true;
                }

                ArrayList<String> hijos = g.vecinosDe(actual);
                for (String h : hijos){
                    if (!visitados.contains(h)){
                        cola.encolar(h);
                    }
                }
                impresion((ArrayList<String>) cola.aLista(),visitados,actual);
            }
        }
        System.out.println("No encontrado!");
        return false;
    }

}
