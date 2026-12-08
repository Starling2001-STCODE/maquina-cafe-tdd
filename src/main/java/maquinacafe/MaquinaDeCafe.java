package maquinacafe;

/**
 * Coordina los tres componentes: vasos, cafetera y azucarero.
 * Primero comprueba que hay de todo y solo entonces descuenta, para que un
 * pedido fallido no gaste café ni vasos.
 */
public class MaquinaDeCafe {

    public static final String NO_HAY_VASOS = "No hay Vasos";
    public static final String NO_HAY_CAFE = "No hay Cafe";
    public static final String NO_HAY_AZUCAR = "No hay Azucar";
    public static final String FELICITACIONES = "Felicitaciones";

    // Visibilidad de paquete: las pruebas de la guía leen estos campos directamente.
    Cafetera cafetera;
    Vaso vasosPequeno;
    Vaso vasosMediano;
    Vaso vasosGrande;
    Azucarero azucarero;

    public Vaso getTipoDeVaso(String tipoDeVaso) {
        if (tipoDeVaso == null) {
            return null;
        }
        switch (tipoDeVaso.trim().toLowerCase()) {
            case "pequeno":
            case "pequeño":
                return vasosPequeno;
            case "mediano":
                return vasosMediano;
            case "grande":
                return vasosGrande;
            default:
                return null;
        }
    }

    public String getVasoDeCafe(Vaso tipoDeVaso, int cantidadDeVasos, int cantidadDeAzucar) {
        if (tipoDeVaso == null || !tipoDeVaso.hasVasos(cantidadDeVasos)) {
            return NO_HAY_VASOS;
        }
        int cafeNecesario = tipoDeVaso.getContenido() * cantidadDeVasos;
        if (!cafetera.hasCafe(cafeNecesario)) {
            return NO_HAY_CAFE;
        }
        if (!azucarero.hasAzucar(cantidadDeAzucar)) {
            return NO_HAY_AZUCAR;
        }

        tipoDeVaso.giveVasos(cantidadDeVasos);
        cafetera.giveCafe(cafeNecesario);
        azucarero.giveAzucar(cantidadDeAzucar);
        return FELICITACIONES;
    }

    public Cafetera getCafetera() { return cafetera; }
    public void setCafetera(Cafetera cafetera) { this.cafetera = cafetera; }

    public Vaso getVasosPequeno() { return vasosPequeno; }
    public void setVasosPequeno(Vaso vasosPequeno) { this.vasosPequeno = vasosPequeno; }

    public Vaso getVasosMediano() { return vasosMediano; }
    public void setVasosMediano(Vaso vasosMediano) { this.vasosMediano = vasosMediano; }

    public Vaso getVasosGrande() { return vasosGrande; }
    public void setVasosGrande(Vaso vasosGrande) { this.vasosGrande = vasosGrande; }

    public Azucarero getAzucarero() { return azucarero; }
    public void setAzucarero(Azucarero azucarero) { this.azucarero = azucarero; }
}
