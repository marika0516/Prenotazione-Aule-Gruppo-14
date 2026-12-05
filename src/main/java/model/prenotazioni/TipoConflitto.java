package model.prenotazioni;

/** @brief Motivo del conflitto tra due prenotazioni (FI6.15). */
public enum TipoConflitto {
    /** @brief Stessa aula nello stesso orario. */
    AULA,
    /** @brief Stesso docente nello stesso orario. */
    DOCENTE
}