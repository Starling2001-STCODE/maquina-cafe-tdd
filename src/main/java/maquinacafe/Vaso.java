package maquinacafe;

/**
 * Dispensador de vasos de un mismo tamaño.
 * cantidadVasos: cuántos vasos quedan; contenido: onzas de café que lleva cada vaso.
 */
public class Vaso {

    private int cantidadVasos;
    private int contenido;

    public Vaso(int cantidadVasos, int contenido) {
        this.cantidadVasos = cantidadVasos;
        this.contenido = contenido;
    }

    public boolean hasVasos(int cantidadVasos) {
        return cantidadVasos > 0 && this.cantidadVasos >= cantidadVasos;
    }

    public void giveVasos(int cantidadVasos) {
        this.cantidadVasos -= cantidadVasos;
    }

    public int getCantidadVasos() {
        return cantidadVasos;
    }

    public void setCantidadVasos(int cantidadVasos) {
        this.cantidadVasos = cantidadVasos;
    }

    public int getContenido() {
        return contenido;
    }

    public void setContenido(int contenido) {
        this.contenido = contenido;
    }
}
