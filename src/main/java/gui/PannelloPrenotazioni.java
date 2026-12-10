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
import model.prenotazioni.Prenotazione;

/**
 * @brief Scheda di consultazione, filtraggio e cancellazione delle prenotazioni (IU5, IU6, IU7).
 *
 * Vista passiva collegata da ControllerConsultazionePrenotazioni.
 * Contenuto: tabella in ordine cronologico (IU5.2, IU5.3); area dei
 * dettagli della prenotazione selezionata (IU5.4); pulsante "Mostra serie"
 * (IU5.5); filtri per aula e docente combinabili e pulsante "Rimuovi
 * filtri" (IU6.1-IU6.4); pulsanti "Cancella prenotazione" e "Cancella
 * future della serie" (IU7.2, IU7.3).
 */
public class PannelloPrenotazioni {

    

        /**
     * @brief Mostra le prenotazioni nella tabella, sostituendo il contenuto precedente.
     * @param prenotazioni le prenotazioni da mostrare, gia' in ordine cronologico
     */
    public void mostraPrenotazioni(List<Prenotazione> prenotazioni) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Mostra i dettagli completi di una prenotazione (IU5.4).
     * @param p la prenotazione selezionata
     */
    public void mostraDettagli(Prenotazione p) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Restituisce la prenotazione selezionata nella tabella.
     * @return la prenotazione selezionata, o vuoto se nessuna riga e' selezionata
     */
    public Optional<Prenotazione> getPrenotazioneSelezionata() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /**
     * @brief Aggiorna le scelte dei menu dei filtri.
     * @param aule    le aule registrate
     * @param docenti i docenti registrati
     */
    public void impostaScelteFiltri(List<Aula> aule, List<Docente> docenti) {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** @brief Aula scelta nel filtro. @return l'aula, o vuoto se il filtro non e' usato */
    public Optional<Aula> getFiltroAula() { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Docente scelto nel filtro. @return il docente, o vuoto se il filtro non e' usato */
    public Optional<Docente> getFiltroDocente() { throw new UnsupportedOperationException("Da implementare"); }

    /**
     * @brief Riporta i due filtri su "tutti".
     */
    public void azzeraFiltri() {
        throw new UnsupportedOperationException("Da implementare");
    }

    /** @brief Collega l'applicazione dei filtri. @param a azione da eseguire */
    public void aggiungiAscoltatoreFiltra(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega il pulsante Rimuovi filtri. @param a azione da eseguire */
    public void aggiungiAscoltatoreRimuoviFiltri(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega il pulsante Mostra serie. @param a azione da eseguire */
    public void aggiungiAscoltatoreMostraSerie(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega il pulsante Cancella prenotazione. @param a azione da eseguire */
    public void aggiungiAscoltatoreCancella(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega il pulsante Cancella future della serie. @param a azione da eseguire */
    public void aggiungiAscoltatoreCancellaSerie(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }

    /** @brief Collega la selezione di una riga della tabella. @param a azione da eseguire */
    public void aggiungiAscoltatoreSelezione(Runnable a) { throw new UnsupportedOperationException("Da implementare"); }
    
}
