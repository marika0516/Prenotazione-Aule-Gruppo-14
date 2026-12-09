package model.prenotazioni;

import java.time.LocalDate;

/**
 * @brief Descrive una serie di prenotazioni ricorrenti settimanali:
 *        identificativo della serie e intervallo di date (FI7.x, ED3.9-3.11).
 */
public class Ricorrenza {

    /** @brief Identificativo univoco della serie, non modificabile. */
    private final String id;
    /** @brief Data della prima occorrenza. */
    private LocalDate dataInizio;
    /** @brief Data dell'ultima occorrenza, compresa (FI7.3). */
    private LocalDate dataFine;

    /**
     * @brief Crea una ricorrenza.
     * @param id identificativo della serie
     * @param dataInizio data della prima occorrenza
     * @param dataFine data dell'ultima occorrenza, non precedente a dataInizio (FI7.4)
     */
    public Ricorrenza(String id, LocalDate dataInizio, LocalDate dataFine) throws DatiPrenotazioneNonValidiException {
        
        if (id == null || dataInizio == null || dataFine == null){
            throw new DatiPrenotazioneNonValidiException("Dati ricorrenza mancanti");
        }
        
        if (dataFine.isBefore(dataInizio)){
            throw new DatiPrenotazioneNonValidiException("La data di termine precede la data di inizio");
        }
        
        this.id = id;
        this.dataInizio = dataInizio;
        this.dataFine = dataFine;
    }

    /** @return l'identificativo della serie */
    public String getIdSerie() {
        return id;
    }

    /** @return la data della prima occorrenza */
    public LocalDate getDataInizio() {
        return dataInizio;
    }

    /** @return la data dell'ultima occorrenza, compresa */
    public LocalDate getDataFine() {
        return dataFine;
    }
}