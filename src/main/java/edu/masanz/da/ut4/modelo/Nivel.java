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

        personaje = buscarPersonaje();
        if (personaje == null) {
            throw new RuntimeException("No se encontro al personaje");
        }
    }

    //TODO mejorar metodo con getFilas getColumnas
    public Personaje buscarPersonaje() {
        int longitud = nivelActual.length();
        int fila = 0;
        int columna = 0;
        for (int i = 0; i < longitud; i++) {
            char c = nivelActual.charAt(i);
            if (c == '\n') {
                fila++;
                columna = 0;
            } else if (c == Const.JUGADOR.charAt(0)) {
                return new Personaje(fila, columna);
            } else {
                columna++;
            }
        }
        return null;
    }

    public String obtenerCasilla(int fila, int columna) {
        if (!contiene(fila, columna)) {
            return null;
        }
        int fil = 0;
        int col = 0;
        int longitud = nivelActual.length();
        for (int i = 0; i < longitud; i++) {
            if (fil == fila && col == columna) {
                return nivelActual.substring(i, i + 1);
            }

            char c = nivelActual.charAt(i);

            if (c == '\n') {
                fil++;
                col = 0;
            } else {
                col++;
            }
        }
        return null;
    }


    public void modificarCasilla(int fila, int columna, String casilla) {
        if (contiene(fila, columna)) {
            int idx = fila * (getColumnas() + 1) + columna;
            nivelActual = nivelActual.substring(0, idx)
                    + casilla + nivelActual.substring(idx + 1);
        }
    }

    public boolean contiene(int fila, int columna) {
        return fila >= 0 && fila < getFilas()
                && columna >= 0 && columna < getColumnas();
    }

    public int getFilas() {

        int cantFilNivel = 0;
        int largoFil = nivelActual.length();
        for (int i = 0; i < largoFil; i++) {
            char c = nivelActual.charAt(i);
            if (c == '\n') {
                cantFilNivel++;
            }
        }
        return cantFilNivel;
    }

    public int getColumnas() {
        int columna = 0;
        int longitudN = nivelActual.length();
        for (int i = 0; i < longitudN; i++) {
            char c = nivelActual.charAt(i);
            columna++;
            if (c == '\n') {
                break;
            }
        }
        columna -= 1;
        return columna;
    }

    public boolean estaTerminada() {
        return !nivelActual.contains(Const.PIEDRA);
    }


    //TODO Realiza un desplazamiento o un empuje según las reglas descritas.
    // Devuelve true si se realiza y false si se rechaza. También rechaza null,
    // direcciones distintas de W/A/S/D y movimientos con el nivel terminado.
    // Una cadena como DD no representa dos movimientos.
    public boolean mover(String accion) {

        if (accion == null || estaTerminada()) {
            return false;
        }
        int fila = personaje.getFila();
        int columna = personaje.getColumna();

        int movimientoFil = fila;
        int movimientoCol = columna;

        switch (accion.toUpperCase()) {
            case "W" -> movimientoFil--;
            case "S" -> movimientoFil++;
            case "A" -> movimientoCol--;
            case "D" -> movimientoCol++;
            default -> {
                return false;
            }
        }

        if (!contiene(movimientoFil, movimientoCol)) {
            return false;
        }

        String casilla = obtenerCasilla(movimientoFil, movimientoCol);

        if (casilla.equals(Const.PIEDRA)) {

            int filaPiedra = movimientoFil + (movimientoFil - fila);
            int columnaPiedra = movimientoCol + (movimientoCol - columna);

            if (!contiene(filaPiedra, columnaPiedra)) {
                return false;
            }

            String siguienteCasilla = obtenerCasilla(filaPiedra, columnaPiedra);

            if (siguienteCasilla.equals(Const.LIBRE)) {
                modificarCasilla(filaPiedra, columnaPiedra, Const.PIEDRA);

            } else if (siguienteCasilla.equals(Const.DESTINO)) {
                modificarCasilla(filaPiedra, columnaPiedra, Const.COLOCADA);

            } else {
                return false;
            }

        } else if (!casilla.equals(Const.LIBRE)) {
            return false;
        }

        modificarCasilla(fila, columna, Const.LIBRE);
        modificarCasilla(movimientoFil, movimientoCol, Const.JUGADOR);

        personaje.setFila(movimientoFil);
        personaje.setColumna(movimientoCol);
        return true;

    }

    public void mostrarMapa() {
        GUI.nuevaLinea();
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                GUI.mostrarCasilla(obtenerCasilla(i, j));
            }
            GUI.nuevaLinea();
        }
    }

    public void gestionarAccion(String accion) {
        if (accion.equals("0")) {
            return;
        }
        if (mover(accion)) {
            String nuevaAccion = personaje.;
        } else {
            GUI.mostrarMensaje("Ingreso inválido");
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void reiniciar() {
        nivelActual = nivelInicial;
        personaje = buscarPersonaje();
    }

    public void siguienteNivel() {
        Nivel nivel = Util.generarNivel(numNivel+1);
        if (nivel != null) {
            nivelActual = nivel.getNivelInicial();
            titulo = nivel.getTitulo();
            nivelInicial = nivel.getNivelInicial();
            personaje = buscarPersonaje();
            numNivel = nivel.getNumNivel();
        }
    }

    public int getNumNivel() {
        return numNivel;
    }

    public String getNivelInicial() {
        return nivelInicial;
    }
}
