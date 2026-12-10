/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model.docenti;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * @brief Test delle eccezioni dell'area docenti.
 * @author mcava
 */
public class EccezioniDocentiTest {

    @Test
    public void testDatiDocenteNonValidiException() {
        assertEquals("m1", new DatiDocenteNonValidiException("m1").getMessage());
    }

    @Test
    public void testEmailDuplicataException() {
        assertEquals("m2", new EmailDuplicataException("m2").getMessage());
    }

    @Test
    public void testDocenteNonTrovatoException() {
        assertEquals("m3", new DocenteNonTrovatoException("m3").getMessage());
    }

    @Test
    public void testDocenteConPrenotazioniException() {
        assertEquals("m4", new DocenteConPrenotazioniException("m4").getMessage());
    }
}