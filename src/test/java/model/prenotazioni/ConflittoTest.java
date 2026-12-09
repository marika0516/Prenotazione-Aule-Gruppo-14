package model.prenotazioni;

import java.time.LocalDateTime;
import java.util.Arrays;
import model.aule.Aula;
import model.docenti.Docente;
import org.junit.Test;
import static org.junit.Assert.*;

public class ConflittoTest {

    @Test
    public void conflittoEdEccezioneConservanoIDati() throws Exception {
        Prenotazione p = new Prenotazione("P1", new Aula("A1", "Aula 1", "E", 0, 50),
                new Docente("rossi@unisa.it", "Mario", "Rossi"), TipoAttivita.LEZIONE, "Analisi",
                LocalDateTime.of(2026, 1, 12, 10, 0), LocalDateTime.of(2026, 1, 12, 12, 0), null);
        Conflitto c = new Conflitto(p, TipoConflitto.AULA);
        assertSame(p, c.getPrenotazioneEsistente());
        assertEquals(TipoConflitto.AULA, c.getTipo());

        ConflittoPrenotazioneException e = new ConflittoPrenotazioneException(Arrays.asList(c));
        assertEquals(1, e.getConflitti().size());
        e.getConflitti().clear(); 
        assertEquals(1, e.getConflitti().size());
    }
}