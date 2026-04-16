package co.edu.poli.examen2_Valbuena.tests.integracion;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import co.edu.poli.examen2_Valbuena.modelo.Apartamento;
import co.edu.poli.examen2_Valbuena.modelo.Casa;
import co.edu.poli.examen2_Valbuena.modelo.Inmueble;
import co.edu.poli.examen2_Valbuena.modelo.Propietario;
import co.edu.poli.examen2_Valbuena.servicios.DAOInmueble;

public class TestDAOInmueble {

    DAOInmueble dao = new DAOInmueble();

    @Test
    void create_apartamento_y_readone() throws Exception {
        Propietario p = new Propietario(1, "Test");
        Apartamento apt = new Apartamento(999001, "01/01/2024", true, p, 3);
        String result = dao.create(apt);
        assertTrue(result.contains("guardado"));
        Inmueble i = dao.readone(999001);
        assertNotNull(i);
        assertTrue(i instanceof Apartamento);
        Apartamento a = (Apartamento) i;
        assertEquals(3, a.getNumeroPiso());
    }

    @Test
    void create_casa_y_readone() throws Exception {
        Propietario p = new Propietario(1, "Test");
        Casa casa = new Casa(999002, "01/01/2024", true, p, 2);
        String result = dao.create(casa);
        assertTrue(result.contains("guardado"));
        Inmueble i = dao.readone(999002);
        assertNotNull(i);
        assertTrue(i instanceof Casa);
        Casa c = (Casa) i;
        assertEquals(2, c.getCantidadPisos());
    }

    @Test
    void readone_noExiste() throws Exception {
        Inmueble i = dao.readone(000000);
        assertNull(i);
    }
}