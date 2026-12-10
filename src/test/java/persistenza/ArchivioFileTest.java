/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package persistenza;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import model.aule.Aula;
import model.docenti.Docente;
import model.prenotazioni.Prenotazione;
import model.prenotazioni.Ricorrenza;
import model.prenotazioni.TipoAttivita;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import static org.junit.Assert.*;

public class ArchivioFileTest {

    @Rule
    public TemporaryFolder cartellaTemporanea = new TemporaryFolder();

    private Path cartella;
    private ArchivioFile archivio;
    private Aula aula;
    private Docente docente;

    @Before
    public void setUp() throws Exception {
        cartella = cartellaTemporanea.getRoot().toPath();
        archivio = new ArchivioFile(cartella);
        aula = new Aula("A1", "Aula Magna", "Edificio E", 0, 120);
        docente = new Docente("mario.rossi@unisa.it", "Mario", "Rossi");
    }

    @Test
    public void campiDiAula() {
        assertEquals(Arrays.asList("A1", "Aula Magna", "Edificio E", "0", "120"),
                archivio.campiDi(aula));
    }

    @Test
    public void campiDiDocente() {
        assertEquals(Arrays.asList("mario.rossi@unisa.it", "Mario", "Rossi"),
                archivio.campiDi(docente));
    }

    @Test
    public void campiDiPrenotazioneSingolaHaColonneSerieVuote() throws Exception {
        Prenotazione p = new Prenotazione("P1", aula, docente, TipoAttivita.LEZIONE, "Analisi 1",
                LocalDateTime.of(2026, 12, 14, 9, 0), LocalDateTime.of(2026, 12, 14, 11, 30), null);
        assertEquals(Arrays.asList("P1", "A1", "mario.rossi@unisa.it", "LEZIONE", "Analisi 1",
                "2026-12-14", "09:00", "2026-12-14", "11:30", "", "", ""),
                archivio.campiDi(p));
    }

    @Test
    public void campiDiPrenotazioneRicorrenteHaDatiSerie() throws Exception {
        Ricorrenza serie = new Ricorrenza("S1", LocalDate.of(2026, 12, 14), LocalDate.of(2027, 1, 25));
        Prenotazione p = new Prenotazione("P2", aula, docente, TipoAttivita.ESAME, "Fisica",
                LocalDateTime.of(2026, 12, 14, 14, 0), LocalDateTime.of(2026, 12, 14, 16, 0), serie);
        List<String> campi = archivio.campiDi(p);
        assertEquals(ArchivioFile.INTESTAZIONE_PRENOTAZIONI.size(), campi.size());
        assertEquals(Arrays.asList("S1", "2026-12-14", "2027-01-25"), campi.subList(9, 12));
    }

    @Test
    public void scriviAtomicoCreaIlFileConLeRighe() throws Exception {
        List<String> righe = Arrays.asList("codice;nome", "A1;Aula Magna");
        archivio.scriviAtomico("prova.csv", righe);
        assertEquals(righe, Files.readAllLines(cartella.resolve("prova.csv"), StandardCharsets.UTF_8));
    }

    @Test
    public void scriviAtomicoSovrascriveENonLasciaIlTemporaneo() throws Exception {
        archivio.scriviAtomico("prova.csv", Arrays.asList("vecchio"));
        archivio.scriviAtomico("prova.csv", Arrays.asList("nuovo"));
        assertEquals(Arrays.asList("nuovo"), Files.readAllLines(cartella.resolve("prova.csv"), StandardCharsets.UTF_8));
        assertFalse(Files.exists(cartella.resolve("prova.csv.tmp")));
    }

    @Test
    public void scriviAtomicoCreaLaCartellaSeNonEsiste() throws Exception {
        ArchivioFile archivioInSottocartella = new ArchivioFile(cartella.resolve("dati"));
        archivioInSottocartella.scriviAtomico("prova.csv", Arrays.asList("riga"));
        assertTrue(Files.exists(cartella.resolve("dati").resolve("prova.csv")));
    }

    @Test(expected = ArchivioException.class)
    public void scriviAtomicoFallisceSeLaCartellaEUnFile() throws Exception {
        File file = cartellaTemporanea.newFile("non-una-cartella");
        new ArchivioFile(file.toPath()).scriviAtomico("prova.csv", Arrays.asList("riga"));
    }

    @Test
    public void caricaSenzaFileRestituisceArchivioVuoto() throws Exception {
        DatiArchivio dati = archivio.carica();
        assertTrue(dati.getAule().isEmpty());
        assertTrue(dati.getDocenti().isEmpty());
        assertTrue(dati.getPrenotazioni().isEmpty());
    }

    @Test(expected = ArchivioException.class)
    public void caricaConArchivioIncompletoLanciaEccezione() throws Exception {
        archivio.scriviAtomico(ArchivioFile.FILE_AULE, Arrays.asList("codice;nome;edificio;piano;capienza"));
        archivio.carica();
    }

    @Test
    public void salvaPoiCaricaRestituisceGliStessiDati() throws Exception {
        Aula aula2 = new Aula("B2", "Laboratorio; piano terra", "Edificio F", 1, 30);
        Docente docente2 = new Docente("anna.bianchi@unisa.it", "Anna", "Bianchi");
        Ricorrenza serie = new Ricorrenza("S1", LocalDate.of(2026, 12, 14), LocalDate.of(2026, 12, 21));
        Prenotazione singola = new Prenotazione("P1", aula, docente, TipoAttivita.SEMINARIO,
                "Seminario \"Java\"", LocalDateTime.of(2026, 12, 15, 9, 0), LocalDateTime.of(2026, 12, 15, 10, 0), null);
        Prenotazione occorrenza1 = new Prenotazione("P2", aula2, docente2, TipoAttivita.LEZIONE, "Fisica",
                LocalDateTime.of(2026, 12, 14, 14, 0), LocalDateTime.of(2026, 12, 14, 16, 0), serie);
        Prenotazione occorrenza2 = new Prenotazione("P3", aula2, docente2, TipoAttivita.LEZIONE, "Fisica",
                LocalDateTime.of(2026, 12, 21, 14, 0), LocalDateTime.of(2026, 12, 21, 16, 0), serie);

        archivio.salva(new DatiArchivio(Arrays.asList(aula, aula2), Arrays.asList(docente, docente2),
                Arrays.asList(singola, occorrenza1, occorrenza2)));
        DatiArchivio letti = archivio.carica();

        assertEquals(2, letti.getAule().size());
        assertEquals(archivio.campiDi(aula2), archivio.campiDi(letti.getAule().get(1)));
        assertEquals(2, letti.getDocenti().size());
        assertEquals(archivio.campiDi(docente2), archivio.campiDi(letti.getDocenti().get(1)));
        assertEquals(3, letti.getPrenotazioni().size());
        for (int i = 0; i < 3; i++) {
            Prenotazione originale = Arrays.asList(singola, occorrenza1, occorrenza2).get(i);
            assertEquals(archivio.campiDi(originale), archivio.campiDi(letti.getPrenotazioni().get(i)));
        }
    }

    @Test
    public void caricaCollegaLePrenotazioniAgliStessiOggetti() throws Exception {
        Ricorrenza serie = new Ricorrenza("S1", LocalDate.of(2026, 12, 14), LocalDate.of(2026, 12, 21));
        Prenotazione p1 = new Prenotazione("P1", aula, docente, TipoAttivita.LEZIONE, "Fisica",
                LocalDateTime.of(2026, 12, 14, 14, 0), LocalDateTime.of(2026, 12, 14, 16, 0), serie);
        Prenotazione p2 = new Prenotazione("P2", aula, docente, TipoAttivita.LEZIONE, "Fisica",
                LocalDateTime.of(2026, 12, 21, 14, 0), LocalDateTime.of(2026, 12, 21, 16, 0), serie);
        archivio.salva(new DatiArchivio(Arrays.asList(aula), Arrays.asList(docente), Arrays.asList(p1, p2)));

        DatiArchivio letti = archivio.carica();
        Prenotazione letta1 = letti.getPrenotazioni().get(0);
        Prenotazione letta2 = letti.getPrenotazioni().get(1);
        assertSame(letti.getAule().get(0), letta1.getAula());
        assertSame(letti.getDocenti().get(0), letta1.getDocente());
        assertSame(letta1.getRicorrenza(), letta2.getRicorrenza());
    }

    @Test(expected = ArchivioException.class)
    public void caricaConAulaInesistenteLanciaEccezione() throws Exception {
        scriviArchivio(Arrays.asList("A1;Aula Magna;Edificio E;0;120"),
                Arrays.asList("mario.rossi@unisa.it;Mario;Rossi"),
                Arrays.asList("P1;ZZ;mario.rossi@unisa.it;LEZIONE;Analisi;2026-12-14;09:00;2026-12-14;11:00;;;"));
        archivio.carica();
    }

    @Test(expected = ArchivioException.class)
    public void caricaConDocenteInesistenteLanciaEccezione() throws Exception {
        scriviArchivio(Arrays.asList("A1;Aula Magna;Edificio E;0;120"),
                Arrays.asList("mario.rossi@unisa.it;Mario;Rossi"),
                Arrays.asList("P1;A1;nessuno@unisa.it;LEZIONE;Analisi;2026-12-14;09:00;2026-12-14;11:00;;;"));
        archivio.carica();
    }

    @Test(expected = ArchivioException.class)
    public void caricaConCapienzaNonNumericaLanciaEccezione() throws Exception {
        scriviArchivio(Arrays.asList("A1;Aula Magna;Edificio E;0;tanti"),
                Arrays.<String>asList(), Arrays.<String>asList());
        archivio.carica();
    }

    @Test(expected = ArchivioException.class)
    public void caricaConColonneMancantiLanciaEccezione() throws Exception {
        scriviArchivio(Arrays.<String>asList(), Arrays.asList("mario.rossi@unisa.it;Mario"),
                Arrays.<String>asList());
        archivio.carica();
    }

    @Test(expected = ArchivioException.class)
    public void caricaConDataNonValidaLanciaEccezione() throws Exception {
        scriviArchivio(Arrays.asList("A1;Aula Magna;Edificio E;0;120"),
                Arrays.asList("mario.rossi@unisa.it;Mario;Rossi"),
                Arrays.asList("P1;A1;mario.rossi@unisa.it;LEZIONE;Analisi;14/12/2026;09:00;2026-12-14;11:00;;;"));
        archivio.carica();
    }

    @Test(expected = ArchivioException.class)
    public void caricaConTipoAttivitaSconosciutoLanciaEccezione() throws Exception {
        scriviArchivio(Arrays.asList("A1;Aula Magna;Edificio E;0;120"),
                Arrays.asList("mario.rossi@unisa.it;Mario;Rossi"),
                Arrays.asList("P1;A1;mario.rossi@unisa.it;GITA;Analisi;2026-12-14;09:00;2026-12-14;11:00;;;"));
        archivio.carica();
    }

    @Test
    public void caricaIgnoraLeRigheVuote() throws Exception {
        scriviArchivio(Arrays.asList("A1;Aula Magna;Edificio E;0;120", ""),
                Arrays.<String>asList(), Arrays.<String>asList());
        assertEquals(1, archivio.carica().getAule().size());
    }

    @Test
    public void salvaPoiCaricaConservaGliACapoNeiCampi() throws Exception {
        Aula conACapo = new Aula("B2", "Laboratorio\n\n\"Reti\"; piano terra", "Edificio F", 1, 30);
        archivio.salva(new DatiArchivio(Arrays.asList(conACapo, aula),
                new ArrayList<Docente>(), new ArrayList<Prenotazione>()));

        List<Aula> lette = archivio.carica().getAule();

        assertEquals(2, lette.size());
        assertEquals(archivio.campiDi(conACapo), archivio.campiDi(lette.get(0)));
        assertEquals(archivio.campiDi(aula), archivio.campiDi(lette.get(1)));
    }

    @Test
    public void messaggioArchivioIncompletoELeggibile() throws Exception {
        archivio.scriviAtomico(ArchivioFile.FILE_AULE, Arrays.asList("codice;nome;edificio;piano;capienza"));
        try {
            archivio.carica();
            fail("Doveva lanciare ArchivioException");
        } catch (ArchivioException e) {
            assertEquals("Archivio incompleto nella cartella " + cartella
                    + ": servono aule.csv, docenti.csv e prenotazioni.csv", e.getMessage());
        }
    }
    
    /** Scrive i tre file dell'archivio con le righe di dati indicate, ciascuno con la sua intestazione. */
    private void scriviArchivio(List<String> aule, List<String> docenti, List<String> prenotazioni) throws Exception {
        archivio.scriviAtomico(ArchivioFile.FILE_AULE, conIntestazione(ArchivioFile.INTESTAZIONE_AULE, aule));
        archivio.scriviAtomico(ArchivioFile.FILE_DOCENTI, conIntestazione(ArchivioFile.INTESTAZIONE_DOCENTI, docenti));
        archivio.scriviAtomico(ArchivioFile.FILE_PRENOTAZIONI,
                conIntestazione(ArchivioFile.INTESTAZIONE_PRENOTAZIONI, prenotazioni));
    }

    private static List<String> conIntestazione(List<String> intestazione, List<String> righe) {
        List<String> tutte = new ArrayList<>();
        tutte.add(FormatoCsv.unisci(intestazione));
        tutte.addAll(righe);
        return tutte;
    }
}