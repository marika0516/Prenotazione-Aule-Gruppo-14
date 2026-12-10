/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package persistenza;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.aule.Aula;
import model.aule.DatiAulaNonValidiException;
import model.docenti.DatiDocenteNonValidiException;
import model.docenti.Docente;
import model.prenotazioni.DatiPrenotazioneNonValidiException;
import model.prenotazioni.Prenotazione;
import model.prenotazioni.Ricorrenza;
import model.prenotazioni.TipoAttivita;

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
    
    /** @brief Intestazione di aule.csv. */
    static final List<String> INTESTAZIONE_AULE = Arrays.asList("codice", "nome", "edificio", "piano", "capienza");
    /** @brief Intestazione di docenti.csv. */
    static final List<String> INTESTAZIONE_DOCENTI = Arrays.asList("email", "nome", "cognome");
    /** @brief Intestazione di prenotazioni.csv. */
    static final List<String> INTESTAZIONE_PRENOTAZIONI = Arrays.asList("id", "codiceAula", "emailDocente", "tipo", "denominazione", "dataInizio", "oraInizio", "dataFine", "oraFine", "idSerie", "inizioSerie", "fineSerie");
    
    /** @brief Formato degli orari nei file (hh:mm). */
    static final DateTimeFormatter FORMATO_ORA = DateTimeFormatter.ofPattern("HH:mm");
    /** @brief Estensione del file temporaneo usato dalla scrittura atomica. */
    private static final String ESTENSIONE_TEMPORANEA = ".tmp";
    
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
        int fileEsistenti = 0;
        for(String nomeFile : Arrays.asList(FILE_AULE, FILE_DOCENTI, FILE_PRENOTAZIONI)){
            if(Files.exists(cartella.resolve(nomeFile))){
                fileEsistenti++;
            }
        }
        if(fileEsistenti == 0){
            return DatiArchivio.vuoto();
        }
        if(fileEsistenti < 3){
            throw new ArchivioException("Archivio incompleto nella cartella " + cartella + ": servono " + FILE_AULE + ", " + FILE_DOCENTI + " e " + FILE_PRENOTAZIONI);
        }
        List<Aula> aule = leggiAule();
        List<Docente> docenti = leggiDocenti();
        List<Prenotazione> prenotazioni = leggiPrenotazioni(aule, docenti);
        return new DatiArchivio(aule, docenti, prenotazioni);
    }
    
    /**
     * @brief Scrive aule, docenti e prenotazioni nei tre file, in modo atomico.
     * @param dati lo stato da salvare
     * @throws ArchivioException se la scrittura di un file fallisce
     */
    @Override
    public void salva(DatiArchivio dati) throws ArchivioException {
        List<String> righeAule = new ArrayList<>();
        righeAule.add(FormatoCsv.unisci(INTESTAZIONE_AULE));
        for(Aula aula : dati.getAule()){
            righeAule.add(FormatoCsv.unisci(campiDi(aula)));
        }
        List<String> righeDocenti = new ArrayList<>();
        righeDocenti.add(FormatoCsv.unisci(INTESTAZIONE_DOCENTI));
        for(Docente docente : dati.getDocenti()){
            righeDocenti.add(FormatoCsv.unisci(campiDi(docente)));
        }
        List<String> righePrenotazioni = new ArrayList<>();
        righePrenotazioni.add(FormatoCsv.unisci(INTESTAZIONE_PRENOTAZIONI));
        for(Prenotazione prenotazione : dati.getPrenotazioni()){
            righePrenotazioni.add(FormatoCsv.unisci(campiDi(prenotazione)));
        }
        scriviAtomico(FILE_AULE, righeAule);
        scriviAtomico(FILE_DOCENTI, righeDocenti);
        scriviAtomico(FILE_PRENOTAZIONI, righePrenotazioni);
    }
    
    /**
     * @brief Legge le aule da aule.csv.
     * @return le aule lette, nell'ordine del file
     * @throws ArchivioException se il file e' illeggibile o una riga non e' valida
     */
    List<Aula> leggiAule() throws ArchivioException {
        List<Aula> aule = new ArrayList<>();
        List<List<String>> righe = leggiRighe(FILE_AULE, INTESTAZIONE_AULE.size());
        for (int i = 0; i < righe.size(); i++) {
            List<String> campi = righe.get(i);
            try {
                aule.add(new Aula(campi.get(0), campi.get(1), campi.get(2),
                        Integer.parseInt(campi.get(3)), Integer.parseInt(campi.get(4))));
            } catch (DatiAulaNonValidiException | NumberFormatException e) {
                throw rigaNonValida(FILE_AULE, i, e);
            }
        }
        return aule;
    }
    
    /**
     * @brief Converte un'aula nei campi di una riga di aule.csv.
     * @param aula l'aula da convertire
     * @return i campi nell'ordine delle colonne
     */
    List<String> campiDi(Aula aula) {
        return Arrays.asList(
                aula.getCodice(),
                aula.getNome(),
                aula.getEdificio(),
                String.valueOf(aula.getPiano()),
                String.valueOf(aula.getCapienza()));
    }
    
    /**
     * @brief Legge i docenti da docenti.csv.
     * @return i docenti letti, nell'ordine del file
     * @throws ArchivioException se il file e' illeggibile o una riga non e' valida
     */
    List<Docente> leggiDocenti() throws ArchivioException{
        List<Docente> docenti = new ArrayList<>();
        List<List<String>> righe = leggiRighe(FILE_DOCENTI, INTESTAZIONE_DOCENTI.size());
        for (int i = 0; i < righe.size(); i++) {
            List<String> campi = righe.get(i);
            try {
                docenti.add(new Docente(campi.get(0), campi.get(1), campi.get(2)));
            } catch (DatiDocenteNonValidiException e) {
                throw rigaNonValida(FILE_DOCENTI, i, e);
            }
        }
        return docenti;
    }
    /**
     * @brief Converte un docente nei campi di una riga di docenti.csv.
     * @param docente il docente da convertire
     * @return i campi nell'ordine delle colonne
     */
    
    List<String> campiDi(Docente docente){
       return Arrays.asList(
                docente.getEmail(),
                docente.getNome(),
                docente.getCognome()); 
    }
    
    /**
     * @brief legge le prenotazioni da prenotazioni.csv e le collega ad aule e docenti gia' caricati, ED4.4.
     * @param aule    le aule già lette da aule.csv, usate per trovare l'aula dal codice
     * @param docenti i docenti già letti da docenti.csv, usati per trovare il docente dall'e-mail
     * @return le prenotazioni lette, nell'ordine del file.
     * @throws ArchivioException se il file è illeggibile, una riga non è valida o un codice aula o un'e-mail non corrisponde a nessuna aula o docente.
     */
    
    List<Prenotazione> leggiPrenotazioni(List<Aula> aule, List<Docente> docenti) throws ArchivioException{
        Map<String, Aula> aulePerCodice = new HashMap<>();
        for (Aula aula : aule) {
            aulePerCodice.put(aula.getCodice(), aula);
        }
        Map<String, Docente> docentiPerEmail = new HashMap<>();
        for (Docente docente : docenti) {
            docentiPerEmail.put(docente.getEmail(), docente);
        }
        Map<String, Ricorrenza> seriePerId = new HashMap<>();

        List<Prenotazione> prenotazioni = new ArrayList<>();
        List<List<String>> righe = leggiRighe(FILE_PRENOTAZIONI, INTESTAZIONE_PRENOTAZIONI.size());
        for (int i = 0; i < righe.size(); i++) {
            List<String> campi = righe.get(i);
            Aula aula = aulePerCodice.get(campi.get(1));
            if (aula == null) {
                throw new ArchivioException(posizione(FILE_PRENOTAZIONI, i)
                        + ": nessuna aula con codice " + campi.get(1));
            }
            Docente docente = docentiPerEmail.get(campi.get(2));
            if (docente == null) {
                throw new ArchivioException(posizione(FILE_PRENOTAZIONI, i)
                        + ": nessun docente con e-mail " + campi.get(2));
            }
            try {
                TipoAttivita tipo = TipoAttivita.valueOf(campi.get(3));
                LocalDateTime inizio = LocalDateTime.of(
                        LocalDate.parse(campi.get(5)), LocalTime.parse(campi.get(6), FORMATO_ORA));
                LocalDateTime fine = LocalDateTime.of(
                        LocalDate.parse(campi.get(7)), LocalTime.parse(campi.get(8), FORMATO_ORA));
                Ricorrenza ricorrenza = null;
                String idSerie = campi.get(9);
                if (!idSerie.isEmpty()) {
                    ricorrenza = seriePerId.get(idSerie);
                    if (ricorrenza == null) {
                        ricorrenza = new Ricorrenza(idSerie,
                                LocalDate.parse(campi.get(10)), LocalDate.parse(campi.get(11)));
                        seriePerId.put(idSerie, ricorrenza);
                    }
                }
                prenotazioni.add(new Prenotazione(campi.get(0), aula, docente, tipo,
                        campi.get(4), inizio, fine, ricorrenza));
            } catch (DatiPrenotazioneNonValidiException | DateTimeParseException | IllegalArgumentException e) {
                throw rigaNonValida(FILE_PRENOTAZIONI, i, e);
            }
        }
        return prenotazioni;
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
        List<String> campi = new ArrayList<>(Arrays.asList(
                prenotazione.getId(),
                prenotazione.getAula().getCodice(),
                prenotazione.getDocente().getEmail(),
                prenotazione.getTipo().name(),
                prenotazione.getDenominazione(),
                prenotazione.getInizio().toLocalDate().toString(),
                prenotazione.getInizio().toLocalTime().format(FORMATO_ORA),
                prenotazione.getFine().toLocalDate().toString(),
                prenotazione.getFine().toLocalTime().format(FORMATO_ORA)));
        Ricorrenza ricorrenza = prenotazione.getRicorrenza();
        if (ricorrenza == null) {
            campi.addAll(Arrays.asList("", "", ""));
        } else {
            campi.add(ricorrenza.getIdSerie());
            campi.add(ricorrenza.getDataInizio().toString());
            campi.add(ricorrenza.getDataFine().toString());
        }
        return campi;
    }
    /**
     * @brief Scrive le righe in un file in modo atomico (file temporaneo + rinomina).
     * @param nomeFile nome del file di destinazione nella cartella dell'archivio
     * @param righe    le righe da scrivere, intestazione compresa
     * @throws ArchivioException se la scrittura o la rinomina falliscono
     */
    void scriviAtomico(String nomeFile, List<String> righe) throws ArchivioException {
        Path destinazione = cartella.resolve(nomeFile);
        Path temporaneo = cartella.resolve(nomeFile + ESTENSIONE_TEMPORANEA);
        try {
            Files.createDirectories(cartella);
            Files.write(temporaneo, righe, StandardCharsets.UTF_8);
            try {
                Files.move(temporaneo, destinazione,
                        StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporaneo, destinazione, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException e) {
            throw new ArchivioException("Impossibile scrivere il file " + destinazione, e);
        }
    }
        /**
     * @brief Legge un file CSV e lo divide in campi, saltando l'intestazione e le righe vuote.
     * @param nomeFile       nome del file nella cartella dell'archivio
     * @param numeroColonne  numero di campi atteso in ogni riga
     * @return i campi di ogni riga di dati, nell'ordine del file
     * @throws ArchivioException se il file e' illeggibile o una riga ha un numero di campi diverso
     */
    private List<List<String>> leggiRighe(String nomeFile, int numeroColonne) throws ArchivioException {
        List<String> righe;
        try {
            righe = Files.readAllLines(cartella.resolve(nomeFile), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new ArchivioException("Impossibile leggere il file " + cartella.resolve(nomeFile), e);
        }
        List<List<String>> risultato = new ArrayList<>();
        for (int i = 1; i < righe.size(); i++) {
            if (righe.get(i).trim().isEmpty()) {
                continue;
            }
            int numeroRiga = i + 1;
            StringBuilder record = new StringBuilder(righe.get(i));
            while (FormatoCsv.haVirgoletteAperte(record.toString()) && i + 1 < righe.size()) {
                i++;
                record.append('\n').append(righe.get(i));
            }
            List<String> campi;
            try {
                campi = FormatoCsv.dividi(record.toString());
            } catch (IllegalArgumentException e) {
                throw new ArchivioException(nomeFile + ", riga " + numeroRiga + ": " + e.getMessage(), e);
            }
            if (campi.size() != numeroColonne) {
                throw new ArchivioException(nomeFile + ", riga " + numeroRiga + ": attesi "
                        + numeroColonne + " campi, trovati " + campi.size());
            }
            risultato.add(campi);
        }
        return risultato;
    }

    /**
     * @brief Descrive la posizione di una riga di dati, per i messaggi d'errore.
     * @param nomeFile nome del file
     * @param indice   posizione della riga tra le righe di dati (da 0)
     * @return una descrizione come "aule.csv, riga di dati 3"
     */
    private static String posizione(String nomeFile, int indice) {
        return nomeFile + ", riga di dati " + (indice + 1);
    }

    /**
     * @brief Crea l'eccezione per una riga con dati non validi.
     * @param nomeFile nome del file
     * @param indice   posizione della riga tra le righe di dati (da 0)
     * @param causa    l'errore che ha reso la riga non valida
     * @return l'eccezione da lanciare
     */
    private static ArchivioException rigaNonValida(String nomeFile, int indice, Exception causa) {
        return new ArchivioException(posizione(nomeFile, indice) + ": " + causa.getMessage(), causa);
    }
}
