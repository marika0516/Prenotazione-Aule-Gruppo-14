/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model.aule;

/**
 *
 * @author chric
 */
/**
 * @brief Eccezione lanciata quando si inserisce un'aula con un codice già presente (FI1.3).
 */
public class CodiceAulaDuplicatoException extends Exception {

    /** @brief Crea l'eccezione con un messaggio descrittivo. @param messaggio dettaglio dell'errore */
    public CodiceAulaDuplicatoException(String messaggio) {
        super(messaggio);
    }
}