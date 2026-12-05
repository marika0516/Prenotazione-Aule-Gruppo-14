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
 * @brief Eccezione lanciata quando si tenta di cancellare un'aula che ha prenotazioni (FI1.11).
 */
public class AulaConPrenotazioniException extends Exception {

    /** @brief Crea l'eccezione con un messaggio descrittivo. @param messaggio dettaglio dell'errore */
    public AulaConPrenotazioniException(String messaggio) {
        super(messaggio);
    }
}