/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import it.gruppo14.ContestoApplicazione;
import java.util.Collections;
import model.docenti.DatiDocenteNonValidiException;
import model.docenti.Docente;
import model.docenti.DocenteConPrenotazioniException;
import model.docenti.DocenteNonTrovatoException;
import model.docenti.EmailDuplicataException;
import persistenza.ArchivioException;
/**
 * @brief Collega PannelloDocenti al GestoreDocenti (BF3, BF4).
 *
 * Per ogni azione: legge i campi dalla vista, chiama il GestoreDocenti,
 * salva tramite il contesto e aggiorna la vista. Non contiene regole di
 * dominio: unicita' dell'e-mail, validita' dei dati e blocco della
 * cancellazione con prenotazioni restano nel GestoreDocenti.
 *
 *   Gestione degli errori segnalati dal model:
 * - DatiDocenteNonValidiException (FI3.2): Notificatore.datiNonValidi
 * - EmailDuplicataException (FI3.3, FI3.5): Notificatore.errore
 * - DocenteNonTrovatoException: Notificatore.errore
 * - DocenteConPrenotazioniException (FI3.9): Notificatore.errore
 * - ArchivioException (salvataggio fallito): Notificatore.errore, e
 *   l'operazione non viene dichiarata completata
 */

public class ControllerDocenti {
    /** @brief La scheda dei docenti. */
    private final PannelloDocenti vista;
    /** @brief Gestori e archivio.*/
    private final ContestoApplicazione contesto;
    /** @brief Per i messaggi all'utente. */
    private final Notificatore notificatore;
    
    /**
     * @brief Crea il controller.
     * @param vista        il pannello dei docenti
     * @param contesto     gestori e archivio
     * @param notificatore per i messaggi all'utente
     */
    
    public ControllerDocenti(PannelloDocenti vista, ContestoApplicazione contesto, Notificatore notificatore){
        this.vista = vista;
        this.contesto = contesto;
        this.notificatore = notificatore;
    }
    
    /**
    * @brief Collega i pulsanti della vista ai metodi del controller e mostra l'elenco iniziale.
    */
    
    public void inizializza(){
        vista.aggiungiAscoltatoreInserisci(this::inserisci);
        vista.aggiungiAscoltatoreModifica(this::modifica);
        vista.aggiungiAscoltatoreCancella(this::cancella);
        vista.aggiungiAscoltatoreAnnulla(this::annulla);
        vista.aggiungiAscoltatoreCercaCognome(this::cercaPerCognome);
        vista.aggiungiAscoltatoreCercaEmail(this::cercaPerEmail);
        vista.aggiungiAscoltatoreSelezione(() -> vista.getDocenteSelezionato().ifPresent(vista::riempiModulo));
        aggiornaElenco();
    }
    
    /**
     * @brief Inserisce un nuovo docente con i dati del modulo e salva (FI3.1-FI3.3).
     *
     * Usa GestoreDocenti.inserisci(Docente).
     */
    
    void inserisci(){
        try {
            Docente d = new Docente(vista.getEmail(), vista.getNome(), vista.getCognome());
            contesto.getGestoreDocenti().inserisci(d);
            contesto.salva();
            notificatore.conferma("Docente " + d.getCognome() + " " + d.getNome() + " inserito");
            vista.svuotaModulo();
            aggiornaElenco();
        } catch (DatiDocenteNonValidiException e) {
            notificatore.datiNonValidi(e.getMessage());
        } catch (EmailDuplicataException | ArchivioException e) {
            notificatore.errore(e.getMessage());
        }
    }
    
    /**
     * @brief Modifica il docente selezionato con i dati del modulo e salva (FI3.4-FI3.7).
     *
     * Se l'e-mail nel modulo e' diversa da quella del docente selezionato,
     * chiama per prima
     * GestoreDocenti.modificaEmail(vecchia, nuova); poi chiama
     * GestoreDocenti.modifica(email, nome, cognome) con l'e-mail aggiornata.
     */
    
    void modifica(){
        if (!vista.getDocenteSelezionato().isPresent()) {
            notificatore.datiNonValidi("Seleziona prima un docente dalla tabella");
            return;
        }
        String vecchia = vista.getDocenteSelezionato().get().getEmail();
        String nuova = vista.getEmail() == null ? "" : vista.getEmail().trim();
        try {
            new Docente(nuova, vista.getNome(), vista.getCognome());
            if (!nuova.equals(vecchia)) {
                contesto.getGestoreDocenti().modificaEmail(vecchia, nuova);
            }
            contesto.getGestoreDocenti().modifica(nuova, vista.getNome(), vista.getCognome());
            contesto.salva();
            notificatore.conferma("Docente modificato");
            vista.svuotaModulo();
            aggiornaElenco();
        } catch (DatiDocenteNonValidiException e) {
            notificatore.datiNonValidi(e.getMessage());
        } catch (EmailDuplicataException | DocenteNonTrovatoException | ArchivioException e) {
            notificatore.errore(e.getMessage());
        }
    }
    
    /**
     * @brief Chiede conferma e cancella il docente selezionato, poi salva (FI3.8-FI3.10).
     *
     * Usa Notificatore.chiediConferma e GestoreDocenti.cancella(email).
     */
    
    void cancella(){
        if (!vista.getDocenteSelezionato().isPresent()) {
            notificatore.datiNonValidi("Seleziona prima un docente dalla tabella");
            return;
        }
        Docente d = vista.getDocenteSelezionato().get();
        if (!notificatore.chiediConferma("Vuoi cancellare il docente " + d.getCognome() + " " + d.getNome() + "?")) {
            return;
        }
        try {
            contesto.getGestoreDocenti().cancella(d.getEmail());
            contesto.salva();
            notificatore.conferma("Docente cancellato");
            vista.svuotaModulo();
            aggiornaElenco();
        } catch (DocenteNonTrovatoException | DocenteConPrenotazioniException | ArchivioException e) {
            notificatore.errore(e.getMessage());
        }
    }
    
    /**
     * @brief Svuota il modulo senza modificare l'archivio.
     */
    
    void annulla(){
        vista.svuotaModulo();
    }
    
    /**
     * @brief Mostra i docenti il cui cognome contiene il testo cercato (IU2.6).
     *
     * Usa GestoreDocenti.cercaPerCognome(cognome).
     */
    
    void cercaPerCognome(){
        String testo = vista.getRicercaCognome() == null ? "" : vista.getRicercaCognome().trim();
        if (testo.isEmpty()) {
            aggiornaElenco();
            return;
        }
        vista.mostraDocenti(contesto.getGestoreDocenti().cercaPerCognome(testo));
    }
    
    /**
     * @brief Mostra il docente con l'e-mail cercata (IU2.7).
     *
     * Usa GestoreDocenti.getDocente(email); se restituisce null la tabella
     * viene svuotata e l'utente viene informato che il docente non esiste.
     */
    
    void cercaPerEmail(){
        String email = vista.getRicercaEmail() == null ? "" : vista.getRicercaEmail().trim();
        Docente d = contesto.getGestoreDocenti().getDocente(email);
        if (d == null) {
            vista.mostraDocenti(Collections.emptyList());
            notificatore.errore("Nessun docente con e-mail " + email);
        } else {
            vista.mostraDocenti(Collections.singletonList(d));
        }
    }
    
    /**
     * @brief Ricarica la tabella con l'elenco completo dei docenti, ordinato per cognome e nome (FI4.1).
     *
     * Usa GestoreDocenti.elenco().
     */
    
    void aggiornaElenco() {
        vista.mostraDocenti(contesto.getGestoreDocenti().elenco());
    }
}
