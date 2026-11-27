package edu.masanz.da.ut4.vista.consola;

import java.util.Scanner;

public class GUI {

    private static Scanner scanner = new Scanner(System.in);


    public static void mostrarTitulo() {
        System.out.println("PROYECTO UT4");
    }

    public static void mostrarMenu() {
        System.out.println("Opciones disponibles:\n" +
                "    W. Mover arriba\n" +
                "    A. Mover izquierda\n" +
                "    S. Mover abajo\n" +
                "    D. Mover derecha\n" +
                "    0. Salir");
    }

    public static void mostrarCasilla(String simbolo) {
        System.out.print("[" + simbolo + "]");
    }

    public static void nuevaLinea() {
        System.out.println();
    }

    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static String pedirAccion() {
        System.out.println("Introduce una acción: ");
        String linea = scanner.nextLine().toUpperCase();
        if (linea.isBlank()) {
            return "0";
        }
        return linea;
    }
}
