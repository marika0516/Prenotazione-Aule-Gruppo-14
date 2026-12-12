package gui;

import it.gruppo14.ContestoApplicazione;
import model.aule.*;
import persistenza.ArchivioException;

/**
 * @brief Collega PannelloAule al GestoreAule (BF1, BF2).
 *
 * Per ogni azione: legge i campi dalla vista, converte piano e capienza in
 * numeri, chiama il GestoreAule, salva tramite il contesto e aggiorna la vista.
 * Non contiene regole di dominio: unicita' del codice, validita' dei dati e
 * blocco della cancellazione con prenotazioni restano nel GestoreAule.
 *
 * Gestione degli errori segnalati dal gestore:
 * - piano o capienza non numerici: Notificatore.datiNonValidi
 * - DatiAulaNonValidiException (dati non validi): Notificatore.datiNonValidi
 * - CodiceAulaDuplicatoException (codice gia' usato, FI1.3): Notificatore.errore
 * - AulaConPrenotazioniException (aula con prenotazioni, FI1.11): Notificatore.errore
 * - AulaNonTrovataException (aula non piu' presente): Notificatore.errore
 * - ArchivioException (salvataggio fallito): Notificatore.errore, e
 *   l'operazione non viene dichiarata completata
 */
public class ControllerAule {

    /**
     * @brief La scheda delle aule.
     */
    private final PannelloAule vista;

    /**
     * @brief Gestori e archivio.
     */
    private final ContestoApplicazione contesto;

    /**
     * @brief Per i messaggi all'utente.
     */
    private final Notificatore notificatore;

    /**
     * @brief Crea il controller.
     * @param vista il pannello delle aule
     * @param contesto gestori e archivio
     * @param notificatore per i messaggi all'utente
     */
    public ControllerAule(PannelloAule vista, ContestoApplicazione contesto, Notificatore notificatore) {
        this.vista = vista;
        this.contesto = contesto;
        this.notificatore = notificatore;
    }

    /**
     * @brief Collega i pulsanti della vista ai metodi del controller e mostra
     * l'elenco iniziale.
     */
    public void inizializza() {
        vista.aggiungiAscoltatoreInserisci(this::inserisci);
        vista.aggiungiAscoltatoreModifica(this::modifica);
        vista.aggiungiAscoltatoreCancella(this::cancella);
        vista.aggiungiAscoltatoreAnnulla(this::annulla);
        vista.aggiungiAscoltatoreCerca(this::cerca);
        vista.aggiungiAscoltatoreSelezione(
                () -> vista.getAulaSelezionata().ifPresent(vista::riempiModulo));
        aggiornaElenco();
    }

    /**
     * @brief Inserisce una nuova aula con i dati del modulo e salva
     * (FI1.1-FI1.3, UC-FI1-1).
     *
     * Usa GestoreAule.inserisci(Aula).
     */
    void inserisci() {
        try {
            int piano = Integer.parseInt(vista.getPiano().trim());
            int capienza = Integer.parseInt(vista.getCapienza().trim());
            Aula aula = new Aula(vista.getCodice(), vista.getNome(), vista.getEdificio(), piano, capienza);
            contesto.getGestoreAule().inserisci(aula);
            contesto.salva();
            notificatore.conferma("Aula " + aula.getCodice() + " inserita");
            vista.svuotaModulo();
            aggiornaElenco();
        } catch (NumberFormatException e) {
            notificatore.datiNonValidi("Piano e capienza devono essere numeri interi");
        } catch (DatiAulaNonValidiException e) {
            notificatore.datiNonValidi(e.getMessage());
        } catch (CodiceAulaDuplicatoException | ArchivioException e) {
            notificatore.errore(e.getMessage());
        }
    }

    /**
     * @brief Modifica l'aula selezionata con i dati del modulo e salva
     * (FI1.4-FI1.9, UC-FI1-4).
     *
     * Usa GestoreAule.modifica(codice, nome, edificio, piano, capienza); il
     * codice non e' modificabile (FI1.9).
     */
    void modifica() {
        if (!vista.getAulaSelezionata().isPresent()) {
            notificatore.errore("Seleziona prima un'aula dalla tabella");
            return;
        }
        String codice = vista.getAulaSelezionata().get().getCodice();
        try {
            int piano = Integer.parseInt(vista.getPiano().trim());
            int capienza = Integer.parseInt(vista.getCapienza().trim());
            contesto.getGestoreAule().modifica(codice, vista.getNome(), vista.getEdificio(), piano, capienza);
            contesto.salva();
            notificatore.conferma("Aula " + codice + " modificata");
            vista.svuotaModulo();
            aggiornaElenco();
        } catch (NumberFormatException e) {
            notificatore.datiNonValidi("Piano e capienza devono essere numeri interi");
        } catch (DatiAulaNonValidiException e) {
            notificatore.datiNonValidi(e.getMessage());
        } catch (AulaNonTrovataException | ArchivioException e) {
            notificatore.errore(e.getMessage());
        }
    }

    /**
     * @brief Chiede conferma e cancella l'aula selezionata, poi salva
     * (FI1.10-FI1.12, UC-FI1-10).
     *
     * Usa Notificatore.chiediConferma e GestoreAule.cancella(codice).
     */
    void cancella() {
        if (!vista.getAulaSelezionata().isPresent()) {
            notificatore.errore("Seleziona prima un'aula dalla tabella");
            return;
        }
        String codice = vista.getAulaSelezionata().get().getCodice();
        if (!notificatore.chiediConferma("Vuoi cancellare l'aula " + codice + "?")) {
            return; // l'utente ha annullato (FI1.14)
        }
        try {
            contesto.getGestoreAule().cancella(codice);
            contesto.salva();
            notificatore.conferma("Aula " + codice + " cancellata");
            vista.svuotaModulo();
            aggiornaElenco();
        } catch (AulaNonTrovataException | AulaConPrenotazioniException | ArchivioException e) {
            notificatore.errore(e.getMessage());
        }
    }

    /**
     * @brief Svuota il modulo senza modificare l'archivio (FI1.13, FI1.15).
     */
    void annulla() {
        vista.svuotaModulo();
    }

    /**
     * @brief Cerca le aule combinando i criteri compilati (FI2.2-FI2.6).
     *
     * Usa GestoreAule.cerca(nome, codice, capienzaMin); i criteri non compilati
     * vengono passati come null. Una capienza non numerica e' segnalata come
     * dato non valido.
     */
    void cerca() {
        String nome = vuotoANull(vista.getRicercaNome());
        String codice = vuotoANull(vista.getRicercaCodice());
        String testoCapienza = vuotoANull(vista.getRicercaCapienza());
        Integer capienzaMin = null;
        if (testoCapienza != null) {
            try {
                capienzaMin = Integer.parseInt(testoCapienza);
            } catch (NumberFormatException e) {
                notificatore.datiNonValidi("La capienza minima deve essere un numero intero");
                return;
            }
        }
        vista.mostraAule(contesto.getGestoreAule().cerca(nome, codice, capienzaMin));
    }

    /**
     * @brief Ricarica la tabella con l'elenco completo delle aule (FI2.1).
     *
     * Usa GestoreAule.elenco().
     */
    void aggiornaElenco() {
        vista.mostraAule(contesto.getGestoreAule().elenco());
    }

    /**
     * @brief Trasforma un testo vuoto o fatto solo di spazi in null (criterio
     * non compilato).
     * @param s il testo letto dal campo di ricerca
     * @return il testo senza spazi iniziali e finali, o null se e' vuoto
     */
    private String vuotoANull(String s) {
        return (s == null || s.trim().isEmpty()) ? null : s.trim();
    }
}
