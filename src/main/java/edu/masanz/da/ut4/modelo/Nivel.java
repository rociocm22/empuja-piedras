package edu.masanz.da.ut4.modelo;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.utilidades.Util;
import edu.masanz.da.ut4.vista.consola.GUI;

public class Nivel {

    private String titulo;
    private String nivel;
    private int numNivel;
    private String nivelInicial;
    private String nivelActual;
    private Personaje personaje;


    public Nivel(String titulo, String nivel, int numNivel) {
      this.titulo = titulo;
      this.numNivel = numNivel;
      this.nivelInicial = nivel;
      this.nivelActual = nivel;

      // Personaje personaje = new Personaje();
      personaje.getFila();
      personaje.getColumna();

      //TODO Localiza al personaje; si no hay ninguna casilla J, rechaza la construcción con una RuntimeException.
    }

    public Personaje buscarPersonaje() {
        int fila = 0;
        int columna = 0;
        for (int i = 0; i < nivelActual.length(); i++) {
            char c = nivelActual.charAt(i);
            if (c == '\n') {
                fila++;
                columna = 0;
            }
            if (c == 'J') {
                return new Personaje(personaje.getFila(), personaje.getColumna());
            }


        }
        return null;
    }

    public String obtenerCasilla(int fila, int columna) {
        return null;
    }

    public void modificarCasilla(int fila, int columna, String casilla) {
    }

    public boolean contiene(int fila, int columna) {
        return false;
    }

    public int getFilas() {
        //int cantiFilas = nivelActual;
        //for (int i = 0; i < cantiFilas; i++) {

        //}


        return 0;
    }

    public int getColumnas() {
        return 0;
    }

    public boolean estaTerminada() {
        return false;
    }

    public boolean mover(String accion) {
        return false;
    }

    public void mostrarMapa() {
    }

    public void gestionarAccion(String accion) {
    }

    public String getTitulo() {
        return null;
    }

    public void reiniciar() {
    }

    public void siguienteNivel() {
    }

    public int getNumNivel() {
        return 0;
    }

    public String getNivelInicial() {
        return null;
    }
}
