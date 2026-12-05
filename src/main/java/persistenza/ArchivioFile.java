/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package persistenza;

import java.nio.file.Path;
import java.util.List;
import model.aule.Aula;
import model.docenti.Docente;
import model.prenotazioni.Prenotazione;

/**
 *
 * @author anton
 */

/**
 * @brief Implementazione dell'Archivio su tre file CSV in una cartella.
 *
 * File e colonne (separatore ';', prima riga di intestazione):
 * - aule.csv: codice; nome; edificio; piano; capienza
 * - docenti.csv: email; nome; cognome
 * - prenotazioni.csv: id; codiceAula; emailDocente; tipo; denominazione;
 *   dataInizio; oraInizio; dataFine; oraFine; idSerie; inizioSerie; fineSerie
 *   (le ultime tre colonne sono vuote per le prenotazioni singole)
 *
 * Le prenotazioni fanno riferimento all'aula tramite il codice (ED1.6) e al
 * docente tramite l'e-mail (ED2.4). Date in formato aaaa-mm-gg, orari hh:mm.
 *
 * Ordine di caricamento: prima aule e docenti, poi le prenotazioni,
 * collegando ogni prenotazione agli stessi oggetti Aula e Docente
 * gia' caricati (ED4.4).
 *
 * Scrittura atomica: ogni file viene scritto in un file temporaneo
 * (es. aule.csv.tmp) che poi sostituisce l'originale; se la scrittura
 * si interrompe, il file precedente resta integro (NF2.3).
 */

public class ArchivioFile implements Archivio{
    /** @brief Nome del file delle aule. */
    public static final String FILE_AULE = "aule.csv";
    /** @brief Nome del file dei docenti. */
    public static final String FILE_DOCENTI = "docenti.csv";
    /** @brief Nome del file delle prenotazioni. */
    public static final String FILE_PRENOTAZIONI = "prenotazioni.csv";
    
    /** @brief Cartella che contiene i tre file. */
    private final Path cartella;
    
    /**
     * @brief Crea un archivio che legge e scrive nella cartella indicata.
     *
     * La cartella non viene toccata finche' non si chiama carica() o salva();
     * se non esiste viene creata al primo salvataggio.
     *
     * @param cartella la cartella che contiene (o conterra') i tre file
     */
    
    public ArchivioFile(Path cartella){
        this.cartella = cartella;
    }
    
    /**
     * @brief Restituisce la cartella in cui l'archivio legge e scrive.
     * @return il percorso della cartella dati
     */
    
    public Path getCartella(){
        return cartella;
    }
    
    /**
     * @brief Carica aule, docenti e prenotazioni dai tre file.
     *
     * Se nessuno dei tre file esiste (primo avvio) restituisce
     * DatiArchivio.vuoto(). Se ne esistono solo alcuni, l'archivio
     * e' considerato incompleto e viene lanciata ArchivioException.
     *
     * @return i dati letti, mai null
     * @throws ArchivioException se i file sono illeggibili, incompleti o corrotti
     */
    
    @Override
    public DatiArchivio carica() throws ArchivioException {
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief Scrive aule, docenti e prenotazioni nei tre file, in modo atomico.
     * @param dati lo stato da salvare
     * @throws ArchivioException se la scrittura di un file fallisce
     */
    @Override
    public void salva(DatiArchivio dati) throws ArchivioException {
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief Legge le aule da aule.csv.
     * @return le aule lette, nell'ordine del file
     * @throws ArchivioException se il file e' illeggibile o una riga non e' valida
     */
    List<Aula> leggiAule() throws ArchivioException {
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief Converte un'aula nei campi di una riga di aule.csv.
     * @param aula l'aula da convertire
     * @return i campi nell'ordine delle colonne
     */
    List<String> campiDi(Aula aula) {
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief Legge i docenti da docenti.csv.
     * @return i docenti letti, nell'ordine del file
     * @throws ArchivioException se il file e' illeggibile o una riga non e' valida
     */
    List<Docente> leggiDocenti() throws ArchivioException{
        throw new UnsupportedOperationException("Da implementare");
    }
    /**
     * @brief Converte un docente nei campi di una riga di docenti.csv.
     * @param docente il docente da convertire
     * @return i campi nell'ordine delle colonne
     */
    
    List<String> campiDi(Docente docente){
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief legge le prenotazioni da prenotazioni.csv e le collega ad aule e docenti gia' caricati, ED4.4.
     * @param aule    le aule già lette da aule.csv, usate per trovare l'aula dal codice
     * @param docenti i docenti già letti da docenti.csv, usati per trovare il docente dall'e-mail
     * @return le prenotazioni lette, nell'ordine del file.
     * @throws ArchivioException se il file è illeggibile, una riga non è valida o un codice aula o un'e-mail non corrisponde a nessuna aula o docente.
     */
    
    List<Prenotazione> leggiPrenotazioni(List<Aula> aule, List<Docente> docenti) throws ArchivioException{
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief Converte una prenotazione nei campi di una riga di prenotazioni.csv.
     *
     * L'aula e il docente sono scritti tramite il codice e l'e-mail. Per le
     * prenotazioni singole i campi idSerie, inizioSerie e fineSerie restano vuoti.
     *
     * @param prenotazione la prenotazione da convertire
     * @return i campi nell'ordine delle colonne
     */
    
    List<String> campiDi(Prenotazione prenotazione){
        throw new UnsupportedOperationException("Da implementare");
    }
    /**
     * @brief Scrive le righe in un file in modo atomico (file temporaneo + rinomina).
     * @param nomeFile nome del file di destinazione nella cartella dell'archivio
     * @param righe    le righe da scrivere, intestazione compresa
     * @throws ArchivioException se la scrittura o la rinomina falliscono
     */
    void scriviAtomico(String nomeFile, List<String> righe) throws ArchivioException {
        throw new UnsupportedOperationException("Da implementare");
    }
}
