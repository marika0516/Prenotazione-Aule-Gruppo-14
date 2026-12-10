package model.aule;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * @brief Test della classe Aula.
 * @author chric
 */
public class AulaTest {

    private Aula aula;

    @Before
    public void setUp() throws Exception {
        aula = new Aula("A1", "Aula Magna", "E", 0, 100);
    }

    @Test
    public void testGetCodice() {
        assertEquals("A1", aula.getCodice());
    }

    @Test
    public void testGetNome() {
        assertEquals("Aula Magna", aula.getNome());
    }

    @Test
    public void testGetEdificio() {
        assertEquals("E", aula.getEdificio());
    }

    @Test
    public void testGetPiano() {
        assertEquals(0, aula.getPiano());
    }

    @Test
    public void testGetCapienza() {
        assertEquals(100, aula.getCapienza());
    }

    @Test(expected = DatiAulaNonValidiException.class)
    public void testCostruttoreCodiceVuoto() throws Exception {
        new Aula("", "Aula", "E", 0, 50);
    }

    @Test(expected = DatiAulaNonValidiException.class)
    public void testCostruttoreNomeNull() throws Exception {
        new Aula("A2", null, "E", 0, 50);
    }

    @Test(expected = DatiAulaNonValidiException.class)
    public void testCostruttoreCapienzaZero() throws Exception {
        new Aula("A2", "Aula", "E", 0, 0);
    }

    @Test
    public void testSetNome() throws Exception {
        aula.setNome("Aula Rossa");
        assertEquals("Aula Rossa", aula.getNome());
    }

    @Test(expected = DatiAulaNonValidiException.class)
    public void testSetNomeVuoto() throws Exception {
        aula.setNome("");
    }

    @Test
    public void testSetEdificio() throws Exception {
        aula.setEdificio("F");
        assertEquals("F", aula.getEdificio());
    }

    @Test(expected = DatiAulaNonValidiException.class)
    public void testSetEdificioNull() throws Exception {
        aula.setEdificio(null);
    }

    @Test
    public void testSetPiano() {
        aula.setPiano(2);
        assertEquals(2, aula.getPiano());
    }

    @Test
    public void testSetCapienza() throws Exception {
        aula.setCapienza(150);
        assertEquals(150, aula.getCapienza());
    }

    @Test(expected = DatiAulaNonValidiException.class)
    public void testSetCapienzaNegativa() throws Exception {
        aula.setCapienza(-5);
    }

    @Test
    public void testEquals() throws Exception {
        Aula stessoCodice = new Aula("A1", "Altro nome", "F", 1, 30);
        Aula altroCodice = new Aula("A2", "Aula Magna", "E", 0, 100);
        assertEquals(aula, stessoCodice);
        assertNotEquals(aula, altroCodice);
        assertNotEquals(aula, null);
    }

    @Test
    public void testHashCode() throws Exception {
        Aula stessoCodice = new Aula("A1", "Altro nome", "F", 1, 30);
        assertEquals(aula.hashCode(), stessoCodice.hashCode());
    }

    @Test
    public void testToString() {
        assertTrue(aula.toString().contains("A1"));
    }
}