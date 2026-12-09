package model.prenotazioni;

import java.time.LocalDate;
import org.junit.Test;
import static org.junit.Assert.*;

public class RicorrenzaTest {

    @Test
    public void creaRicorrenzaValida() throws Exception {
        Ricorrenza r = new Ricorrenza("S1", LocalDate.of(2026, 1, 5), LocalDate.of(2026, 2, 5));
        assertEquals("S1", r.getIdSerie());
        assertEquals(LocalDate.of(2026, 1, 5), r.getDataInizio());
        assertEquals(LocalDate.of(2026, 2, 5), r.getDataFine());
    }

    @Test
    public void inizioEFineUgualiAccettate() throws Exception {
        LocalDate d = LocalDate.of(2026, 1, 5);
        assertEquals(d, new Ricorrenza("S1", d, d).getDataFine());
    }

    @Test(expected = DatiPrenotazioneNonValidiException.class)
    public void fineAntecedenteRifiutata() throws Exception {
        new Ricorrenza("S1", LocalDate.of(2026, 2, 5), LocalDate.of(2026, 1, 5));
    }

    @Test(expected = DatiPrenotazioneNonValidiException.class)
    public void idNulloRifiutato() throws Exception {
        new Ricorrenza(null, LocalDate.of(2026, 1, 5), LocalDate.of(2026, 2, 5));
    }
}