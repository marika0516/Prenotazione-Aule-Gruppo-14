/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import java.util.List;
import java.util.Optional;
import model.aule.Aula;
/**
 *
 * @author anton
 */

/**
 * @brief Scheda di gestione delle aule (IU1): elenco, modulo, ricerca.
 *
 * Vista passiva: mostra dati e legge i campi, ma non decide nulla.
 * Le azioni dei pulsanti sono collegate da ControllerAule tramite i
 * metodi aggiungiAscoltatore...().
 *
 * Contenuto: tabella delle aule (IU1.5); modulo con codice, nome,
 * edificio, piano e capienza (IU1.2, IU1.3), con il codice non
 * modificabile in modifica (FI1.9); pulsanti Inserisci, Modifica,
 * Cancella, Annulla (IU1.4); ricerca per nome, codice e capienza
 * minima (IU1.6).
 */

public class PannelloAule {

    

        /**
     * @brief Mostra le aule nella tabella, sostituendo il contenuto precedente.
     * @param aule le aule da mostrare
     */
    public void mostraAule(List<Aula> aule) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce l'aula selezionata nella tabella.
     * @return l'aula selezionata, o vuoto se nessuna riga e' selezionata
     */
    public Optional<Aula> getAulaSelezionata() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Riempie il modulo con i dati di un'aula e blocca il campo codice (FI1.9).
     * @param aula l'aula da modificare
     */
    public void riempiModulo(Aula aula) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Svuota il modulo e riabilita il campo codice.
     */
    public void svuotaModulo() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** @brief Testo del campo codice. @return il codice digitato */
    public String getCodice() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Testo del campo nome. @return il nome digitato */
    public String getNome() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Testo del campo edificio. @return l'edificio digitato */
    public String getEdificio() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Testo del campo piano, da convertire in intero. @return il piano digitato */
    public String getPiano() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Testo del campo capienza, da convertire in intero. @return la capienza digitata */
    public String getCapienza() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Testo della ricerca per nome. @return il nome cercato, vuoto se non usato */
    public String getRicercaNome() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Testo della ricerca per codice. @return il codice cercato, vuoto se non usato */
    public String getRicercaCodice() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Testo della ricerca per capienza minima. @return la capienza cercata, vuota se non usata */
    public String getRicercaCapienza() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega il pulsante Inserisci. @param a azione da eseguire */
    public void aggiungiAscoltatoreInserisci(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega il pulsante Modifica. @param a azione da eseguire */
    public void aggiungiAscoltatoreModifica(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega il pulsante Cancella. @param a azione da eseguire */
    public void aggiungiAscoltatoreCancella(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega il pulsante Annulla del modulo. @param a azione da eseguire */
    public void aggiungiAscoltatoreAnnulla(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega il pulsante Cerca. @param a azione da eseguire */
    public void aggiungiAscoltatoreCerca(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega la selezione di una riga della tabella. @param a azione da eseguire */
    public void aggiungiAscoltatoreSelezione(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }
    
}
