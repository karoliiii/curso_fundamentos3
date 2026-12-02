package grafos;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class GrafoListas {
    ArrayList<Nodos> nodos;

    public GrafoListas(String texto) {
        creaListaVertices(texto);
        agregaAristas(texto);
    }

    private void creaListaVertices(String texto) {
        String[] lineas = texto.split("\\R");
        nodos = new ArrayList<>();
        for (String linea : lineas) {
            String arista = linea.trim();
            if (arista.startsWith("{")) {
                arista = arista.substring(1).trim();
            }
            int etiqueta = arista.indexOf('[');
            if (etiqueta >= 0) {
                arista = arista.substring(0, etiqueta);
            }
            String[] extremos = arista.split("--", 2);
            if (extremos.length == 2) {
                agregarVertice(extremos[0].trim());
                agregarVertice(extremos[1].trim());
            }
        }
    }

    private void agregarVertice(String nombre) {
        for (Nodos nodo : nodos) {
            if (nodo.getNombre().equals(nombre)) {
                return; // El vértice ya existe
            }
        }
        nodos.add(new Nodos(nombre));
    }

    public void display() {
        for (Nodos nodo : nodos) {
            nodo.display();
        }
    }

    private void agregaAristas(String texto) {
        String[] lineas = texto.split("\\R");
        for (String linea : lineas) {
            String arista = linea.trim();
            if (arista.startsWith("{")) {
                arista = arista.substring(1).trim();
            }
            int etiqueta = arista.indexOf('[');
            int peso = 1; // Peso por defecto
            if (etiqueta >= 0) {
                String pesoStr = arista.substring(etiqueta + 1, arista.indexOf(']', etiqueta));
                pesoStr = pesoStr.replaceAll("[^0-9]", "").trim();
                if (!pesoStr.isEmpty()) {
                    try {
                        peso = Integer.parseInt(pesoStr);
                    } catch (NumberFormatException e) {
                        System.out.println("Error al convertir el peso a entero: " + pesoStr);
                    }
                }
                arista = arista.substring(0, etiqueta);
            }
            String[] extremos = arista.split("--", 2);
            if (extremos.length == 2) {
                Nodos nodo1 = new Nodos(extremos[0].trim());
                Nodos nodo2 = new Nodos(extremos[1].trim());
                if (nodo1 != null && nodo2 != null) {
                    agregarAdyacente(nodo1, nodo2, peso);
                    agregarAdyacente(nodo2, nodo1, peso); // Para grafos no dirigidos
                }
            }
        }
    }

    private void agregarAdyacente(Nodos nodoOrigen, Nodos nodoDestino, int peso) {
        for (Nodos n : nodos) {
            if (n.getNombre().equals(nodoOrigen.getNombre())) {
                n.agregarAdyacente(nodoDestino, peso);
                return;
            }
        }
    }

    private Nodos obtenerNodoPorNombre(String nombre) {
        for (Nodos nodo : nodos) {
            if (nodo.getNombre().equalsIgnoreCase(nombre)) {
                return nodo;
            }
        }
        return null;
    }

    private int obtenerIndiceNodo(String nombre) {
        for (int i = 0; i < nodos.size(); i++) {
            if (nodos.get(i).getNombre().equalsIgnoreCase(nombre)) {
                return i;
            }
        }
        return -1;
    }

    public void DFS(String verticeInicial, String verticeFinal) {
        int numVertices = nodos.size();
        boolean[] visitado = new boolean[numVertices];
        int indiceInicial = obtenerIndiceNodo(verticeInicial);
        int indiceFinal = obtenerIndiceNodo(verticeFinal);

        if (indiceInicial == -1 || indiceFinal == -1) {
            System.out.println("Uno o ambos vertices no existen en el grafo.");
            return;
        }
        System.out.println("Recorrido DFS desde " + verticeInicial + " hasta " + verticeFinal + ":");
        Stack<Integer> stack = new Stack<>();
        stack.push(indiceInicial);

        while (!stack.isEmpty()) {
            int indiceActual = stack.pop();
            if (!visitado[indiceActual]) {
                visitado[indiceActual] = true;
                Nodos nodoActual = nodos.get(indiceActual);
                System.out.print(nodoActual.getNombre() + " ");

                if (indiceActual == indiceFinal) {
                    System.out.println("\nSe ha alcanzado el vertice final.");
                    return;
                }

                for (Nodos vecino : nodoActual.getAdyacentes()) {
                    int indiceVecino = obtenerIndiceNodo(vecino.getNombre());
                    if (indiceVecino != -1 && !visitado[indiceVecino]) {
                        stack.push(indiceVecino);
                    }
                }
            }
        }
    }

    // Método BFS adaptado de GrafoArrays
    public void BFS(String verticeInicial, String verticeFinal) {
        int numVertices = nodos.size();
        boolean[] visitado = new boolean[numVertices];
        int indiceInicial = obtenerIndiceNodo(verticeInicial);
        int indiceFinal = obtenerIndiceNodo(verticeFinal);

        if (indiceInicial == -1 || indiceFinal == -1) {
            System.out.println("Uno o ambos vertices no existen en el grafo.");
            return;
        }

        System.out.println("Recorrido BFS desde " + verticeInicial + " hasta " + verticeFinal + ":");
        Queue<Integer> queue = new LinkedList<>();
        queue.add(indiceInicial);

        while (!queue.isEmpty()) {
            int indiceActual = queue.poll();
            if (!visitado[indiceActual]) {
                visitado[indiceActual] = true;
                Nodos nodoActual = nodos.get(indiceActual);
                System.out.print(nodoActual.getNombre() + " ");

                if (indiceActual == indiceFinal) {
                    System.out.println("\nSe ha alcanzado el vertice final.");
                    return;
                }

                // Agregar vecinos no visitados a la cola
                for (Nodos vecino : nodoActual.getAdyacentes()) {
                    int indiceVecino = obtenerIndiceNodo(vecino.getNombre());
                    if (indiceVecino != -1 && !visitado[indiceVecino]) {
                        queue.add(indiceVecino);
                    }
                }
            }
        }
    }

    // Método caminoMasCorto (Dijkstra) adaptado de GrafoArrays
    public String caminoMasCorto(String verticeInicial, String verticeFinal) {
        int inicio = obtenerIndiceNodo(verticeInicial);
        int destino = obtenerIndiceNodo(verticeFinal);
        if (inicio == -1 || destino == -1) {
            return "Uno o ambos vertices no existen en el grafo.";
        }

        int numVertices = nodos.size();
        int[] distancia = new int[numVertices];
        int[] anterior = new int[numVertices];
        boolean[] definitivo = new boolean[numVertices];
        Arrays.fill(distancia, Integer.MAX_VALUE);
        Arrays.fill(anterior, -1);
        distancia[inicio] = 0;

        for (int paso = 0; paso < numVertices; paso++) {
            int actual = -1;
            for (int i = 0; i < numVertices; i++) {
                if (!definitivo[i] && distancia[i] != Integer.MAX_VALUE
                        && (actual == -1 || distancia[i] < distancia[actual])) {
                    actual = i;
                }
            }
            if (actual == -1 || actual == destino) {
                break;
            }
            definitivo[actual] = true;

            Nodos nodoActual = nodos.get(actual);
            for (Nodos adyacente : nodoActual.getAdyacentes()) {
                int vecino = obtenerIndiceNodo(adyacente.getNombre());
                int peso = adyacente.getPeso();
                if (vecino != -1 && peso > 0 && !definitivo[vecino]
                        && distancia[actual] <= Integer.MAX_VALUE - peso) {
                    int nuevaDistancia = distancia[actual] + peso;
                    if (nuevaDistancia < distancia[vecino]) {
                        distancia[vecino] = nuevaDistancia;
                        anterior[vecino] = actual;
                    }
                }
            }
        }

        if (distancia[destino] == Integer.MAX_VALUE) {
            return "No existe un camino entre " + verticeInicial + " y " + verticeFinal + ".";
        }

        LinkedList<String> camino = new LinkedList<>();
        for (int actual = destino; actual != -1; actual = anterior[actual]) {
            camino.addFirst(nodos.get(actual).getNombre());
        }
        return "Camino mas corto: " + String.join(" -> ", camino)
                + " (costo total: " + distancia[destino] + ")";
    }
}