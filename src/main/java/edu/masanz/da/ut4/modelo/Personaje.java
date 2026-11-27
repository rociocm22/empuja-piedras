package edu.masanz.da.ut4.modelo;

public class Personaje {
    private int fila;
    private int columna;

    /**
     * Creando el constructor de Personaje con posicion inicial
     * @param fila fila inicial del personaje
     * @param columna columna inicial del personaje
     */
    public Personaje(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    /**
     * muestra la fila donde se encuentra el personaje
     * @return fila actual
     */
    public int getFila() {
        return fila;
    }

    /**
     * modifica la fila donde se encuentra el personaje
     * @param fila nueva del personaje
     */
    public void setFila(int fila) {
        this.fila = fila;
    }

    /**
     * muestra la columna donde se encuentra el personaje
     * @return columna actual
     */
    public int getColumna() {
        return columna;
    }

    /**
     * modifica la columna donde se encuentra el personaje
     * @param columna nueva del personaje
     */
    public void setColumna(int columna) {
        this.columna = columna;
    }
}
