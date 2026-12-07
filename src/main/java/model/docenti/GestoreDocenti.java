package model.docenti;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @brief Gestisce l'insieme dei docenti: inserimento, modifica,
 *        cancellazione ed elenco (FI3.x, FI4.x).
 * @author mcava
 */
public class GestoreDocenti {

    /** @brief Docenti registrati, indicizzati per email. */
    private Map<String, Docente> docenti;

    /** @brief Serve a sapere se un docente ha prenotazioni (FI3.9). */
    private VerificaPrenotazioniDocente verificaPrenotazioni;

    /**
     * @brief Crea un gestore senza docenti.
     * @param verificaPrenotazioni oggetto che verifica le prenotazioni di un docente
     */
    public GestoreDocenti(VerificaPrenotazioniDocente verificaPrenotazioni) {
        this.verificaPrenotazioni = verificaPrenotazioni;
        this.docenti = new HashMap<>();
    }

     /**
     * @brief Inserisce un nuovo docente (FI3.1).
     * @param docente docente da inserire
     * @pre l'email non deve essere già presente (FI3.3)
     * @throws IllegalArgumentException se i dati non sono validi
     * @throws IllegalStateException se l'email è già presente (FI3.3)
     */
    public void inserisci(Docente docente) {
    }

    /**
     * @brief Modifica nome e cognome di un docente (FI3.4, FI3.6, FI3.7).
     * @param email email del docente da modificare
     * @param nome nuovo nome, non vuoto
     * @param cognome nuovo cognome, non vuoto
     */
    public void modifica(String email, String nome, String cognome) {
    }

    /**
     * @brief Cambia l'email di un docente: controlla che la nuova sia unica,
     *        poi aggiorna la chiave nella mappa (FI3.5).
     * @param vecchia email attuale
     * @param nuova nuova email, in formato valido
     * @throws IllegalArgumentException se la nuova email non è valida
     * @throws IllegalStateException se la nuova email è già usata (FI3.5)
     */
    public void modificaEmail(String vecchia, String nuova) {
    }

    /**
     * @brief Cancella un docente (FI3.8).
     * @param email email del docente da cancellare
     * @pre il docente non deve avere prenotazioni (FI3.9)
     * @throws IllegalStateException se il docente ha prenotazioni (FI3.9)
     */
    public void cancella(String email) {
    }

    /**
     * @brief Restituisce il docente con l'email indicata.
     * @param email email del docente
     * @return il docente trovato, oppure null se non esiste
     */
    public Docente getDocente(String email) {
        return docenti.get(email);
    }

    /**
     * @brief Restituisce l'elenco dei docenti, ordinato per cognome e nome (FI4.1-4.3).
     * @return copia della lista dei docenti
     */
    public List<Docente> elenco() {
        return new ArrayList<>(docenti.values());
    }
    
    /**
     * @brief Cerca i docenti il cui cognome contiene
     * il testo indicato (FI4.4, IU2.6).
     * Il confronto non distingue maiuscole e minuscole. Se il testo e' null
     * o vuoto restituisce l'elenco completo.
     *
     * @param cognome testo da cercare nel cognome
     * @return docenti trovati, ordinati per cognome e nome (lista vuota se nessuno)
     */
    public List<Docente> cercaPerCognome(String cognome) {
        throw new UnsupportedOperationException("Da implementare");
    }
    
     /**
     * @brief Sostituisce l'elenco dei docenti con quello indicato.
     *
     * Usato all'avvio da ContestoApplicazione per caricare i docenti
     * letti dall'archivio. Svuota l'elenco attuale e inserisce i
     * docenti ricevuti senza ripetere i controlli fatti in inserimento,
     * perche' si tratta di dati gia' salvati in precedenza.
     *
     * @param elenco docenti da ripristinare (se null o vuoto, l'elenco
     *               risultante e' vuoto)
     */
    public void ripristina(List<Docente> elenco ){
        throw new UnsupportedOperationException("da implementare");
    }
    
}