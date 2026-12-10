/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package model.aule;

import java.util.Arrays;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * @brief Test della classe GestoreAule.
 * @author chric
 */
public class GestoreAuleTest {

    private GestoreAule gestore;
    private Aula a1, a2, a3;

    @Before
    public void setUp() throws Exception {
        gestore = new GestoreAule(codice -> codice.equals("A2"));
        a1 = new Aula("A1", "Aula Magna", "E", 0, 200);
        a2 = new Aula("A2", "Aula Rossa", "E", 1, 50);
        a3 = new Aula("B1", "Laboratorio", "F", 2, 30);
    }

    @Test
    public void testInserisci() throws Exception {
        gestore.inserisci(a1);
        assertSame(a1, gestore.getAula("A1"));
        assertEquals(1, gestore.elenco().size());
    }

    @Test(expected = CodiceAulaDuplicatoException.class)
    public void testInserisciCodiceDuplicato() throws Exception {
        gestore.inserisci(a1);
        gestore.inserisci(new Aula("A1", "Altra", "F", 1, 10));
    }

    @Test
    public void testModifica() throws Exception {
        gestore.inserisci(a1);
        gestore.modifica("A1", "Aula Blu", "G", 3, 120);
        Aula a = gestore.getAula("A1");
        assertEquals("Aula Blu", a.getNome());
        assertEquals("G", a.getEdificio());
        assertEquals(3, a.getPiano());
        assertEquals(120, a.getCapienza());
    }

    @Test(expected = AulaNonTrovataException.class)
    public void testModificaAulaInesistente() throws Exception {
        gestore.modifica("ZZ", "Aula", "E", 0, 10);
    }

    @Test
    public void testModificaDatiNonValidiNonCambiaNiente() throws Exception {
        gestore.inserisci(a1);
        try {
            gestore.modifica("A1", "Aula Blu", "G", 3, 0);
            fail("Doveva lanciare DatiAulaNonValidiException");
        } catch (DatiAulaNonValidiException e) {
            assertEquals("Aula Magna", gestore.getAula("A1").getNome());
            assertEquals(200, gestore.getAula("A1").getCapienza());
        }
    }

    @Test
    public void testCancella() throws Exception {
        gestore.inserisci(a1);
        gestore.cancella("A1");
        assertNull(gestore.getAula("A1"));
        assertTrue(gestore.elenco().isEmpty());
    }

    @Test(expected = AulaNonTrovataException.class)
    public void testCancellaAulaInesistente() throws Exception {
        gestore.cancella("ZZ");
    }

    @Test(expected = AulaConPrenotazioniException.class)
    public void testCancellaAulaConPrenotazioni() throws Exception {
        gestore.inserisci(a2);
        gestore.cancella("A2");
    }

    @Test
    public void testGetAula() throws Exception {
        gestore.inserisci(a1);
        assertSame(a1, gestore.getAula("A1"));
        assertNull(gestore.getAula("ZZ"));
    }

    @Test
    public void testElenco() throws Exception {
        gestore.inserisci(a1);
        gestore.inserisci(a2);
        gestore.inserisci(a3);
        List<Aula> elenco = gestore.elenco();
        assertEquals(3, elenco.size());
        assertTrue(elenco.containsAll(Arrays.asList(a1, a2, a3)));
    }

    @Test
    public void testCerca() throws Exception {
        gestore.inserisci(a1);
        gestore.inserisci(a2);
        gestore.inserisci(a3);
        assertEquals(Arrays.asList(a2), gestore.cerca("Rossa", null, null));
        assertEquals(Arrays.asList(a3), gestore.cerca(null, "B1", null));
        assertEquals(Arrays.asList(a1), gestore.cerca(null, null, 100));
        assertEquals(3, gestore.cerca(null, null, null).size());
        assertTrue(gestore.cerca("Inesistente", null, null).isEmpty());
    }

    @Test
    public void testRipristina() throws Exception {
        gestore.inserisci(a3);
        gestore.ripristina(Arrays.asList(a1, a2));
        assertNull(gestore.getAula("B1")); 
        assertEquals(2, gestore.elenco().size());
        assertSame(a1, gestore.getAula("A1"));
    }
}