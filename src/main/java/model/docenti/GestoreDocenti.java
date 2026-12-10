package model.docenti;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Collections;

/**
 * @brief Gestisce l'insieme dei docenti: inserimento, modifica,
 *        cancellazione ed elenco (FI3.x, FI4.x).
 * @author mcava
 */
public class GestoreDocenti {

    /** @brief Docenti registrati, indicizzati per email. */
    private final Map<String, Docente> docenti;

    /** @brief Serve a sapere se un docente ha prenotazioni (FI3.9). */
    private final VerificaPrenotazioniDocente verificaPrenotazioni;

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
     * @throws EmailDuplicataException se l'email e' gia' presente (FI3.3)
     */
    public void inserisci(Docente docente) throws EmailDuplicataException{
        if (docenti.containsKey(docente.getEmail())) {
            throw new EmailDuplicataException("Esiste già un docente con email " + docente.getEmail());
        }
        docenti.put(docente.getEmail(), docente);
    }

    /**
     * @brief Modifica nome e cognome di un docente (FI3.4, FI3.6, FI3.7).
     * @param email email del docente da modificare
     * @param nome nuovo nome, non vuoto
     * @param cognome nuovo cognome, non vuoto
     * @throws DocenteNonTrovatoException se non esiste un docente con questa email
     * @throws DatiDocenteNonValidiException se nome o cognome sono vuoti (FI3.2)
     */
    public void modifica(String email, String nome, String cognome) throws DocenteNonTrovatoException, DatiDocenteNonValidiException{
        Docente d = docenti.get(email);
        if (d == null) {
            throw new DocenteNonTrovatoException("Nessun docente con email " + email);
        }
        new Docente(email, nome, cognome);
        d.setNome(nome);
        d.setCognome(cognome);
    }

    /**
     * @brief Cambia l'email di un docente: controlla che la nuova sia unica,
     *        poi aggiorna la chiave nella mappa (FI3.5).
     * @param vecchia email attuale
     * @param nuova nuova email, in formato valido
     * @throws DocenteNonTrovatoException se non esiste un docente con l'email vecchia
     * @throws DatiDocenteNonValidiException se la nuova email non e' valida (FI3.2)
     * @throws EmailDuplicataException se la nuova email e' gia' usata (FI3.5)
     */
    public void modificaEmail(String vecchia, String nuova) throws DocenteNonTrovatoException, DatiDocenteNonValidiException, EmailDuplicataException{
        Docente d = docenti.get(vecchia);
        if (d == null) {
            throw new DocenteNonTrovatoException("Nessun docente con email " + vecchia);
        }
        if (nuova != null && docenti.containsKey(nuova.trim()) && !nuova.trim().equals(vecchia)) {
            throw new EmailDuplicataException("Esiste già un docente con email " + nuova);
        }
        d.setEmail(nuova);
        docenti.remove(vecchia);
        docenti.put(d.getEmail(), d);
    }

    /**
     * @brief Cancella un docente (FI3.8).
     * @param email email del docente da cancellare
     * @pre il docente non deve avere prenotazioni (FI3.9)
     * @throws DocenteNonTrovatoException se non esiste un docente con questa email
     * @throws DocenteConPrenotazioniException se il docente ha prenotazioni (FI3.9)
     */
    public void cancella(String email) throws DocenteNonTrovatoException, DocenteConPrenotazioniException{
         if (!docenti.containsKey(email)) {
            throw new DocenteNonTrovatoException("Nessun docente con email " + email);
        }
        if (verificaPrenotazioni.haPrenotazioniDocente(email)) {
            throw new DocenteConPrenotazioniException("Il docente " + email + " ha prenotazioni e non può essere cancellato");
        }
        docenti.remove(email);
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
        List<Docente> lista = new ArrayList<>(docenti.values());
        Collections.sort(lista);
        return lista;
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
        List<Docente> risultato = new ArrayList<>();
        for (Docente d : elenco()) {
            if (cognome == null || cognome.trim().isEmpty() || d.getCognome().toLowerCase().contains(cognome.trim().toLowerCase())) {
                risultato.add(d);
            }
        }
        return risultato;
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
        docenti.clear();
        if (elenco != null) {
            for (Docente d : elenco) {
                docenti.put(d.getEmail(), d);
            }
        }
    }
    
}