package model.docenti;

/**
 * @brief Permette a GestoreDocenti di sapere se un docente ha prenotazioni,
 *        senza dipendere direttamente dalle classi delle prenotazioni (FI3.9).
 *        Viene implementata da GestorePrenotazioni (Membro C).
 * @author mcava
 */
public interface VerificaPrenotazioniDocente {

    /**
     * @brief Verifica se il docente ha almeno una prenotazione.
     * @param email email del docente
     * @return true se il docente ha almeno una prenotazione, false altrimenti
     */
    boolean haPrenotazioniDocente(String email);
}