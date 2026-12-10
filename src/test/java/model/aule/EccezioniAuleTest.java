/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model.aule;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * @brief Test delle eccezioni dell'area aule.
 * @author chric
 */
public class EccezioniAuleTest {

    @Test
    public void testDatiAulaNonValidiException() {
        assertEquals("m1", new DatiAulaNonValidiException("m1").getMessage());
    }

    @Test
    public void testCodiceAulaDuplicatoException() {
        assertEquals("m2", new CodiceAulaDuplicatoException("m2").getMessage());
    }

    @Test
    public void testAulaNonTrovataException() {
        assertEquals("m3", new AulaNonTrovataException("m3").getMessage());
    }

    @Test
    public void testAulaConPrenotazioniException() {
        assertEquals("m4", new AulaConPrenotazioniException("m4").getMessage());
    }
}
