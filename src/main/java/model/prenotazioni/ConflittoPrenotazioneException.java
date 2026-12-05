package model.prenotazioni;

import java.util.ArrayList;
import java.util.List;

/**
 * @brief Lanciata quando una nuova prenotazione è in conflitto con
 *        prenotazioni esistenti (FI6.12-6.15, FI7.9).
 */
public class ConflittoPrenotazioneException extends Exception {

    /** @brief Conflitti trovati, almeno uno. */
    private final List<Conflitto> conflitti;

    /**
     * @brief Crea l'eccezione con l'elenco dei conflitti.
     * @param conflitti conflitti trovati
     */
    public ConflittoPrenotazioneException(List<Conflitto> conflitti) {
        super("Prenotazione in conflitto");
        this.conflitti = new ArrayList<>(conflitti);
    }

    /** @return copia della lista dei conflitti */
    public List<Conflitto> getConflitti() {
        return new ArrayList<>(conflitti);
    }
}