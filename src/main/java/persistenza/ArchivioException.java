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
 * @brief Errore nella lettura o nella scrittura dell'archivio.
 *
 * E' un'eccezione controllata: chi carica o salva deve gestirla,
 * cosi' la GUI puo' informare l'utente (IU8.2) e non dichiarare
 * completata un'operazione non salvata.
 */
public class ArchivioException extends Exception{
   /**
    * @brief Crea l'eccezione con un messaggio per l'utente.
    * @param messaggio descrizione del problema
    */
    
    public ArchivioException(String messaggio){
        super(messaggio);
    }
    
    /**
     * @brief Crea l'eccezione conservando la causa originale.
     * @param messaggio descrizione del problema
     * @param causa l'eccezione che l'ha provocata, ad esempio una IOException
     */
    
    public ArchivioException(String messaggio, Throwable causa){
        super(messaggio, causa);
    }
}
