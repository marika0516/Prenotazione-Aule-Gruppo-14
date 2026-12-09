package model.docenti;

/**
 * @brief Eccezione lanciata quando non esiste un docente con l'e-mail indicata.
 */
public class DocenteNonTrovatoException extends Exception {

    /** @brief Crea l'eccezione con un messaggio descrittivo. @param messaggio dettaglio dell'errore */
    public DocenteNonTrovatoException(String messaggio) {
        super(messaggio);
    }
}
