/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package persistenza;

/**
 *
 * @author anton
 */

/**
 * @brief Archivio persistente di aule, docenti e prenotazioni.
 *
 * Astrae il supporto su cui sono conservati i dati (ED4). Il resto
 * dell'applicazione dipende solo da questa interfaccia e non
 * dall'implementazione concreta: cambiare supporto non richiede
 * modifiche alla GUI ne' ai gestori.
 *
 * L'archivio conosce soltanto le classi del modello (Aula, Docente,
 * Prenotazione) e non i gestori.
 */
public interface Archivio {
    /**
     * @brief Carica tutti i dati salvati nell'archivio.
     *
     * Ricostruisce anche le associazioni tra prenotazioni, aule e docenti
     * (ED4.4): ogni prenotazione caricata fa riferimento agli stessi
     * oggetti Aula e Docente presenti nelle liste restituite.
     *
     * @return i dati letti; se l'archivio non esiste ancora (primo avvio)
     *         restituisce un archivio vuoto, mai null
     * @throws ArchivioException se l'archivio esiste ma e' illeggibile o corrotto
     */
    
    DatiArchivio carica() throws ArchivioException;
    
    /**
     * @brief Salva in modo atomico lo stato completo dell'applicazione.
     *
     * Sovrascrive l'intero archivio (ED4.1-ED4.3, ED4.5). Se il salvataggio
     * fallisce, l'archivio precedente resta integro (NF2.3).
     *
     * @param dati lo stato da salvare; non deve essere null
     * @throws ArchivioException se la scrittura non va a buon fine
     */
    
    void salva(DatiArchivio dati) throws ArchivioException;
}
