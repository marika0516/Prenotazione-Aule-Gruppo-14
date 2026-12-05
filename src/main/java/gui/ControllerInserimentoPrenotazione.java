/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

/**
 *
 * @author mcava
 */

/**
 * @brief Collega PannelloNuovaPrenotazione e PannelloDisponibilita al GestorePrenotazioni (BF5, BF6, BF7).
 *
 * Legge i campi dalle viste, converte date (aaaa-mm-gg) e orari (hh:mm) in
 * LocalDate e LocalDateTime, chiama il GestorePrenotazioni, salva tramite
 * il contesto e aggiorna le viste. Non contiene regole di dominio: il
 * controllo delle sovrapposizioni e la generazione della serie settimanale
 * restano nel GestorePrenotazioni.
 *
 * Gestione degli errori:
 * - data o ora in formato errato: Notificatore.datiNonValidi
 * - DatiPrenotazioneNonValidiException (campi mancanti, fine non successiva
 *   all'inizio, date di ricorrenza errate): Notificatore.datiNonValidi
 * - ConflittoPrenotazioneException (sovrapposizione con la stessa aula o lo
 *   stesso docente, FI6.15, FI7.9): Notificatore.sovrapposizione, indicando
 *   le prenotazioni in conflitto ottenute con getConflitti()
 * - ArchivioException (salvataggio fallito): Notificatore.errore, e
 *   l'operazione non viene dichiarata completata
 */
public class ControllerInserimentoPrenotazione {
    
}
