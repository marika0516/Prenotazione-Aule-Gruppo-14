/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;
import applicazione.ContestoApplicazione;
/**
 * @brief Collega PannelloAule al GestoreAule (BF1, BF2).
 *
 * Per ogni azione: legge i campi dalla vista, converte piano e capienza in
 * numeri, chiama il GestoreAule, salva tramite il contesto e aggiorna la
 * vista. Non contiene regole di dominio: unicita' del codice, validita' dei
 * dati e blocco della cancellazione con prenotazioni restano nel GestoreAule.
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
    /**@brief La scheda delle aule. */
    private final PannelloAule vista;
    /** @brief Gestori e archivio. */
    private final ContestoApplicazione contesto;
    /** @brief Per i messaggi all'utente. */
    private final Notificatore notificatore;
    
    /**
     *  @brief Crea il controller.
     * @param vista    il pannello delle aule
     * @param contesto  gestori e archivio
     * @param notificatore per i messaggi all'utente
     */
    public ControllerAule(PannelloAule vista, ContestoApplicazione contesto, Notificatore notificatore){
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
     * @brief Inserisce una nuova aula con i dati del modulo e salva (FI1.1-FI1.3, UC-FI1-1).
     * 
     * Usa GestoreAule.inserisci(Aula).
     */
    
    void inserisci(){
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief Modifica l'aula selezionata con i dati del modulo e salva (FI1.4-1.9, UC-FI1-4).
     * 
     * Usa GestoreAule.modifica(codice, nome, edificio, piano, capienza);
     * il codice non è modificabile (FI1.9).
     */
    
    void modifica(){
        throw new UnsupportedOperationException("Da implementare");
    }
    /**
     * @brief Chiede conferma e cancella l'aula selezionata, poi salva (FI1.10-FI1.12, UC-FI1-10).
     *
     * Usa Notificatore.chiediConferma e GestoreAule.cancella(codice).
     */
    
    void cancella(){
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief Svuota il modulo senza modificare l'archivio (FI1.13, FI1.15).
     */
    
    void annulla(){
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief Cerca le aule combinando i criteri compilati (FI2.2-FI2.6).
     *
     * Usa GestoreAule.cerca(codice, nome, capienzaMin); i criteri non
     * compilati vengono passati come null. Una capienza non numerica e'
     * segnalata come dato non valido.
     */
    
    void cerca(){
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief Ricarica la tabella con l'elenco completo delle aule (FI2.1).
     *
     * Usa GestoreAule.elenco().
     */
    void aggiornaElenco() {
        throw new UnsupportedOperationException("Da implementare");
    }
}
