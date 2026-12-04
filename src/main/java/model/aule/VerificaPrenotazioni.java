/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model.aule;

/**
 *
 * @author chric
 * brief Permette di sapere se un'aula ha prenotazioni (FI1.11). */
public interface VerificaPrenotazioni {
    /**
     * @param codiceAula codice dell'aula
     * @return true se l'aula ha almeno una prenotazione
     */
    boolean haPrenotazioni(String codiceAula);
}

