/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model.docenti;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * @brief Test della classe Docente.
 * @author mcava
 */
public class DocenteTest {

    private Docente docente;

    @Before
    public void setUp() throws Exception {
        docente = new Docente("rossi@unisa.it", "Mario", "Rossi");
    }

    @Test
    public void testCostruttoreTogliSpazi() throws Exception {
        Docente d = new Docente(" verdi@unisa.it ", " Anna ", " Verdi ");
        assertEquals("verdi@unisa.it", d.getEmail());
        assertEquals("Anna", d.getNome());
        assertEquals("Verdi", d.getCognome());
    }

    @Test(expected = DatiDocenteNonValidiException.class)
    public void testCostruttoreEmailVuota() throws Exception {
        new Docente("", "Mario", "Rossi");
    }

    @Test(expected = DatiDocenteNonValidiException.class)
    public void testCostruttoreNomeNull() throws Exception {
        new Docente("rossi@unisa.it", null, "Rossi");
    }

    @Test(expected = DatiDocenteNonValidiException.class)
    public void testCostruttoreCognomeVuoto() throws Exception {
        new Docente("rossi@unisa.it", "Mario", "  ");
    }

    @Test
    public void testGetEmail() {
        assertEquals("rossi@unisa.it", docente.getEmail());
    }

    @Test
    public void testGetNome() {
        assertEquals("Mario", docente.getNome());
    }

    @Test
    public void testGetCognome() {
        assertEquals("Rossi", docente.getCognome());
    }

    @Test
    public void testSetEmail() throws Exception {
        docente.setEmail("mario.rossi@unisa.it");
        assertEquals("mario.rossi@unisa.it", docente.getEmail());
    }

    @Test(expected = DatiDocenteNonValidiException.class)
    public void testSetEmailVuota() throws Exception {
        docente.setEmail("");
    }

    @Test
    public void testSetNome() throws Exception {
        docente.setNome("Luigi");
        assertEquals("Luigi", docente.getNome());
    }

    @Test(expected = DatiDocenteNonValidiException.class)
    public void testSetNomeVuoto() throws Exception {
        docente.setNome(" ");
    }

    @Test
    public void testSetCognome() throws Exception {
        docente.setCognome("Bianchi");
        assertEquals("Bianchi", docente.getCognome());
        assertEquals("Mario", docente.getNome());
    }

    @Test(expected = DatiDocenteNonValidiException.class)
    public void testSetCognomeNull() throws Exception {
        docente.setCognome(null);
    }

    @Test
    public void testEquals() throws Exception {
        Docente stessaEmail = new Docente("rossi@unisa.it", "Altro", "Nome");
        Docente altraEmail = new Docente("verdi@unisa.it", "Mario", "Rossi");
        assertEquals(docente, stessaEmail);
        assertNotEquals(docente, altraEmail);
        assertNotEquals(docente, null);
    }

    @Test
    public void testHashCode() throws Exception {
        Docente stessaEmail = new Docente("rossi@unisa.it", "Altro", "Nome");
        assertEquals(docente.hashCode(), stessaEmail.hashCode());
    }

    @Test
    public void testToString() {
        String s = docente.toString();
        assertTrue(s.contains("Rossi"));
        assertTrue(s.contains("Mario"));
    }

    @Test
    public void testCompareTo() throws Exception {
        Docente bianchi = new Docente("b@unisa.it", "Anna", "Bianchi");
        Docente rossiLuigi = new Docente("l@unisa.it", "Luigi", "Rossi");
        assertTrue(bianchi.compareTo(docente) < 0);
        assertTrue(rossiLuigi.compareTo(docente) < 0); 
        assertTrue(docente.compareTo(bianchi) > 0);
    }
}
