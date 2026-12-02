package grafos;

public class GrafoArrays {
    private String[] vertices;
    private int numVertices;
    private int[][] matrizAdyacencia;

    public GrafoArrays(String origen) {
        creaTablaVertices(origen);
        matrizAdyacencia = new int[numVertices][numVertices];
        populateMatrizAdyacencia(origen);
    }

    private void creaTablaVertices(String origen) {
        String[] lineas = origen.split("\\R");
        vertices = new String[lineas.length * 2];
        numVertices = 0;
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

    private void populateMatrizAdyacencia(String origen) {
        String[] lineas = origen.split("\\R");
        for (String linea : lineas) {
            String arista = linea.trim();
            if (arista.startsWith("{")) {
                arista = arista.substring(1).trim();
            }
            int etiqueta = arista.indexOf('[');
            int peso = 1;
            if (etiqueta >= 0) {
                String pesoStr = arista.substring(etiqueta + 1, arista.indexOf(']', etiqueta));
                pesoStr = pesoStr.replaceAll("[^0-9]", "").trim();
                if (!pesoStr.isEmpty()) {
                    try {
                        peso = Integer.parseInt(pesoStr);
                    } catch (NumberFormatException e) {
                        System.out.println("Peso invalido en la linea: " + linea);
                    }
                }
                arista = arista.substring(0, etiqueta);
            }
            String[] extremos = arista.split("--", 2);
            if (extremos.length == 2) {
                agregarArista(extremos[0].trim(), extremos[1].trim(), peso);
            }
        }
    }

    private void agregarVertice(String vertice) {
        for (int i = 0; i < numVertices; i++) {
            if (vertices[i].equals(vertice)) {
                return;
            }
        }
        vertices[numVertices] = vertice;
        numVertices++;
    }

    public void display() {
        System.out.println("Vertices del grafo:");
        displayVertices();
        displayMatrizAdyacencia();
    }

    private void displayVertices() {
        for (int i = 0; i < numVertices; i++) {
            System.out.println(vertices[i]);
        }
    }

    private void displayMatrizAdyacencia() {
        System.out.println("Matriz de Adyacencia:");
        System.out.print("    ");
        for (int i = 0; i < numVertices; i++) {
            String col = vertices[i].length() >= 3 ? vertices[i].substring(0, 3) : vertices[i];
            System.out.print("   " + col);
        }
        System.out.println();
        for (int i = 0; i < numVertices; i++) {
            String fila = vertices[i].length() >= 4 ? vertices[i].substring(0, 4) : vertices[i];
            System.out.print(fila + "    ");
            for (int j = 0; j < numVertices; j++) {
                System.out.print(matrizAdyacencia[i][j] + "     ");
            }
            System.out.println();
        }
    }

    private int obtenerIndiceVertice(String vertice) {
        for (int i = 0; i < numVertices; i++) {
            if (vertices[i].equals(vertice)) {
                return i;
            }
        }
        return -1;
    }

    private void agregarArista(String vertice1, String vertice2, int peso) {
        int indice1 = obtenerIndiceVertice(vertice1);
        int indice2 = obtenerIndiceVertice(vertice2);
        if (indice1 >= 0 && indice2 >= 0) {
            matrizAdyacencia[indice1][indice2] = peso;
            matrizAdyacencia[indice2][indice1] = peso;
        }
    }

    public String caminoMasCorto(String verticeInicial, String verticeFinal) {
        int inicio = obtenerIndiceVertice(verticeInicial);
        int destino = obtenerIndiceVertice(verticeFinal);
        if (inicio == -1 || destino == -1) {
            return "Uno o ambos vertices no existen en el grafo.";
        }

        int[] distancia = new int[numVertices];
        int[] anterior = new int[numVertices];
        boolean[] definitivo = new boolean[numVertices];
        java.util.Arrays.fill(distancia, Integer.MAX_VALUE);
        java.util.Arrays.fill(anterior, -1);
        distancia[inicio] = 0;

        for (int paso = 0; paso < numVertices; paso++) {
            int actual = -1;
            for (int i = 0; i < numVertices; i++) {
                if (!definitivo[i] && distancia[i] != Integer.MAX_VALUE
                        && (actual == -1 || distancia[i] < distancia[actual])) {
                    actual = i;
                }
            }
            if (actual == -1) {
                break;
            }
            if (actual == destino) {
                break;
            }
            definitivo[actual] = true;

            for (int vecino = 0; vecino < numVertices; vecino++) {
                int peso = matrizAdyacencia[actual][vecino];
                if (peso > 0 && !definitivo[vecino]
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

        java.util.LinkedList<String> camino = new java.util.LinkedList<>();
        for (int actual = destino; actual != -1; actual = anterior[actual]) {
            camino.addFirst(vertices[actual]);
        }
        return "Camino mas corto: " + String.join(" -> ", camino)
                + " (costo total: " + distancia[destino] + ")";
    }

    public void DFS(String verticeInicial, String VerticeFinal) {
        boolean[] visitado = new boolean[numVertices];
        int indiceInicial = obtenerIndiceVertice(verticeInicial);
        int indiceFinal = obtenerIndiceVertice(VerticeFinal);
        if (indiceInicial == -1 || indiceFinal == -1) {
            System.out.println("Uno o ambos vertices no existen en el grafo.");
            return;
        }
        System.out.println("Recorrido DFS desde " + verticeInicial + " hasta " + VerticeFinal + ":");
        java.util.Stack<Integer> stack = new java.util.Stack<>();
        stack.push(indiceInicial);
        while (!stack.isEmpty()) {
            int indiceActual = stack.pop();
            if (!visitado[indiceActual]) {
                visitado[indiceActual] = true;
                System.out.print(vertices[indiceActual] + " ");
                if (indiceActual == indiceFinal) {
                    System.out.println("\nSe ha alcanzado el vertice final.");
                    return;
                }
            }
            for (int i = 0; i < numVertices; i++) {
                if (matrizAdyacencia[indiceActual][i] != 0 && !visitado[i]) {
                    stack.push(i);
                }
            }
        }
    }

    public void BFS(String verticeInicial, String VerticeFinal) {
        boolean[] visitado = new boolean[numVertices];
        int indiceInicial = obtenerIndiceVertice(verticeInicial);
        int indiceFinal = obtenerIndiceVertice(VerticeFinal);
        if (indiceInicial == -1 || indiceFinal == -1) {
            System.out.println("Uno o ambos vertices no existen en el grafo.");
            return;
        }
        System.out.println("Recorrido BFS desde " + verticeInicial + " hasta " + VerticeFinal + ":");
        java.util.Queue<Integer> queue = new java.util.LinkedList<>();
        queue.add(indiceInicial);
        while (!queue.isEmpty()) {
            int indiceActual = queue.poll();
            if (!visitado[indiceActual]) {
                visitado[indiceActual] = true;
                System.out.print(vertices[indiceActual] + " ");
                if (indiceActual == indiceFinal) {
                    System.out.println("\nSe ha alcanzado el vertice final.");
                    return;
                }
            }
            for (int i = 0; i < numVertices; i++) {
                if (matrizAdyacencia[indiceActual][i] != 0 && !visitado[i]) {
                    queue.add(i);
                }
            }
        }
    }
}