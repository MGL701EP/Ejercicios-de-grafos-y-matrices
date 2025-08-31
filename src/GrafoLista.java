import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class GrafoLista {
    private HashMap<String, List<String>> grafo;

    public GrafoLista() {
        grafo = new HashMap<String, List<String>>();
    }

    public void agregarVertice(String vertice) {
        if (grafo.get(vertice) == null) {
            grafo.put(vertice, new ArrayList<String>());
        }
    }

    public void agregarArista(String v1, String v2) {
        if (grafo.get(v1) == null) {
            agregarVertice(v1);
        }
        if (grafo.get(v2) == null) {
            agregarVertice(v2);
        }
        grafo.get(v1).add(v2);
        grafo.get(v2).add(v1);
    }

    public void mostrarGrafo() {
        for (String v : grafo.keySet()) {
            System.out.print(v + " -> ");
            List<String> vecinos = grafo.get(v);
            for (int i = 0; i < vecinos.size(); i++) {
                System.out.print(vecinos.get(i));
                if (i < vecinos.size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        GrafoLista g = new GrafoLista();

        g.agregarArista("A", "B");
        g.agregarArista("A", "C");
        g.agregarArista("B", "D");
        g.agregarArista("C", "D");

        g.mostrarGrafo();
    }
}

      