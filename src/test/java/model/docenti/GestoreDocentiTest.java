/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model.docenti;

import java.util.Arrays;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * @brief Test della classe GestoreDocenti.
 * @author mcava
 */
public class GestoreDocentiTest {

    private GestoreDocenti gestore;
    private Docente rossi, bianchi, verdi;

    @Before
    public void setUp() throws Exception {
        // finta verifica: solo bianchi ha prenotazioni
        gestore = new GestoreDocenti(email -> email.equals("bianchi@unisa.it"));
        rossi = new Docente("rossi@unisa.it", "Mario", "Rossi");
        bianchi = new Docente("bianchi@unisa.it", "Anna", "Bianchi");
        verdi = new Docente("verdi@unisa.it", "Luca", "Verdi");
    }

    @Test
    public void testInserisci() throws Exception {
        gestore.inserisci(rossi);
        assertSame(rossi, gestore.getDocente("rossi@unisa.it"));
        assertEquals(1, gestore.elenco().size());
    }

    @Test(expected = EmailDuplicataException.class)
    public void testInserisciEmailDuplicata() throws Exception {
        gestore.inserisci(rossi);
        gestore.inserisci(new Docente("rossi@unisa.it", "Altro", "Docente"));
    }

    @Test
    public void testModifica() throws Exception {
        gestore.inserisci(rossi);
        gestore.modifica("rossi@unisa.it", "Luigi", "Neri");
        Docente d = gestore.getDocente("rossi@unisa.it");
        assertEquals("Luigi", d.getNome());
        assertEquals("Neri", d.getCognome());
    }

    @Test(expected = DocenteNonTrovatoException.class)
    public void testModificaDocenteInesistente() throws Exception {
        gestore.modifica("nessuno@unisa.it", "Luigi", "Neri");
    }

    @Test
    public void testModificaEmail() throws Exception {
        gestore.inserisci(rossi);
        gestore.modificaEmail("rossi@unisa.it", "mario.rossi@unisa.it");
        assertNull(gestore.getDocente("rossi@unisa.it"));
        assertEquals("Rossi", gestore.getDocente("mario.rossi@unisa.it").getCognome());
    }

    @Test(expected = EmailDuplicataException.class)
    public void testModificaEmailGiaUsata() throws Exception {
        gestore.inserisci(rossi);
        gestore.inserisci(verdi);
        gestore.modificaEmail("rossi@unisa.it", "verdi@unisa.it");
    }

    @Test
    public void testCancella() throws Exception {
        gestore.inserisci(rossi);
        gestore.cancella("rossi@unisa.it");
        assertNull(gestore.getDocente("rossi@unisa.it"));
        assertTrue(gestore.elenco().isEmpty());
    }

    @Test(expected = DocenteConPrenotazioniException.class)
    public void testCancellaDocenteConPrenotazioni() throws Exception {
        gestore.inserisci(bianchi);
        gestore.cancella("bianchi@unisa.it");
    }

    @Test(expected = DocenteNonTrovatoException.class)
    public void testCancellaDocenteInesistente() throws Exception {
        gestore.cancella("nessuno@unisa.it");
    }

    @Test
    public void testGetDocente() throws Exception {
        gestore.inserisci(rossi);
        assertSame(rossi, gestore.getDocente("rossi@unisa.it"));
        assertNull(gestore.getDocente("nessuno@unisa.it"));
    }

    @Test
    public void testElenco() throws Exception {
        gestore.inserisci(verdi);
        gestore.inserisci(rossi);
        gestore.inserisci(bianchi);
        List<Docente> elenco = gestore.elenco();
        assertEquals(Arrays.asList(bianchi, rossi, verdi), elenco); 
    }

    @Test
    public void testCercaPerCognome() throws Exception {
        gestore.inserisci(rossi);
        gestore.inserisci(bianchi);
        List<Docente> trovati = gestore.cercaPerCognome("Rossi");
        assertEquals(1, trovati.size());
        assertSame(rossi, trovati.get(0));
        assertTrue(gestore.cercaPerCognome("Gialli").isEmpty());
    }

    @Test
    public void testRipristina() throws Exception {
        gestore.inserisci(verdi);
        gestore.ripristina(Arrays.asList(rossi, bianchi));
        assertNull(gestore.getDocente("verdi@unisa.it")); 
        assertEquals(2, gestore.elenco().size());
        assertSame(rossi, gestore.getDocente("rossi@unisa.it"));
    }
}