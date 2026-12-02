package torrehanoi;

import java.util.Scanner;
import java.util.Stack;

//Autora: Karol Elizza Cervantes Carballo
//Date: 15-09-2026
public class TorreHanoi {

    static Scanner sc = new Scanner(System.in);
    static int numDiscos = 3;
    static Stack<Integer>[] torres = new Stack[3];

    public static void main(String[] args) {
        menuPrincipal();
    }//main

    static int leerEntero() {
        while (!sc.hasNextInt()) {
            System.out.println("Ingresa un numero valido: ");
            sc.next();
        }
        return sc.nextInt();
    }

    public static void menuPrincipal() {
        int opcion;

        do {
            System.out.println("\n==== TORRES DE HANOI ====");
            System.out.println("1. Elegir numero de discos (3-8)");
            System.out.println("2. Jugar manualmente");
            System.out.println("3. Mostrar solucion automatica");
            System.out.println("4. Salir");
            System.out.println("Elige una opcion: ");
            opcion = leerEntero();
            switch (opcion) {
                case 1:
                    elegirNumeroDiscos();
                    break;
                case 2:
                    jugarManual();
                    break;
                case 3:
                    mostrarSolucion();
                    break;
                case 4:
                    System.out.println("Hasta luego!");
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        } while (opcion != 4);
    }

    static void inicializaTorres() {
        for (int i = 0; i < 3; i++) {
            torres[i] = new Stack<>();
        }
        for (int i = numDiscos; i >= 1; i--) {
            torres[0].push(i);
        }
    }

    static void despliegaTorre(int torre) {
        System.out.println("Torre " + (char) ('A' + torre) + ": " + torres[torre]);
    }

    static void despliegaTorres() {
        for (int i = 0; i < 3; i++) {
            despliegaTorre(i);
        }
        System.out.println();
    }

    public static void elegirNumeroDiscos() {
        int n;
        do {
            System.out.println("Ingresa el numero de discos (3-8): ");
            n = leerEntero();
            if (n < 3 || n > 8) {
                System.out.println("Numero invalido. Debe estar entre 3 y 8.");
            }
        } while (n < 3 || n > 8);
        numDiscos = n;
    }

    // Convierte 'A','B','C' al indice 0,1,2 de torres[]
    static int indiceTorre(String torre) {
        return torre.charAt(0) - 'A';
    }

    public static void jugarManual() {
        inicializaTorres();
        int movimientos = 0;

        while (true) {
            despliegaTorres();

            if (torres[2].size() == numDiscos) {
                System.out.println("Felicidades, resolviste el rompecabezas en " + movimientos + " movimientos.");
                return;
            }

            String origenStr = eligeTorre("Torre de origen (A,B,C) o 'S' para salir: ");
            if (origenStr.equals("S")) {
                System.out.println("Juego cancelado.");
                return;
            }
            String destinoStr = eligeTorre("Torre de destino (A,B,C): ");

            int origen = indiceTorre(origenStr);
            int destino = indiceTorre(destinoStr);

            if (origen == destino) {
                System.out.println("El origen y el destino no pueden ser la misma torre.");
                continue;
            }
            if (torres[origen].isEmpty()) {
                System.out.println("La torre de origen esta vacia.");
                continue;
            }
            if (!torres[destino].isEmpty() && torres[destino].peek() < torres[origen].peek()) {
                System.out.println("No puedes poner un disco mas grande sobre uno mas chico.");
                continue;
            }

            torres[destino].push(torres[origen].pop());
            movimientos++;
        }
    }

    public static void mostrarSolucion() {
        inicializaTorres();
        despliegaTorres();
        resolverHanoi(numDiscos, 0, 2, 1);
        System.out.println("Solucion completa en " + (Math.pow(2, numDiscos) - 1) + " movimientos.");
    }

    // Mueve 'n' discos de 'origen' a 'destino' usando 'auxiliar'
    static void resolverHanoi(int n, int origen, int destino, int auxiliar) {
        if (n == 0) {
            return;
        }
        resolverHanoi(n - 1, origen, auxiliar, destino);

        int disco = torres[origen].pop();
        torres[destino].push(disco);
        System.out.println("Mover disco " + disco + " de " + (char) ('A' + origen) + " a " + (char) ('A' + destino));
        despliegaTorres();

        resolverHanoi(n - 1, auxiliar, destino, origen);
    }

    public static String eligeTorre(String mensaje) {
        String torre;
        do {
            System.out.println(mensaje);
            torre = sc.next().toUpperCase();
            if (!torre.equals("A") && !torre.equals("B") && !torre.equals("C") && !torre.equals("S")) {
                System.out.println("Torre invalida. Debe ser A, B o C.");
            }
        } while (!torre.equals("A") && !torre.equals("B") && !torre.equals("C") && !torre.equals("S"));
        return torre;
    }

}//Close TorreHanoi