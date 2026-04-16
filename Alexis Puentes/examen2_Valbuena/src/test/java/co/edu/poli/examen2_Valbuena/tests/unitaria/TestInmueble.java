package co.edu.poli.examen2_Valbuena.tests.unitaria;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import co.edu.poli.examen2_Valbuena.modelo.Apartamento;
import co.edu.poli.examen2_Valbuena.modelo.Inmueble;
import co.edu.poli.examen2_Valbuena.modelo.Propietario;

public class TestInmueble {

    @Test
    void desactivar_cambiaEstadoAFalso() {
        Propietario p = new Propietario(1, "Test");
        Inmueble i = new Apartamento(101, "01/01/2024", true, p, 3);
        String mensaje = i.desactivar();
        assertFalse(i.isEstado());
        assertTrue(mensaje.contains("DESACTIVADO"));
    }

    @Test
    void activar_cambiaEstadoAVerdadero() {
        Propietario p = new Propietario(1, "Test");
        Inmueble i = new Apartamento(101, "01/01/2024", false, p, 3);
        String mensaje = i.activar();
        assertTrue(i.isEstado());
        assertTrue(mensaje.contains("ACTIVADO"));
    }

    @Test
    void getters_retornaValoresCorrectos() {
        Propietario p = new Propietario(1, "Test");
        Inmueble i = new Apartamento(101, "01/01/2024", true, p, 3);
        assertEquals(101, i.getNumero());
        assertEquals("01/01/2024", i.getFechaCompra());
        assertTrue(i.isEstado());
        assertEquals(p, i.getPropietario());
    }

    @Test
    void setters_modificanValores() {
        Propietario p = new Propietario(1, "Test");
        Propietario nuevo = new Propietario(2, "Nuevo");
        Inmueble i = new Apartamento(101, "01/01/2024", true, p, 3);
        i.setNumero(202);
        i.setFechaCompra("15/06/2025");
        i.setEstado(false);
        i.setPropietario(nuevo);
        assertEquals(202, i.getNumero());
        assertEquals("15/06/2025", i.getFechaCompra());
        assertFalse(i.isEstado());
        assertEquals(nuevo, i.getPropietario());
    }

    @Test
    void toString_contieneDatos() {
        Propietario p = new Propietario(1, "Test");
        Inmueble i = new Apartamento(101, "01/01/2024", true, p, 3);
        String texto = i.toString();
        assertTrue(texto.contains("101"));
        assertTrue(texto.contains("01/01/2024"));
    }
}