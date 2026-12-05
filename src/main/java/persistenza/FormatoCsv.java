/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package persistenza;

import java.util.List;

/**
 *
 * @author anton
 */

/**
 * @brief Conversione tra una riga di testo e i suoi campi, nel formato CSV dell'archivio.
 *
 * Il separatore e' il punto e virgola. Un campo che contiene il separatore,
 * le virgolette o un a capo viene racchiuso tra virgolette, e le virgolette
 * interne vengono raddoppiate.
 *
 * Classe separata da ArchivioFile per alta coesione: ArchivioFile sa quali
 * dati scrivere, FormatoCsv sa come codificarli.
 */

public class FormatoCsv {
    /**Carattere che separa i campi di una riga.*/
    public static final char SEPARATORE = ';';
    
    /**
     * @brief Costruttore privato: classe di sola utilità', non istanziabile. *
     */
    
    private FormatoCsv(){
        
    }
        /**
     * @brief Unisce i campi in una riga CSV, applicando le virgolette dove serve.
     * @param campi i valori da scrivere, nell'ordine delle colonne;
     *              null viene scritto come campo vuoto
     * @return la riga CSV, senza carattere di fine riga
     */
        public static String unisci(List<String> campi){
            throw new UnsupportedOperationException("Da implementare");
        }
        /**
     * @brief Divide una riga CSV nei suoi campi, togliendo le virgolette.
     * @param riga la riga letta dal file, senza carattere di fine riga
     * @return i campi della riga, nell'ordine delle colonne
     * @throws IllegalArgumentException se la riga ha virgolette non chiuse
     */
    public static List<String> dividi(String riga){
        throw new UnsupportedOperationException("Da implementare");
    }
}
