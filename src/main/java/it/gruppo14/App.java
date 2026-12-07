package it.gruppo14;

import gui.FinestraPrincipale;
import java.nio.file.Path;
import java.nio.file.Paths;
import persistenza.ArchivioFile;
/**
 * @brief Punto di avvio dell'applicazione di prenotazione delle aule.
 *
 * Crea l'archivio su file, carica i dati con ContestoApplicazione.avvia()
 * e apre la FinestraPrincipale. Se l'archivio esiste ma non puo' essere
 * letto (ArchivioException), mostra un messaggio di errore e non avvia
 * l'applicazione, per non sovrascrivere i dati esistenti (NF2.3).
 */
public class App {
    /** @brief Cartella in cui vengono salvati aule.csv, docenti.csv e prenotazioni.csv. */
    public static final Path
            CARTELLA_DATI = Paths.get("dati");
    /**
     * @brief Costruttore privato: classe di solo avvio, non istanziabile.
     */
    private App(){
        
    }
        /**
     * @brief Avvia l'applicazione.
     *
     * La finestra viene creata nel thread della GUI con
     * SwingUtilities.invokeLater.
     *
     * @param args argomenti da riga di comando, non usati
     */
        public static void main(String[] args){
            throw new UnsupportedOperationException("Da implementare");
        }
}
