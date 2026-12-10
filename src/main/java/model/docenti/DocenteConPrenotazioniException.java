package model.docenti;

/**
 * @brief Eccezione lanciata quando si tenta di cancellare un docente che ha prenotazioni (FI3.9).
 */
public class DocenteConPrenotazioniException extends Exception {

    /** @brief Crea l'eccezione con un messaggio descrittivo. 
     * @param messaggio dettaglio dell'errore */
    public DocenteConPrenotazioniException(String messaggio) {
        super(messaggio);
    }
}
