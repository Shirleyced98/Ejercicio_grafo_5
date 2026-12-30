package ejercicio_grafo_5;

import java.util.Scanner;

/**
 *
 * @author shirley
 */
public class Ejercicio_grafo_5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numVertices;
        do {
            System.out.println("Ingrese el numero de vertices:");
            numVertices = sc.nextInt();
            if (numVertices < 2) {
                System.out.println("Debe ingresar al menos 2 vertices");
            }
        } while (numVertices < 2);

        int maximoAristas = numVertices * (numVertices - 1) / 2;
        int numAristas;
        do {
            System.out.println("Ingrese el numero de aristas:");
            numAristas = sc.nextInt();
            if (numAristas < 0 || numAristas > maximoAristas) {
                System.out.println("El numero de aristas debe estar entre 0 y "
                        + maximoAristas);
            }
        } while (numAristas < 0 || numAristas > maximoAristas);

        Grafo grafo = new Grafo(numVertices);
        for (int i = 0; i < numAristas; i++) {
            int origen;
            int destino;
            do {
                System.out.println("Arista " + (i + 1) + " (origen destino):");
                origen = sc.nextInt();
                destino = sc.nextInt();
                if (origen < 0 || origen >= numVertices || destino < 0
                        || destino >= numVertices || origen == destino) {
                    System.out.println("Datos incorrectos, intente de nuevo");
                }
            } while (origen < 0 || origen >= numVertices || destino < 0
                    || destino >= numVertices || origen == destino);
            grafo.agregarArista(origen, destino);
        }

        System.out.println("Matriz de adyacencia:");
        grafo.mostrarMatriz();
        System.out.println("Grados de los vertices:");
        grafo.mostrarGrados();
        System.out.println("Numero de aristas: " + grafo.contarAristas());
        System.out.println("Grado maximo: " + grafo.gradoMaximo());
        grafo.mostrarVerticesConGrado(5);
        System.out.println("El grafo es conexo: " + (grafo.esConexo() ? "SI" : "NO"));
    }
}
