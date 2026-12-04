package model.prenotazioni;

/**
 * @brief Descrive un conflitto tra una nuova prenotazione e una
 *        già esistente (FI6.15, FI7.9).
 */
public class Conflitto {

    /** @brief Prenotazione esistente che si sovrappone. */
    private final Prenotazione prenotazioneEsistente;
    /** @brief Tipo di conflitto: aula o docente. */
    private final TipoConflitto tipo;

    /**
     * @brief Crea un conflitto.
     * @param prenotazioneEsistente prenotazione già presente in conflitto
     * @param tipo tipo di conflitto
     */
    public Conflitto(Prenotazione prenotazioneEsistente, TipoConflitto tipo) {
        this.prenotazioneEsistente = prenotazioneEsistente;
        this.tipo = tipo;
    }

    /** @return la prenotazione esistente in conflitto */
    public Prenotazione getPrenotazioneEsistente() {
        return prenotazioneEsistente;
    }

    /** @return il tipo di conflitto */
    public TipoConflitto getTipo() {
        return tipo;
    }
}