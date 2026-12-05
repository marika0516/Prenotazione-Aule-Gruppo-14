/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

/**
 *
 * @author anton
 */

/**
 * @brief Comunicazioni all'utente: conferme, errori, dati non validi, sovrapposizioni (IU8).
 *
 * I controller usano questa interfaccia invece di chiamare direttamente
 * JOptionPane. Cosi' si possono testare con un notificatore finto che
 * registra i messaggi senza aprire finestre (NF6.2), e tutti i messaggi
 * hanno lo stesso aspetto (NF1.3).
 */

public interface Notificatore {
    /**
     * @brief Comunica il completamento di un'operazione (IU8.1).
     * @param messaggio testo da mostrare
     */
    void conferma(String messaggio);

    /**
     * @brief Comunica che un'operazione non e' stata completata (IU8.2).
     * @param messaggio testo da mostrare, con il motivo
     */
    void errore(String messaggio);

    /**
     * @brief Segnala dati non validi o mancanti in un modulo (IU8.3).
     * @param messaggio quali campi correggere
     */
    void datiNonValidi(String messaggio);

    /**
     * @brief Segnala che una prenotazione si sovrappone a un'altra (IU8.4).
     * @param messaggio descrizione del conflitto (aula o docente, data e ora)
     */
    
    void sovrapposizione(String messaggio);

    /**
     * @brief Chiede all'utente di confermare un'operazione (FI1.12, FI3.10, FI10.4).
     * @param domanda la domanda da porre
     * @return true se l'utente conferma, false se annulla
     */
    boolean chiediConferma(String domanda);
}
