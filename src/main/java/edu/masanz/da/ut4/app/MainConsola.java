package edu.masanz.da.ut4.app;

import edu.masanz.da.ut4.modelo.Nivel;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

import java.util.Scanner;

public class MainConsola {

    public static void main(String[] args) {
        GUI.mostrarTitulo();

        Nivel nivel = new Nivel("MapaNuevo", "1", 0);

        String action = GUI.pedirAccion();
        while (!action.equals("0")) {

        }

    }
}
