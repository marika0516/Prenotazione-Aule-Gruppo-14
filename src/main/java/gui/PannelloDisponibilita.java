/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import java.util.List;
import model.aule.Aula;

/**
 * @brief Scheda di ricerca delle aule disponibili (IU3).
 *
 * Vista passiva collegata da ControllerInserimentoPrenotazione.
 * Contenuto: campo data (IU3.2), ora di inizio e di fine (IU3.3),
 * pulsanti Cerca e Annulla, elenco delle aule libere (IU3.4) con
 * messaggio quando non ce ne sono (IU3.5).
 */
public class PannelloDisponibilita {

    

        /** @brief Testo della data, nel formato aaaa-mm-gg. @return la data digitata */
    public String getData() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Testo dell'ora di inizio, nel formato hh:mm. @return l'ora digitata */
    public String getOraInizio() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Testo dell'ora di fine, nel formato hh:mm. @return l'ora digitata */
    public String getOraFine() { throw new UnsupportedOperationException("Da implementare"); }

    /**
     * @brief Mostra le aule disponibili nell'intervallo cercato (IU3.4).
     * @param aule le aule libere
     */
    public void mostraAuleDisponibili(List<Aula> aule) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Mostra il messaggio "nessuna aula disponibile" (IU3.5).
     */
    public void mostraNessunRisultato() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Svuota i campi e l'elenco dei risultati (UC-FI5-7).
     */
    public void svuota() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** @brief Collega il pulsante Cerca. @param a azione da eseguire */
    public void aggiungiAscoltatoreCerca(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega il pulsante Annulla. @param a azione da eseguire */
    public void aggiungiAscoltatoreAnnulla(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }
    
}
