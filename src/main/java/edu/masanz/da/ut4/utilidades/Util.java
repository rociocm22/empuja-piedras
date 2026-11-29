package edu.masanz.da.ut4.utilidades;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;

public class Util {

    public static Nivel generarNivel(int n) {

        if (n < 0 || n > getTotalNiveles()-1) {
            return null;
        }
        int inicio = 0;
        for (int i = 0; i < n; i++) {
            int separador = Const.NIVELES.indexOf("---", inicio)+4;
            inicio = separador;
        }
        int titulo = Const.NIVELES.indexOf('\n', inicio);
        String tituloMapa = Const.NIVELES.substring(inicio, titulo);

        int finMapa = Const.NIVELES.indexOf("---", inicio);
        if (finMapa == -1) {
            finMapa = Const.NIVELES.length();
        }
        String mapa = Const.NIVELES.substring(titulo+1, finMapa);

        return new Nivel(tituloMapa, mapa, n);
    }

    public static int getTotalNiveles() {
        int niveles = 1;
        int longitud = Const.NIVELES.length() - 3;
        for (int i = 0; i <= longitud; i++) {
            boolean contiene = Const.NIVELES.substring(i, (i+3)).equals("---");
            if (contiene) {
                niveles++;
            }
        }
        return niveles;
    }
}
