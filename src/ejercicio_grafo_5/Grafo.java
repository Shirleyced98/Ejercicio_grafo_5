package ejercicio_grafo_5;

/**
 *
 * @author shirley
 */
public class Grafo {

    private int[][] matrizAdyacencia;
    private int numVertices;

    public Grafo(int numVertices) {
        this.numVertices = numVertices;
        matrizAdyacencia = new int[numVertices][numVertices];
    }

    public void agregarArista(int origen, int destino) {
        matrizAdyacencia[origen][destino] = 1;
        matrizAdyacencia[destino][origen] = 1;
    }

    public void mostrarMatriz() {
        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                System.out.print(matrizAdyacencia[i][j] + " ");
            }
            System.out.println();
        }
    }

    public int calcularGrado(int vertice) {
        int grado = 0;
        for (int j = 0; j < numVertices; j++) {
            grado = grado + matrizAdyacencia[vertice][j];
        }
        return grado;
    }

    public void mostrarGrados() {
        for (int i = 0; i < numVertices; i++) {
            System.out.println("Vertice " + i + ": grado " + calcularGrado(i));
        }
    }

    public void mostrarAdyacentes(int vertice) {
        System.out.print("Vertice " + vertice + " es adyacente a:");
        for (int j = 0; j < numVertices; j++) {
            if (matrizAdyacencia[vertice][j] == 1) {
                System.out.print(" " + j);
            }
        }
        System.out.println();
    }

    public int contarAristas() {
        int suma = 0;
        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                suma = suma + matrizAdyacencia[i][j];
            }
        }
        return suma / 2;
    }

    public int gradoMaximo() {
        int maximo = 0;
        for (int i = 0; i < numVertices; i++) {
            if (calcularGrado(i) > maximo) {
                maximo = calcularGrado(i);
            }
        }
        return maximo;
    }

    public void mostrarVerticesConGrado(int gradoBuscado) {
        System.out.print("Vertices con grado " + gradoBuscado + ":");
        for (int i = 0; i < numVertices; i++) {
            if (calcularGrado(i) == gradoBuscado) {
                System.out.print(" " + i);
            }
        }
        System.out.println();
    }

    public boolean esConexo() {
        boolean[] visitado = new boolean[numVertices];
        int[] cola = new int[numVertices];
        int inicio = 0;
        int fin = 0;
        int contador = 0;
        cola[fin] = 0;
        fin++;
        visitado[0] = true;
        while (inicio < fin) {
            int actual = cola[inicio];
            inicio++;
            contador++;
            for (int j = 0; j < numVertices; j++) {
                if (matrizAdyacencia[actual][j] == 1 && visitado[j] == false) {
                    visitado[j] = true;
                    cola[fin] = j;
                    fin++;
                }
            }
        }
        return contador == numVertices;
    }
}
