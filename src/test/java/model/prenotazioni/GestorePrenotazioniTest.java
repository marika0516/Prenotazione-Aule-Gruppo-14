package model.prenotazioni;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import model.aule.Aula;
import model.docenti.Docente;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class GestorePrenotazioniTest {

    private GestorePrenotazioni gestore;
    private Aula a1, a2;
    private Docente rossi, bianchi;
    // lunedì 12 gennaio 2026
    private final LocalDateTime lun10 = LocalDateTime.of(2026, 1, 12, 10, 0);
    private final LocalDateTime lun12 = LocalDateTime.of(2026, 1, 12, 12, 0);
    private final LocalDateTime lun14 = LocalDateTime.of(2026, 1, 12, 14, 0);

    @Before
    public void setUp() throws Exception {
        gestore = new GestorePrenotazioni();
        a1 = new Aula("A1", "Aula 1", "E", 0, 50);
        a2 = new Aula("A2", "Aula 2", "E", 1, 80);
        rossi = new Docente("rossi@unisa.it", "Mario", "Rossi");
        bianchi = new Docente("bianchi@unisa.it", "Anna", "Bianchi");
    }

    @Test
    public void inserisciSingolaValida() throws Exception {
        Prenotazione p = gestore.inserisciSingola(a1, rossi, TipoAttivita.LEZIONE, "Analisi", lun10, lun12);
        assertNotNull(p.getId());
        assertEquals(1, gestore.elencoOrdinato().size());
        assertFalse(p.isRicorrente());
    }

    @Test
    public void conflittoStessaAula() throws Exception {
        gestore.inserisciSingola(a1, rossi, TipoAttivita.LEZIONE, "Analisi", lun10, lun12);
        try {
            gestore.inserisciSingola(a1, bianchi, TipoAttivita.ESAME, "Fisica", lun10.plusHours(1), lun14);
            fail("Doveva lanciare ConflittoPrenotazioneException");
        } catch (ConflittoPrenotazioneException e) {
            assertEquals(1, e.getConflitti().size());
            assertEquals(TipoConflitto.AULA, e.getConflitti().get(0).getTipo());
        }
        assertEquals(1, gestore.elencoOrdinato().size());
    }

    @Test
    public void conflittoStessoDocente() throws Exception {
        gestore.inserisciSingola(a1, rossi, TipoAttivita.LEZIONE, "Analisi", lun10, lun12);
        try {
            gestore.inserisciSingola(a2, rossi, TipoAttivita.LEZIONE, "Analisi B", lun10, lun12);
            fail("Doveva lanciare ConflittoPrenotazioneException");
        } catch (ConflittoPrenotazioneException e) {
            assertEquals(TipoConflitto.DOCENTE, e.getConflitti().get(0).getTipo());
        }
    }

    @Test
    public void nessunConflittoSeAdiacenti() throws Exception {
        gestore.inserisciSingola(a1, rossi, TipoAttivita.LEZIONE, "Analisi", lun10, lun12);
        gestore.inserisciSingola(a1, rossi, TipoAttivita.LEZIONE, "Analisi", lun12, lun14);
        assertEquals(2, gestore.elencoOrdinato().size());
    }

    @Test(expected = DatiPrenotazioneNonValidiException.class)
    public void fineprimaDellInizioRifiutata() throws Exception {
        gestore.inserisciSingola(a1, rossi, TipoAttivita.LEZIONE, "Analisi", lun12, lun10);
    }

    @Test
    public void ricorrenteCreaUnaPrenotazionePerSettimana() throws Exception {
        // dal 12/1 al 2/2 compreso: 12, 19, 26 gennaio e 2 febbraio = 4
        List<Prenotazione> serie = gestore.inserisciRicorrente(a1, rossi, TipoAttivita.LEZIONE,
                "Analisi", lun10, lun12, LocalDate.of(2026, 2, 2));
        assertEquals(4, serie.size());
        assertEquals(lun10.plusWeeks(3), serie.get(3).getInizio());
        assertTrue(serie.get(0).isRicorrente());
        String id = serie.get(0).getRicorrenza().getIdSerie();
        assertEquals(4, gestore.getSerie(id).size());
    }

    @Test
    public void ricorrenteConConflittoNonInserisceNulla() throws Exception {
        gestore.inserisciSingola(a1, bianchi, TipoAttivita.ESAME, "Fisica",
                lun10.plusWeeks(2), lun12.plusWeeks(2));
        try {
            gestore.inserisciRicorrente(a1, rossi, TipoAttivita.LEZIONE, "Analisi",
                    lun10, lun12, LocalDate.of(2026, 2, 2));
            fail("Doveva lanciare ConflittoPrenotazioneException");
        } catch (ConflittoPrenotazioneException e) {
            assertEquals(1, gestore.elencoOrdinato().size());
        }
    }

    @Test
    public void auleDisponibiliEscludeAuleOccupate() throws Exception {
        gestore.inserisciSingola(a1, rossi, TipoAttivita.LEZIONE, "Analisi", lun10, lun12);
        List<Aula> libere = gestore.auleDisponibili(lun10, lun12, Arrays.asList(a1, a2));
        assertEquals(1, libere.size());
        assertEquals("A2", libere.get(0).getCodice());
    }

    @Test
    public void elencoOrdinatoPerInizio() throws Exception {
        gestore.inserisciSingola(a1, rossi, TipoAttivita.LEZIONE, "Dopo", lun12, lun14);
        gestore.inserisciSingola(a2, bianchi, TipoAttivita.LEZIONE, "Prima", lun10, lun12);
        List<Prenotazione> elenco = gestore.elencoOrdinato();
        assertEquals("Prima", elenco.get(0).getDenominazione());
        assertEquals("Dopo", elenco.get(1).getDenominazione());
    }

    @Test
    public void filtraPerAulaEDocente() throws Exception {
        gestore.inserisciSingola(a1, rossi, TipoAttivita.LEZIONE, "X", lun10, lun12);
        gestore.inserisciSingola(a2, bianchi, TipoAttivita.LEZIONE, "Y", lun10, lun12);
        assertEquals(1, gestore.filtra(a1, null).size());
        assertEquals(1, gestore.filtra(null, bianchi).size());
        assertEquals(0, gestore.filtra(a1, bianchi).size());
        assertEquals(2, gestore.filtra(null, null).size());
    }

    @Test
    public void cancellaSingola() throws Exception {
        Prenotazione p = gestore.inserisciSingola(a1, rossi, TipoAttivita.LEZIONE, "Analisi", lun10, lun12);
        gestore.cancella(p);
        assertTrue(gestore.elencoOrdinato().isEmpty());
    }

    @Test
    public void cancellaSoloLeFutureDellaSerie() throws Exception {
        List<Prenotazione> serie = gestore.inserisciRicorrente(a1, rossi, TipoAttivita.LEZIONE,
                "Analisi", lun10, lun12, LocalDate.of(2026, 2, 2));
        String id = serie.get(0).getRicorrenza().getIdSerie();
        LocalDateTime da = lun10.plusWeeks(2); // dalla terza occorrenza in poi
        assertEquals(2, gestore.contaFutureSerie(id, da));
        assertEquals(2, gestore.cancellaFutureSerie(id, da));
        assertEquals(2, gestore.getSerie(id).size());
    }

    @Test
    public void haPrenotazioniPerAulaEDocente() throws Exception {
        assertFalse(gestore.haPrenotazioni("A1"));
        assertFalse(gestore.haPrenotazioniDocente("rossi@unisa.it"));
        gestore.inserisciSingola(a1, rossi, TipoAttivita.LEZIONE, "Analisi", lun10, lun12);
        assertTrue(gestore.haPrenotazioni("A1"));
        assertTrue(gestore.haPrenotazioniDocente("rossi@unisa.it"));
        assertFalse(gestore.haPrenotazioni("A2"));
    }

    @Test
    public void ripristinaAggiungeLePrenotazioni() throws Exception {
        Prenotazione p = new Prenotazione("P1", a1, rossi, TipoAttivita.LEZIONE, "Analisi", lun10, lun12, null);
        gestore.ripristina(Arrays.asList(p));
        assertEquals(1, gestore.elencoOrdinato().size());
        assertTrue(gestore.haPrenotazioni("A1"));
    }
}