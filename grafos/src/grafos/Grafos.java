package grafos;

public class Grafos {
public static void main(String[] args) {
        String rutaBase = "C:\\Users\\karol\\OneDrive\\Documentos\\Fundamentos3\\grafos\\"; 
        String[] archivos = {"grafo_salon.txt", "grafo_salon2.txt", "grafo_salon3.txt"};

        for (String archivo : archivos) {

            System.out.println("PROBANDO ARCHIVO: " + archivo);


            String texto = cargaArchivo(rutaBase + archivo);
            if (texto.isEmpty()) continue;

            System.out.println("GrafoListas:");
            GrafoListas grafoListas = new GrafoListas(texto);
            grafoListas.display();

            // Viaje 1
            System.out.println("\n--- Viaje 1: Arcangel -> Sergio ---");
            grafoListas.BFS("Arcangel", "Sergio");
            System.out.println(grafoListas.caminoMasCorto("Arcangel", "Sergio"));

            // Viaje 2
            System.out.println("\n--- Viaje 2: Carol -> Yael ---");
            grafoListas.BFS("Carol", "Yael");
            System.out.println(grafoListas.caminoMasCorto("Carol", "Yael"));

            // Viaje 3
            System.out.println("\n--- Viaje 3: Angel -> Valeria ---");
            grafoListas.BFS("Angel", "Valeria");
            System.out.println(grafoListas.caminoMasCorto("Angel", "Valeria"));
        }
    }

    public static String cargaArchivo(String ruta) {
        String contenido = "";
        try {
            java.io.File archivo = new java.io.File(ruta);
            java.util.Scanner scanner = new java.util.Scanner(archivo);
            while (scanner.hasNextLine()) {
                contenido += scanner.nextLine() + "\n";
            }
            scanner.close();
        } catch (java.io.FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + ruta);
        }
        return contenido;
    }
}