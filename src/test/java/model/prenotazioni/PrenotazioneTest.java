package model.prenotazioni;

import java.time.LocalDateTime;
import model.aule.Aula;
import model.docenti.Docente;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class PrenotazioneTest {

    private Aula aula;
    private Docente docente;
    private final LocalDateTime ore10 = LocalDateTime.of(2026, 1, 12, 10, 0);
    private final LocalDateTime ore12 = LocalDateTime.of(2026, 1, 12, 12, 0);
    private final LocalDateTime ore14 = LocalDateTime.of(2026, 1, 12, 14, 0);

    @Before
    public void setUp() throws Exception {
        aula = new Aula("A1", "Aula Magna", "E", 0, 100);
        docente = new Docente("rossi@unisa.it", "Mario", "Rossi");
    }

    private Prenotazione crea(String id, LocalDateTime inizio, LocalDateTime fine) throws Exception {
        return new Prenotazione(id, aula, docente, TipoAttivita.LEZIONE, "Analisi", inizio, fine, null);
    }

    @Test
    public void creaPrenotazioneValida() throws Exception {
        Prenotazione p = crea("P1", ore10, ore12);
        assertEquals("P1", p.getId());
        assertSame(aula, p.getAula());
        assertSame(docente, p.getDocente());
        assertEquals(TipoAttivita.LEZIONE, p.getTipo());
        assertEquals("Analisi", p.getDenominazione());
        assertEquals(ore10, p.getInizio());
        assertEquals(ore12, p.getFine());
        assertNull(p.getRicorrenza());
        assertFalse(p.isRicorrente());
    }

    @Test(expected = DatiPrenotazioneNonValidiException.class)
    public void fineUgualeInizioRifiutata() throws Exception {
        crea("P1", ore10, ore10);
    }

    @Test(expected = DatiPrenotazioneNonValidiException.class)
    public void finePrimaDellInizioRifiutata() throws Exception {
        crea("P1", ore12, ore10);
    }

    @Test(expected = DatiPrenotazioneNonValidiException.class)
    public void aulaNullaRifiutata() throws Exception {
        new Prenotazione("P1", null, docente, TipoAttivita.LEZIONE, "Analisi", ore10, ore12, null);
    }

    @Test(expected = DatiPrenotazioneNonValidiException.class)
    public void denominazioneVuotaRifiutata() throws Exception {
        new Prenotazione("P1", aula, docente, TipoAttivita.LEZIONE, "  ", ore10, ore12, null);
    }

    @Test
    public void intervalliSovrapposti() throws Exception {
        Prenotazione a = crea("P1", ore10, ore12);
        Prenotazione b = crea("P2", ore10.plusHours(1), ore14);
        assertTrue(a.siSovrapponeA(b));
        assertTrue(b.siSovrapponeA(a));
    }

    @Test
    public void intervalliAdiacentiNonSiSovrappongono() throws Exception {
        Prenotazione a = crea("P1", ore10, ore12);
        Prenotazione b = crea("P2", ore12, ore14);
        assertFalse(a.siSovrapponeA(b));
        assertFalse(b.siSovrapponeA(a));
    }

    @Test
    public void ricorrenteSeHaRicorrenza() throws Exception {
        Ricorrenza r = new Ricorrenza("S1", ore10.toLocalDate(), ore10.toLocalDate().plusWeeks(3));
        Prenotazione p = new Prenotazione("P1", aula, docente, TipoAttivita.LEZIONE, "Analisi", ore10, ore12, r);
        assertTrue(p.isRicorrente());
        assertSame(r, p.getRicorrenza());
    }

    @Test
    public void compareToOrdinaPerInizio() throws Exception {
        Prenotazione prima = crea("P1", ore10, ore12);
        Prenotazione dopo = crea("P2", ore12, ore14);
        assertTrue(prima.compareTo(dopo) < 0);
        assertTrue(dopo.compareTo(prima) > 0);
    }

    @Test
    public void equalsBasatoSullId() throws Exception {
        Prenotazione a = crea("P1", ore10, ore12);
        Prenotazione b = crea("P1", ore12, ore14);
        Prenotazione c = crea("P2", ore10, ore12);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);
    }
}