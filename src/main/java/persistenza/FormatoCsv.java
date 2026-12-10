/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package persistenza;

import java.util.List;
import java.util.ArrayList;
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
    /**Carattere usato per racchiudere i campi che contengono caratteri speciali.
     */
    private static final char VIRGOLETTE = '"';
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
            StringBuilder riga = new StringBuilder();
            
            for(int i = 0; i < campi.size(); i++){
                if(i > 0){
                    riga.append(SEPARATORE);
                }
                riga.append(proteggi(campi.get(i)));
            }
            return riga.toString();
        }
        /**
     * @brief Prepara un campo per la scrittura: lo racchiude tra virgolette
     *        solo se contiene caratteri speciali, raddoppiando quelle interne.
     * @param campo il valore da scrivere, anche null
     * @return il campo pronto da inserire nella riga
     */
        private static String proteggi(String campo){
            if(campo == null){
                return"";
            }
            boolean serveVirgolette = campo.indexOf(SEPARATORE) >= 0 || campo.indexOf(VIRGOLETTE) >= 0 || campo.indexOf('\n') >= 0 || campo.indexOf('\r') >= 0;
            if(!serveVirgolette){
                return campo;
            }
            return VIRGOLETTE + campo.replace("\"", "\"\"") + VIRGOLETTE;
        }
        /**
     * @brief Divide una riga CSV nei suoi campi, togliendo le virgolette.
     * @param riga la riga letta dal file, senza carattere di fine riga
     * @return i campi della riga, nell'ordine delle colonne
     * @throws IllegalArgumentException se la riga ha virgolette non chiuse
     */
    public static List<String> dividi(String riga) {
        List<String> campi = new ArrayList<>();
        StringBuilder campo = new StringBuilder();
        boolean traVirgolette = false;
        for (int i = 0; i < riga.length(); i++) {
            char c = riga.charAt(i);
            if (traVirgolette) {
                if (c != VIRGOLETTE) {
                    campo.append(c);
                } else if (i + 1 < riga.length() && riga.charAt(i + 1) == VIRGOLETTE) {
                    campo.append(VIRGOLETTE);
                    i++;
                } else {
                    traVirgolette = false;
                }
            } else if (c == VIRGOLETTE) {
                traVirgolette = true;
            } else if (c == SEPARATORE) {
                campi.add(campo.toString());
                campo.setLength(0);
            } else {
                campo.append(c);
            }
        }
        if (traVirgolette) {
            throw new IllegalArgumentException("Virgolette non chiuse nella riga: " + riga);
        }
        campi.add(campo.toString());
        return campi;
    }
    
        /**
     * @brief Indica se il testo termina dentro un campo tra virgolette.
     *
     * Succede quando un campo contiene un a capo: la riga CSV continua
     * nella riga successiva del file.
     *
     * @param testo il testo letto finora
     * @return true se le virgolette aperte non sono ancora state chiuse
     */
    static boolean haVirgoletteAperte(String testo) {
        boolean aperte = false;
        for (int i = 0; i < testo.length(); i++) {
            if (testo.charAt(i) == VIRGOLETTE) {
                aperte = !aperte;
            }
        }
        return aperte;
    }
}

