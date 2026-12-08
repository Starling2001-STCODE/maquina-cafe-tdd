package maquinacafe;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Pruebas añadidas por el equipo (no vienen en la guía). Cada una se escribió en rojo
 * antes del cambio que la hace pasar, durante la fase de refactorización.
 */
public class TestMejorasRefactor {
    MaquinaDeCafe maquinaDeCafe;

    @Before
    public void setUp() {
        maquinaDeCafe = new MaquinaDeCafe();
        maquinaDeCafe.setCafetera(new Cafetera(50));
        maquinaDeCafe.setVasosPequeno(new Vaso(5, 3));
        maquinaDeCafe.setVasosMediano(new Vaso(5, 5));
        maquinaDeCafe.setVasosGrande(new Vaso(5, 7));
        maquinaDeCafe.setAzucarero(new Azucarero(2));
    }

    @Test
    public void noDeberiaGastarCafeNiVasosSiFaltaAzucar() {
        Vaso vaso = maquinaDeCafe.getTipoDeVaso("grande");

        String resultado = maquinaDeCafe.getVasoDeCafe(vaso, 1, 3);

        assertEquals("No hay Azucar", resultado);
        assertEquals(50, maquinaDeCafe.getCafetera().getCantidadCafe());
        assertEquals(5, maquinaDeCafe.getVasosGrande().getCantidadVasos());
    }

    @Test
    public void deberiaServirLasOnzasDeCadaTamano() {
        maquinaDeCafe.getVasoDeCafe(maquinaDeCafe.getTipoDeVaso("pequeno"), 1, 0);
        assertEquals(47, maquinaDeCafe.getCafetera().getCantidadCafe());

        maquinaDeCafe.getVasoDeCafe(maquinaDeCafe.getTipoDeVaso("mediano"), 1, 0);
        assertEquals(42, maquinaDeCafe.getCafetera().getCantidadCafe());

        maquinaDeCafe.getVasoDeCafe(maquinaDeCafe.getTipoDeVaso("grande"), 1, 0);
        assertEquals(35, maquinaDeCafe.getCafetera().getCantidadCafe());
    }

    @Test
    public void deberiaPermitirCafeSinAzucar() {
        Vaso vaso = maquinaDeCafe.getTipoDeVaso("mediano");

        assertEquals("Felicitaciones", maquinaDeCafe.getVasoDeCafe(vaso, 1, 0));
        assertEquals(2, maquinaDeCafe.getAzucarero().getCantidadAzucar());
    }

    @Test
    public void deberiaRechazarUnTamanoInexistente() {
        Vaso vaso = maquinaDeCafe.getTipoDeVaso("extra grande");

        assertNull(vaso);
        assertEquals("No hay Vasos", maquinaDeCafe.getVasoDeCafe(vaso, 1, 1));
    }
}
