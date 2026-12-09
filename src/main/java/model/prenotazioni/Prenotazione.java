package model.prenotazioni;

import java.time.LocalDateTime;
import model.aule.Aula;
import model.docenti.Docente;

/**
 * @brief Prenotazione di un'aula da parte di un docente per un'attività,
 *        singola o appartenente a una serie ricorrente (FI6.x, FI7.x).
 */
public class Prenotazione implements Comparable<Prenotazione> {

    /** @brief Identificativo univoco, non modificabile. */
    private final String id;
    /** @brief Aula prenotata. */
    private Aula aula;
    /** @brief Docente che effettua la prenotazione. */
    private Docente docente;
    /** @brief Tipo di attività: lezione, esame o seminario (FI6.4). */
    private TipoAttivita tipo;
    /** @brief Denominazione dell'attività. */
    private String denominazione;
    /** @brief Data e ora di inizio. */
    private LocalDateTime inizio;
    /** @brief Data e ora di fine, successiva all'inizio. */
    private LocalDateTime fine;
    /** @brief Serie a cui appartiene; null se la prenotazione è singola. */
    private Ricorrenza ricorrenza;

    /**
     * @brief Crea una prenotazione.
     * @param id identificativo univoco
     * @param aula aula prenotata
     * @param docente docente che prenota
     * @param tipo tipo di attività
     * @param denominazione denominazione dell'attività
     * @param inizio data e ora di inizio
     * @param fine data e ora di fine
     * @param ricorrenza serie di appartenenza, oppure null
     */
    public Prenotazione(String id, Aula aula, Docente docente, TipoAttivita tipo, String denominazione, LocalDateTime inizio, LocalDateTime fine, Ricorrenza ricorrenza) throws DatiPrenotazioneNonValidiException {
        
   if (id == null || aula == null || docente == null || tipo == null || denominazione == null || denominazione.trim().isEmpty()|| inizio == null || fine == null) {
            throw new DatiPrenotazioneNonValidiException("Dati della prenotazione mancanti");
    }
   
    if (!fine.isAfter(inizio)) {
    throw new DatiPrenotazioneNonValidiException("La fine deve essere successiva all'inizio");
    }
    
        this.id = id;
        this.aula = aula;
        this.docente = docente;
        this.tipo = tipo;
        this.denominazione = denominazione;
        this.inizio = inizio;
        this.fine = fine;
        this.ricorrenza = ricorrenza;
    }

    /** @return l'identificativo della prenotazione */
    public String getId() { 
        return id; 
    }

    /** @return l'aula prenotata */
    public Aula getAula() {
        return aula; 
    }

    /** @return il docente che ha prenotato */
    public Docente getDocente() { 
        return docente; 
    }

    /** @return il tipo di attività */
    public TipoAttivita getTipo() { 
        return tipo; 
    }

    /** @return la denominazione dell'attività */
    public String getDenominazione() { 
        return denominazione; 
    }

    /** @return data e ora di inizio */
    public LocalDateTime getInizio() { 
        return inizio; 
    }

    /** @return data e ora di fine */
    public LocalDateTime getFine() {
        return fine; 
    }

    /** @return la ricorrenza, oppure null se la prenotazione è singola */
    public Ricorrenza getRicorrenza() { 
        return ricorrenza; 
    }

    /**
     * @brief Indica se la prenotazione fa parte di una serie (FI8.6).
     * @return true se ricorrenza non è null
     */
    public boolean isRicorrente() {
        return ricorrenza != null; 
    }

    /**
     * @brief Verifica se gli intervalli di tempo delle due prenotazioni
     *        si sovrappongono (base del controllo conflitti, FI6.15).
     * @param altra prenotazione da confrontare
     * @return true se gli intervalli si sovrappongono
     */
    public boolean siSovrapponeA(Prenotazione altra) {
        return inizio.isBefore(altra.fine) && altra.inizio.isBefore(fine); 
    }

    /**
     * @brief Ordina le prenotazioni per data e ora di inizio.
     * @param altra prenotazione da confrontare
     * @return negativo, zero o positivo
     */
    @Override
    public int compareTo(Prenotazione altra) {
        return inizio.compareTo(altra.inizio);
    }

    /**
     * @brief Due prenotazioni sono uguali se hanno lo stesso id.
     * @param o oggetto da confrontare
     * @return true se o è una Prenotazione con lo stesso id
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) 
            return true;
    if (!(o instanceof Prenotazione)) return false;
    return id.equals(((Prenotazione) o).id); 
    }

    /**
     * @brief Codice hash coerente con equals, basato sull'id.
     * @return il codice hash
     */
    @Override
    public int hashCode() {
        return id.hashCode();
    }

    /**
     * @brief Rappresentazione testuale, usata nelle liste della GUI.
     * @return descrizione della prenotazione
     */
    @Override
    public String toString() {
        return denominazione + " - " + tipo + " - " + inizio + " / " + fine; 
    }
}