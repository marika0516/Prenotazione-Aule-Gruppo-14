package it.gruppo14;

import java.time.LocalDateTime;
import java.util.Arrays;
import model.aule.Aula;
import model.aule.AulaConPrenotazioniException;
import model.aule.GestoreAule;
import model.docenti.Docente;
import model.docenti.DocenteConPrenotazioniException;
import model.docenti.GestoreDocenti;
import model.prenotazioni.GestorePrenotazioni;
import model.prenotazioni.Prenotazione;
import model.prenotazioni.TipoAttivita;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import persistenza.Archivio;
import persistenza.ArchivioException;
import persistenza.ArchivioFile;
import persistenza.DatiArchivio;
import static org.junit.Assert.*;

public class ContestoApplicazioneTest {

    @Rule
    public TemporaryFolder cartellaTemporanea = new TemporaryFolder();

    private ArchivioFinto archivio;
    private Aula aula;
    private Docente docente;
    private Prenotazione prenotazione;

    @Before
    public void setUp() throws Exception {
        archivio = new ArchivioFinto();
        aula = new Aula("A1", "Aula Magna", "Edificio E", 0, 120);
        docente = new Docente("mario.rossi@unisa.it", "Mario", "Rossi");
        prenotazione = new Prenotazione("P1", aula, docente, TipoAttivita.LEZIONE, "Analisi",
                LocalDateTime.of(2026, 12, 14, 9, 0), LocalDateTime.of(2026, 12, 14, 11, 0), null);
    }

    @Test
    public void istantaneaRaccoglieIDatiDeiTreGestori() throws Exception {
        ContestoApplicazione contesto = contestoConDati();

        DatiArchivio dati = contesto.istantanea();

        assertEquals(Arrays.asList(aula), dati.getAule());
        assertEquals(Arrays.asList(docente), dati.getDocenti());
        assertEquals(Arrays.asList(prenotazione), dati.getPrenotazioni());
    }

    @Test
    public void salvaScriveLIstantaneaNellArchivio() throws Exception {
        ContestoApplicazione contesto = contestoConDati();

        contesto.salva();

        assertEquals(Arrays.asList(aula), archivio.dati.getAule());
        assertEquals(Arrays.asList(docente), archivio.dati.getDocenti());
        assertEquals(Arrays.asList(prenotazione), archivio.dati.getPrenotazioni());
        assertFalse(contesto.haModificheNonSalvate());
    }

    @Test
    public void salvaFallitoSegnaLeModificheEPoiLeAzzera() throws Exception {
        ContestoApplicazione contesto = contestoConDati();
        archivio.guasto = true;
        try {
            contesto.salva();
            fail("Doveva lanciare ArchivioException");
        } catch (ArchivioException e) {
            assertTrue(contesto.haModificheNonSalvate());
        }

        archivio.guasto = false;
        contesto.salva();
        assertFalse(contesto.haModificheNonSalvate());
    }

    @Test
    public void avviaConArchivioVuotoCreaGestoriVuoti() throws Exception {
        ContestoApplicazione contesto = ContestoApplicazione.avvia(archivio);

        assertSame(archivio, contesto.getArchivio());
        assertTrue(contesto.getGestoreAule().elenco().isEmpty());
        assertTrue(contesto.getGestoreDocenti().elenco().isEmpty());
        assertTrue(contesto.getGestorePrenotazioni().elencoOrdinato().isEmpty());
        assertFalse(contesto.haModificheNonSalvate());
    }

    @Test
    public void avviaConsegnaIDatiAiGestori() throws Exception {
        archivio.dati = datiDiProva();

        ContestoApplicazione contesto = ContestoApplicazione.avvia(archivio);

        assertSame(aula, contesto.getGestoreAule().getAula("A1"));
        assertSame(docente, contesto.getGestoreDocenti().getDocente("mario.rossi@unisa.it"));
        assertEquals(Arrays.asList(prenotazione), contesto.getGestorePrenotazioni().elencoOrdinato());
    }

    @Test(expected = AulaConPrenotazioniException.class)
    public void avviaCollegaLePrenotazioniAlGestoreAule() throws Exception {
        archivio.dati = datiDiProva();
        ContestoApplicazione.avvia(archivio).getGestoreAule().cancella("A1");
    }

    @Test(expected = DocenteConPrenotazioniException.class)
    public void avviaCollegaLePrenotazioniAlGestoreDocenti() throws Exception {
        archivio.dati = datiDiProva();
        ContestoApplicazione.avvia(archivio).getGestoreDocenti().cancella("mario.rossi@unisa.it");
    }

    @Test(expected = ArchivioException.class)
    public void avviaConArchivioIllegibileLanciaEccezione() throws Exception {
        archivio.guasto = true;
        ContestoApplicazione.avvia(archivio);
    }

    @Test
    public void salvaPoiAvviaConArchivioSuFile() throws Exception {
        Archivio suFile = new ArchivioFile(cartellaTemporanea.getRoot().toPath());
        ContestoApplicazione primo = ContestoApplicazione.avvia(suFile);
        primo.getGestoreAule().inserisci(aula);
        primo.getGestoreDocenti().inserisci(docente);
        primo.getGestorePrenotazioni().inserisciSingola(aula, docente, TipoAttivita.ESAME, "Fisica",
                LocalDateTime.of(2026, 12, 15, 9, 0), LocalDateTime.of(2026, 12, 15, 11, 0));
        primo.salva();

        ContestoApplicazione secondo = ContestoApplicazione.avvia(suFile);

        assertEquals(primo.istantanea().getAule(), secondo.istantanea().getAule());
        assertEquals(primo.istantanea().getDocenti(), secondo.istantanea().getDocenti());
        assertEquals(primo.istantanea().getPrenotazioni(), secondo.istantanea().getPrenotazioni());
    }

    private DatiArchivio datiDiProva() {
        return new DatiArchivio(Arrays.asList(aula), Arrays.asList(docente), Arrays.asList(prenotazione));
    }

    /** Crea un contesto con il costruttore, senza passare da avvia(). */
    private ContestoApplicazione contestoConDati() throws Exception {
        GestorePrenotazioni gestorePrenotazioni = new GestorePrenotazioni();
        GestoreAule gestoreAule = new GestoreAule(gestorePrenotazioni);
        GestoreDocenti gestoreDocenti = new GestoreDocenti(gestorePrenotazioni);
        gestoreAule.inserisci(aula);
        gestoreDocenti.inserisci(docente);
        gestorePrenotazioni.ripristina(Arrays.asList(prenotazione));
        return new ContestoApplicazione(archivio, gestoreAule, gestoreDocenti, gestorePrenotazioni);
    }

    /** Archivio in memoria: se guasto e' true simula un errore del disco. */
    private static class ArchivioFinto implements Archivio {

        private DatiArchivio dati = DatiArchivio.vuoto();
        private boolean guasto = false;

        @Override
        public DatiArchivio carica() throws ArchivioException {
            if (guasto) {
                throw new ArchivioException("Lettura fallita");
            }
            return dati;
        }

        @Override
        public void salva(DatiArchivio nuoviDati) throws ArchivioException {
            if (guasto) {
                throw new ArchivioException("Scrittura fallita");
            }
            dati = nuoviDati;
        }
    }
}