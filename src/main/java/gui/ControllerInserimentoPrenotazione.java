/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import it.gruppo14.ContestoApplicazione;
/**
 *
 * @author mcava
 */

/**
 * @brief Collega PannelloNuovaPrenotazione e PannelloDisponibilita al GestorePrenotazioni (BF5, BF6, BF7).
 *
 * Legge i campi dalle viste, converte date (aaaa-mm-gg) e orari (hh:mm) in
 * LocalDate e LocalDateTime, chiama il GestorePrenotazioni, salva tramite
 * il contesto e aggiorna le viste. Non contiene regole di dominio: il
 * controllo delle sovrapposizioni e la generazione della serie settimanale
 * restano nel GestorePrenotazioni.
 *
 * Gestione degli errori:
 * - data o ora in formato errato: Notificatore.datiNonValidi
 * - DatiPrenotazioneNonValidiException (campi mancanti, fine non successiva
 *   all'inizio, date di ricorrenza errate): Notificatore.datiNonValidi
 * - ConflittoPrenotazioneException (sovrapposizione con la stessa aula o lo
 *   stesso docente, FI6.15, FI7.9): Notificatore.sovrapposizione, indicando
 *   le prenotazioni in conflitto ottenute con getConflitti()
 * - ArchivioException (salvataggio fallito): Notificatore.errore, e
 *   l'operazione non viene dichiarata completata
 */
public class ControllerInserimentoPrenotazione {
    
    /** @brief La scheda di inserimento di una prenotazione. */
    private final PannelloNuovaPrenotazione vistaInserimento;
    /** @brief Per i messaggi all'utente. */
    private final Notificatore notificatore;
    /** @brief Gestori e archivio. */
    private final ContestoApplicazione contesto;
    /** @brief La scheda di ricerca delle aule disponibili. */
    private final PannelloDisponibilita vistaDisponibilita;
    
     /**
     * @brief Crea il controller.
     * @param vistaInserimento   il pannello di inserimento della prenotazione
     * @param vistaDisponibilita il pannello di ricerca delle aule disponibili
     * @param contesto           gestori e archivio
     * @param notificatore       per i messaggi all'utente
     */
    public ControllerInserimentoPrenotazione(PannelloNuovaPrenotazione vistaInserimento, PannelloDisponibilita vistaDisponibilita, ContestoApplicazione contesto, Notificatore notificatore){
        this.vistaInserimento = vistaInserimento;
        this.vistaDisponibilita = vistaDisponibilita;
        this.contesto = contesto;
        this.notificatore = notificatore;
    }
    
    /**
     * @brief Collega i pulsanti delle due viste ai metodi del controller e carica aule e docenti nei menu.
     */
    public void inizializza(){
        throw new UnsupportedOperationException("da implementare");
    }
    
    /**
     * @brief Aggiorna i menu a tendina di aula e docente con i dati attuali.
     *
     * Va richiamato quando si apre la scheda, perche' nel frattempo aule e
     * docenti potrebbero essere stati inseriti o cancellati. Usa
     * GestoreAule.elenco() e GestoreDocenti.elenco().
     */
    public void aggiornaScelte(){
        throw new UnsupportedOperationException("da implementare");
    }
    
    /**
     * @brief Cerca le aule libere nella data e nella fascia oraria indicate (FI5.1-FI5.7, UC-FI5).
     *
     * Usa GestorePrenotazioni.auleDisponibili(inizio, fine, aule). Se non ci
     * sono aule libere chiama PannelloDisponibilita.mostraNessunRisultato() (IU3.5).
     */
    void cercaDisponibili(){
        throw new UnsupportedOperationException("da implementare");
    }
    
    /**
     * @brief Svuota la ricerca delle aule disponibili (UC-FI5-7).
     */
    void annullaRicerca(){
        throw new UnsupportedOperationException("da modificare");
    }
    
    /**
     * @brief Inserisce la prenotazione con i dati del modulo e salva.
     *
     * Se la casella "ricorrente" non e' selezionata usa
     * GestorePrenotazioni.inserisciSingola(...) (FI6); altrimenti usa
     * GestorePrenotazioni.inserisciRicorrente(...) (FI7), passando come
     * dataTermine la data di fine della ricorrenza. Una serie viene inserita
     * solo se nessuna occorrenza si sovrappone ad altre prenotazioni.
     */
    void conferma(){
        throw new UnsupportedOperationException("da implementare");
    }
    
      /**
     * @brief Svuota il modulo senza inserire nulla (UC-FI6-19, UC-FI7-12).
     */
    void annullaInserimento(){
        throw new UnsupportedOperationException("da implementare");
    }
    
     /**
     * @brief Abilita o disabilita i campi della ricorrenza secondo la casella "ricorrente" (IU4.8-IU4.10).
     */
    void cambiaRicorrente(){
        throw new UnsupportedOperationException("da implementare");
    }
    
    
    
    
}
