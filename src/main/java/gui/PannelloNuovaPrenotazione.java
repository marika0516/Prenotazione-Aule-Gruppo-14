/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import java.util.List;
import java.util.Optional;
import model.aule.Aula;
import model.docenti.Docente;
import model.prenotazioni.TipoAttivita;

/**
 * @brief Scheda di inserimento di una prenotazione singola o ricorrente (IU4).
 *
 * Vista passiva collegata da ControllerInserimentoPrenotazione.
 * Contenuto: menu a tendina per aula (IU4.2) e docente (IU4.3), tipo di
 * attivita' (IU4.4), denominazione (IU4.5), data e ora di inizio e di fine
 * (IU4.6, IU4.7), casella "ricorrente" (IU4.8) che abilita le date di
 * inizio e fine della ricorrenza (IU4.9, IU4.10), pulsanti Conferma
 * (IU4.11) e Annulla.
 */
public class PannelloNuovaPrenotazione {

    

        /**
     * @brief Aggiorna le scelte possibili nei menu a tendina di aula e docente.
     * @param aule    le aule registrate
     * @param docenti i docenti registrati
     */
    public void impostaScelte(List<Aula> aule, List<Docente> docenti) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** @brief Aula scelta nel menu. @return l'aula selezionata, o vuoto se nessuna */
    public Optional<Aula> getAula() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Docente scelto nel menu. @return il docente selezionato, o vuoto se nessuno */
    public Optional<Docente> getDocente() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Tipo di attivita' scelto. @return il tipo selezionato */
    public TipoAttivita getTipo() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Denominazione dell'attivita'. @return il testo digitato */
    public String getDenominazione() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Data di inizio, nel formato aaaa-mm-gg. @return il testo digitato */
    public String getDataInizio() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Ora di inizio, nel formato hh:mm. @return il testo digitato */
    public String getOraInizio() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Data di fine, nel formato aaaa-mm-gg. @return il testo digitato */
    public String getDataFine() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Ora di fine, nel formato hh:mm. @return il testo digitato */
    public String getOraFine() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Stato della casella "ricorrente". @return true se la prenotazione e' ricorrente */
    public boolean isRicorrente() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Data iniziale della ricorrenza, nel formato aaaa-mm-gg. @return il testo digitato */
    public String getInizioRicorrenza() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Data finale della ricorrenza, nel formato aaaa-mm-gg. @return il testo digitato */
    public String getFineRicorrenza() { throw new UnsupportedOperationException("Da implementare"); }

    /**
     * @brief Abilita o disabilita i campi della ricorrenza.
     * @param abilitati true per abilitarli, false per disabilitarli
     */
    public void abilitaCampiRicorrenza(boolean abilitati) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Svuota il modulo (UC-FI6-19, UC-FI7-12).
     */
    public void svuota() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** @brief Collega il pulsante Conferma. @param a azione da eseguire */
    public void aggiungiAscoltatoreConferma(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega il pulsante Annulla. @param a azione da eseguire */
    public void aggiungiAscoltatoreAnnulla(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega il cambio della casella "ricorrente". @param a azione da eseguire */
    public void aggiungiAscoltatoreRicorrente(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }
    
}
