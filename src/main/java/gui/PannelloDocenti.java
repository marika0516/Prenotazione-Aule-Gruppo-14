/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import java.util.List;
import java.util.Optional;
import model.docenti.Docente;


/**
 * @brief Scheda di gestione dei docenti (IU2): elenco ordinato, modulo, ricerca.
 *
 * Vista passiva collegata da ControllerDocenti. Contenuto: tabella dei
 * docenti ordinata per cognome e nome (IU2.5); modulo con e-mail, nome e
 * cognome (IU2.2, IU2.3); pulsanti Inserisci, Modifica, Cancella, Annulla
 * (IU2.4); ricerca per cognome (IU2.6) e per e-mail (IU2.7).
 */
public class PannelloDocenti {

    
        /**
     * @brief Mostra i docenti nella tabella, sostituendo il contenuto precedente.
     * @param docenti i docenti da mostrare, gia' ordinati per cognome e nome
     */
    public void mostraDocenti(List<Docente> docenti) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce il docente selezionato nella tabella.
     * @return il docente selezionato, o vuoto se nessuna riga e' selezionata
     */
    public Optional<Docente> getDocenteSelezionato() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Riempie il modulo con i dati di un docente, per la modifica.
     * @param docente il docente da modificare
     */
    public void riempiModulo(Docente docente) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Svuota il modulo.
     */
    public void svuotaModulo() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** @brief Testo del campo e-mail. @return l'e-mail digitata */
    public String getEmail() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Testo del campo nome. @return il nome digitato */
    public String getNome() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Testo del campo cognome. @return il cognome digitato */
    public String getCognome() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Testo della ricerca per cognome. @return il cognome cercato */
    public String getRicercaCognome() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Testo della ricerca per e-mail. @return l'e-mail cercata */
    public String getRicercaEmail() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega il pulsante Inserisci. @param a azione da eseguire */
    public void aggiungiAscoltatoreInserisci(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega il pulsante Modifica. @param a azione da eseguire */
    public void aggiungiAscoltatoreModifica(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega il pulsante Cancella. @param a azione da eseguire */
    public void aggiungiAscoltatoreCancella(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega il pulsante Annulla. @param a azione da eseguire */
    public void aggiungiAscoltatoreAnnulla(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega il pulsante Cerca per cognome. @param a azione da eseguire */
    public void aggiungiAscoltatoreCercaCognome(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega il pulsante Cerca per e-mail. @param a azione da eseguire */
    public void aggiungiAscoltatoreCercaEmail(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega la selezione di una riga della tabella. @param a azione da eseguire */
    public void aggiungiAscoltatoreSelezione(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }
    
}
