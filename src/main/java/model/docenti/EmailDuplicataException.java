package model.docenti;

/**
 * @brief Eccezione lanciata quando l'e-mail di un docente e' gia' usata da un altro docente (FI3.3, FI3.5).
 */
public class EmailDuplicataException extends Exception {

    /** @brief Crea l'eccezione con un messaggio descrittivo. @param messaggio dettaglio dell'errore */
    public EmailDuplicataException(String messaggio) {
        super(messaggio);
    }
}
