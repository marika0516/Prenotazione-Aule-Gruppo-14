/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import it.gruppo14.ContestoApplicazione;
import java.time.LocalDateTime;
import model.aule.Aula;
import model.docenti.Docente;
import model.prenotazioni.Prenotazione;
import persistenza.ArchivioException;

/**
 * @brief Collega PannelloPrenotazioni al GestorePrenotazioni (BF8, BF9, BF10).
 *
 * Mostra le prenotazioni in ordine cronologico, applica i filtri per aula
 * e docente, mostra le occorrenze di una serie e cancella una prenotazione
 * o le occorrenze future di una serie. Dopo ogni cancellazione salva
 * tramite il contesto e aggiorna la vista. Non contiene regole di dominio:
 * ordinamento, filtri e individuazione della serie restano nel
 * GestorePrenotazioni.
 *
 * Gestione degli errori:
 * - nessuna prenotazione selezionata: Notificatore.datiNonValidi
 * - "Mostra serie" o "Cancella future della serie" su una prenotazione
 *   non ricorrente: Notificatore.errore
 * - ArchivioException (salvataggio fallito): Notificatore.errore, e
 *   l'operazione non viene dichiarata completata
 */
public class ControllerConsultazionePrenotazioni {
    /** @brief La scheda di consultazione delle prenotazioni. */
    private final PannelloPrenotazioni vista;
    /** @brief Gestori e archivio.*/
    private final ContestoApplicazione contesto;
    /** @brief Per i messaggi all'utente. */
    private final Notificatore notificatore;
    
    /**
     * @brief Crea il controller.
     * @param vista        il pannello delle prenotazioni
     * @param contesto     gestori e archivio
     * @param notificatore per i messaggi all'utente
     */
    
    public ControllerConsultazionePrenotazioni(PannelloPrenotazioni vista, ContestoApplicazione contesto, Notificatore notificatore){
        this.vista = vista;
        this.contesto = contesto;
        this.notificatore = notificatore;
    }
    
    /**
     * @brief Collega i pulsanti della vista ai metodi del controller e mostra l'elenco iniziale.
     */
    
     public void inizializza() {
        vista.aggiungiAscoltatoreFiltra(this::applicaFiltri);
        vista.aggiungiAscoltatoreRimuoviFiltri(this::rimuoviFiltri);
        vista.aggiungiAscoltatoreMostraSerie(this::mostraSerie);
        vista.aggiungiAscoltatoreCancella(this::cancella);
        vista.aggiungiAscoltatoreCancellaSerie(this::cancellaFuturaSerie);
        vista.aggiungiAscoltatoreSelezione(this::mostraDettagli);
        aggiornaElenco();
    }
    /**
     * @brief Ricarica la tabella e le scelte dei filtri con i dati attuali (IU5.2, IU5.3).
     *
     * Va richiamato quando si apre la scheda. Usa
     * GestorePrenotazioni.elencoOrdinato() per la tabella, e
     * GestoreAule.elenco() e GestoreDocenti.elenco() per i menu dei filtri.
     */
    
     public void aggiornaElenco() {
        vista.impostaScelteFiltri(contesto.getGestoreAule().elenco(), contesto.getGestoreDocenti().elenco());
        vista.mostraPrenotazioni(contesto.getGestorePrenotazioni().elencoOrdinato());
    }
    
    /**
     * @brief Mostra i dettagli della prenotazione selezionata nella tabella (IU5.4).
     */
    
        void mostraDettagli() {
        vista.getPrenotazioneSelezionata().ifPresent(vista::mostraDettagli);
    }

    
    /**
     * @brief Mostra solo le prenotazioni dell'aula e/o del docente scelti nei filtri (IU6.1-IU6.3).
     *
     * Usa GestorePrenotazioni.filtra(aula, docente); un filtro non usato
     * viene passato come null, cosi' i due filtri si possono combinare.
     */
    
    void applicaFiltri() {
        Aula aula = vista.getFiltroAula().orElse(null);          // null = filtro non usato
        Docente docente = vista.getFiltroDocente().orElse(null);
        vista.mostraPrenotazioni(contesto.getGestorePrenotazioni().filtra(aula, docente));
    }
    
    /**
     * @brief Riporta i filtri su "tutti" e mostra di nuovo l'elenco completo (IU6.4).
     */
    
     void rimuoviFiltri() {
        vista.azzeraFiltri();
        vista.mostraPrenotazioni(contesto.getGestorePrenotazioni().elencoOrdinato());
    }
    /**
     * @brief Mostra tutte le occorrenze della serie a cui appartiene la prenotazione selezionata (IU5.5).
     *
     * Usa GestorePrenotazioni.getSerie(idSerie), con l'id preso da
     * Prenotazione.getRicorrenza().getIdSerie().
     */
    
    void mostraSerie() {
        Prenotazione p = selezionata();
        if (p == null) {
            return;
        }
        if (p.getRicorrenza() == null) {
            notificatore.errore("La prenotazione selezionata non fa parte di una serie");
            return;
        }
        vista.mostraPrenotazioni(contesto.getGestorePrenotazioni().getSerie(p.getRicorrenza().getIdSerie()));
    }
    /**
     * @brief Chiede conferma e cancella la prenotazione selezionata, poi salva (IU7.2, FI10.4).
     *
     * Usa Notificatore.chiediConferma e GestorePrenotazioni.cancella(prenotazione).
     * Se la prenotazione fa parte di una serie, viene cancellata solo
     * quell'occorrenza.
     */
    
    
    void cancella() {
        Prenotazione p = selezionata();
        if (p == null) {
            return;
        }
        if (!notificatore.chiediConferma("Vuoi cancellare la prenotazione \"" + p.getDenominazione()
                + "\" del " + p.getInizio().toLocalDate() + "?")) {
            return;
        }
        try {
            contesto.getGestorePrenotazioni().cancella(p);
            contesto.salva();
            notificatore.conferma("Prenotazione cancellata");
            aggiornaElenco();
        } catch (ArchivioException e) {
            notificatore.errore(e.getMessage());
        }
    }
    
    /**
     * @brief Chiede conferma e cancella le occorrenze future della serie selezionata, poi salva (IU7.3, FI10.4).
     *
     * Usa GestorePrenotazioni.contaFutureSerie(idSerie, adesso) per indicare
     * nella domanda di conferma quante occorrenze verranno cancellate, poi
     * GestorePrenotazioni.cancellaFutureSerie(idSerie, adesso). Le
     * occorrenze gia' passate restano in archivio.
     */
    
   void cancellaFuturaSerie() {
        Prenotazione p = selezionata();
        if (p == null) {
            return;
        }
        if (p.getRicorrenza() == null) {
            notificatore.errore("La prenotazione selezionata non fa parte di una serie");
            return;
        }
        String idSerie = p.getRicorrenza().getIdSerie();
        LocalDateTime adesso = LocalDateTime.now();
        int quante = contesto.getGestorePrenotazioni().contaFutureSerie(idSerie, adesso);
        if (quante == 0) {
            notificatore.errore("Questa serie non ha occorrenze future da cancellare");
            return;
        }
        if (!notificatore.chiediConferma("Verranno cancellate " + quante
                + " occorrenze future della serie. Continuare?")) {
            return;
        }
        try {
            contesto.getGestorePrenotazioni().cancellaFutureSerie(idSerie, adesso);
            contesto.salva();
            notificatore.conferma("Cancellate " + quante + " occorrenze future");
            aggiornaElenco();
        } catch (ArchivioException e) {
            notificatore.errore(e.getMessage());
        }
    }
   
     /** @brief Restituisce la prenotazione selezionata, oppure avvisa l'utente e restituisce null. */
    private Prenotazione selezionata() {
        if (!vista.getPrenotazioneSelezionata().isPresent()) {
            notificatore.datiNonValidi("Seleziona prima una prenotazione dalla tabella");
            return null;
        }
        return vista.getPrenotazioneSelezionata().get();
    }
}

