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
 * @brief Eccezione lanciata quando i dati forniti per un'aula non sono validi
 *        (codice, nome o edificio vuoti, capienza non positiva).
 */
public class DatiAulaNonValidiException extends Exception {

    /** @brief Crea l'eccezione con un messaggio descrittivo. @param messaggio dettaglio dell'errore */
    public DatiAulaNonValidiException(String messaggio) {
        super(messaggio);
    }
}
