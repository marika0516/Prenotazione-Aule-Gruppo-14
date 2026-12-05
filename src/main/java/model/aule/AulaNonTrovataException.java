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
 * @brief Eccezione lanciata quando non esiste un'aula con il codice indicato.
 */
public class AulaNonTrovataException extends Exception {

    /** @brief Crea l'eccezione con un messaggio descrittivo. @param messaggio dettaglio dell'errore */
    public AulaNonTrovataException(String messaggio) {
        super(messaggio);
    }
}
