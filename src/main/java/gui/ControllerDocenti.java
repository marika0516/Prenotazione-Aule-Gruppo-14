/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import it.gruppo14.ContestoApplicazione;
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
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief Inserisce un nuovo docente con i dati del modulo e salva (FI3.1-FI3.3).
     *
     * Usa GestoreDocenti.inserisci(Docente).
     */
    
    void inserisci(){
        throw new UnsupportedOperationException("Da implementare");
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
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief Chiede conferma e cancella il docente selezionato, poi salva (FI3.8-FI3.10).
     *
     * Usa Notificatore.chiediConferma e GestoreDocenti.cancella(email).
     */
    
    void cancella(){
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief Svuota il modulo senza modificare l'archivio.
     */
    
    void annulla(){
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief Mostra i docenti il cui cognome contiene il testo cercato (IU2.6).
     *
     * Usa GestoreDocenti.cercaPerCognome(cognome).
     */
    
    void cercaPerCognome(){
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief Mostra il docente con l'e-mail cercata (IU2.7).
     *
     * Usa GestoreDocenti.getDocente(email); se restituisce null la tabella
     * viene svuotata e l'utente viene informato che il docente non esiste.
     */
    
    void cercaPerEmail(){
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief Ricarica la tabella con l'elenco completo dei docenti, ordinato per cognome e nome (FI4.1).
     *
     * Usa GestoreDocenti.elenco().
     */
    
    void aggiornaElenco() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
