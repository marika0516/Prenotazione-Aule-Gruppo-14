package model.docenti;

/**
 * @brief Eccezione lanciata quando nome, cognome o e-mail di un docente non sono validi (FI3.2).
 */
public class DatiDocenteNonValidiException extends Exception {

    /** @brief Crea l'eccezione con un messaggio descrittivo. @param messaggio dettaglio dell'errore */
    public DatiDocenteNonValidiException(String messaggio) {
        super(messaggio);
    }
}
