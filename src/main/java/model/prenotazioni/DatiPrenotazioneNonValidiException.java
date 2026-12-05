package model.prenotazioni;

/**
 * @brief Lanciata quando i dati di una prenotazione non sono validi:
 *        campi mancanti, fine non successiva all'inizio, date di
 *        ricorrenza errate (FI6.10, FI6.11, FI7.4).
 */
public class DatiPrenotazioneNonValidiException extends Exception {

    /**
     * @brief Crea l'eccezione con un messaggio.
     * @param messaggio descrizione dell'errore
     */
    public DatiPrenotazioneNonValidiException(String messaggio) {
        super(messaggio);
    }
}
