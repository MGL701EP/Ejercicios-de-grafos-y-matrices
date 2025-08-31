public class GrafoMatriz {
    private String[] vertices;
    private int[][] matriz;
    private int contador;

    public GrafoMatriz(int tamaño) {
        vertices = new String[tamaño];
        matriz = new int[tamaño][tamaño];
        contador = 0;
    }

    public void agregarVertice(String v) {
        if (contador < vertices.length) {
            vertices[contador] = v;
            contador++;
        } else {
            System.out.println("No se pueden agregar más vértices.");
        }
    }

    public void agregarArista(String origen, String destino) {
        int i = obtenerIndice(origen);
        int j = obtenerIndice(destino);
        if (i != -1 && j != -1) {
            matriz[i][j] = 1;
            matriz[j][i] = 1; // Si es grafo no dirigido
        } else {
            System.out.println("Error: uno de los vértices no existe.");
        }
    }

    private int obtenerIndice(String v) {
        for (int i = 0; i < contador; i++) {
            if (vertices[i].equals(v)) {
                return i;
            }
        }
        return -1;
    }

    public void mostrarMatriz() {
        System.out.print("  ");
        for (int i = 0; i < contador; i++) {
            System.out.print(vertices[i] + " ");
        }
        System.out.println();
        for (int i = 0; i < contador; i++) {
            System.out.print(vertices[i] + " ");
            for (int j = 0; j < contador; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        GrafoMatriz grafo = new GrafoMatriz(4);

        grafo.agregarVertice("A");
        grafo.agregarVertice("B");
        grafo.agregarVertice("C");
        grafo.agregarVertice("D");

        grafo.agregarArista("A", "B");
        grafo.agregarArista("B", "C");
        grafo.agregarArista("C", "D");
        grafo.agregarArista("D", "A");

        grafo.mostrarMatriz();
    }
}

