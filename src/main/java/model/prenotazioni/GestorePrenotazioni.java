package model.prenotazioni;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import model.aule.Aula;
import model.aule.VerificaPrenotazioni;
import model.docenti.Docente;
import model.docenti.VerificaPrenotazioniDocente;

/**
 * @brief Gestisce le prenotazioni: inserimento singolo e ricorrente con
 *        controllo dei conflitti, ricerca, filtri e cancellazione.
 *        Implementa le interfacce di A e B per bloccare la cancellazione
 *        di aule e docenti che hanno prenotazioni (FI1.11, FI3.9).
 */
public class GestorePrenotazioni implements VerificaPrenotazioni, VerificaPrenotazioniDocente {

    /** @brief Tutte le prenotazioni registrate. */
    private List<Prenotazione> prenotazioni;

    /** @brief Crea un gestore senza prenotazioni. */
    public GestorePrenotazioni() {
        this.prenotazioni = new ArrayList<>();
    }

    /**
     * @brief Inserisce una prenotazione singola, dopo aver controllato
     *        dati e conflitti (FI6.x).
     * @param aula aula da prenotare
     * @param docente docente che prenota
     * @param tipo tipo di attività
     * @param denominazione denominazione dell'attività
     * @param inizio data e ora di inizio
     * @param fine data e ora di fine, successiva all'inizio
     * @return la prenotazione creata
     */
    public Prenotazione inserisciSingola(Aula aula, Docente docente, TipoAttivita tipo, String denominazione, LocalDateTime inizio, LocalDateTime fine) throws DatiPrenotazioneNonValidiException, ConflittoPrenotazioneException {
        
        return null; 
    }

    /**
     * @brief Inserisce una serie settimanale fino a dataTermine compresa;
     *        se anche una sola occorrenza è in conflitto, non inserisce nulla (FI7.x).
     * @param aula aula da prenotare
     * @param docente docente che prenota
     * @param tipo tipo di attività
     * @param denominazione denominazione dell'attività
     * @param inizio data e ora di inizio della prima occorrenza
     * @param fine data e ora di fine della prima occorrenza
     * @param dataTermine ultima data della serie, compresa
     * @return le prenotazioni create
     */
    public List<Prenotazione> inserisciRicorrente(Aula aula, Docente docente, TipoAttivita tipo, String denominazione, LocalDateTime inizio, LocalDateTime fine, LocalDate dataTermine) throws DatiPrenotazioneNonValidiException, ConflittoPrenotazioneException {
        
        return new ArrayList<>();
    }

    /**
     * @brief Cerca le prenotazioni esistenti che si sovrappongono alla candidata
     *        nella stessa aula o con lo stesso docente (FI6.15, FI7.9).
     * @param candidata prenotazione da verificare
     * @return i conflitti trovati (lista vuota se nessuno)
     */
    private List<Conflitto> trovaConflitti(Prenotazione candidata) {
        
        return new ArrayList<>(); 
    }

    /**
     * @brief Restituisce le aule libere nell'intervallo indicato.
     * @param inizio inizio dell'intervallo
     * @param fine fine dell'intervallo
     * @param aule aule tra cui cercare
     * @return le aule senza prenotazioni sovrapposte
     */
    public List<Aula> auleDisponibili(LocalDateTime inizio, LocalDateTime fine, List<Aula> aule) {
        
        return new ArrayList<>();
    }

    /**
     * @brief Elenco di tutte le prenotazioni ordinate per data e ora di inizio.
     * @return copia ordinata della lista
     */
    public List<Prenotazione> elencoOrdinato() {
        
        return new ArrayList<>(); 
    }

    /**
     * @brief Restituisce tutte le occorrenze di una serie (FI8.x).
     * @param idSerie identificativo della serie
     * @return le prenotazioni della serie
     */
    public List<Prenotazione> getSerie(String idSerie) {
        
        return new ArrayList<>(); 
    }

    /**
     * @brief Filtra per aula e/o docente; i parametri null vengono ignorati.
     * @param aula aula da filtrare, oppure null
     * @param docente docente da filtrare, oppure null
     * @return le prenotazioni che rispettano i filtri
     */
    public List<Prenotazione> filtra(Aula aula, Docente docente) {
        
        return new ArrayList<>(); 
    }

    /**
     * @brief Cancella una singola prenotazione.
     * @param prenotazione prenotazione da cancellare
     */
    public void cancella(Prenotazione prenotazione) {
        
    }

    /**
     * @brief Conta le occorrenze future di una serie, da mostrare nella conferma.
     * @param idSerie identificativo della serie
     * @param da istante da cui contare
     * @return numero di occorrenze future
     */
    public int contaFutureSerie(String idSerie, LocalDateTime da) {
        
        return 0;
    }

    /**
     * @brief Cancella le occorrenze future di una serie.
     * @param idSerie identificativo della serie
     * @param da istante da cui cancellare
     * @return numero di occorrenze cancellate
     */
    public int cancellaFutureSerie(String idSerie, LocalDateTime da) {
        
        return 0;
    }

    /**
     * @brief Usato da GestoreAule prima di cancellare un'aula (FI1.11).
     * @param codiceAula codice dell'aula
     * @return true se l'aula ha almeno una prenotazione
     */
    @Override
    public boolean haPrenotazioni(String codiceAula){
        
        return false; 
    }

    /**
     * @brief Usato da GestoreDocenti prima di cancellare un docente (FI3.9).
     * @param email email del docente
     * @return true se il docente ha almeno una prenotazione
     */
    @Override
    public boolean haPrenotazioniDocente(String email) {
        
        return false; 
    }
    
    /**
     * @brief Ripristina le prenotazioni lette dall'archivio all'avvio (ED4.4).
     *
     * Le prenotazioni vengono aggiunte cosi' come sono, mantenendo id e
     * serie di appartenenza, senza ricontrollare dati e sovrapposizioni:
     * erano gia' state verificate quando sono state inserite la prima volta.
     * Gli id generati dai successivi inserimenti saranno diversi da quelli
     * gia' caricati.
     *
     * Va chiamato una sola volta, subito dopo la creazione del gestore,
     * da ContestoApplicazione.avvia().
     *
     * @param prenotazioni le prenotazioni caricate dall'archivio; non deve essere null
     */
    public void ripristina(List<Prenotazione> prenotazioni){
        throw new UnsupportedOperationException("da implementare");
    }
    
}