/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package persistenza;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.aule.Aula;
import model.docenti.Docente;
import model.prenotazioni.Prenotazione;

/**
 *
 * @author anton
 */
/**
 * @brief Istantanea dei dati scambiati con l'archivio: aule, docenti e prenotazioni.
 *
 * E' il contenitore che l'Archivio restituisce con carica() e riceve con
 * salva(). Cosi' l'archivio non dipende dai gestori: ContestoApplicazione
 * costruisce un DatiArchivio dai gestori prima di salvare, e costruisce i
 * gestori da un DatiArchivio dopo aver caricato.
 *
 * Le liste vengono copiate nel costruttore e restituite non modificabili,
 * quindi un DatiArchivio non cambia dopo essere stato creato.
 */
public class DatiArchivio {

    /** @brief Le aule registrate. */
    private final List<Aula> aule;

    /** @brief I docenti registrati. */
    private final List<Docente> docenti;

    /** @brief Le prenotazioni, collegate agli stessi oggetti Aula e Docente delle liste sopra (ED4.4). */
    private final List<Prenotazione> prenotazioni;

    /**
     * @brief Crea l'istantanea con i dati indicati.
     * @param aule         le aule; non deve essere null
     * @param docenti      i docenti; non deve essere null
     * @param prenotazioni le prenotazioni; non deve essere null
     */
    public DatiArchivio(List<Aula> aule, List<Docente> docenti, List<Prenotazione> prenotazioni) {
        this.aule = Collections.unmodifiableList(new ArrayList<>(aule));
        this.docenti = Collections.unmodifiableList(new ArrayList<>(docenti));
        this.prenotazioni = Collections.unmodifiableList(new ArrayList<>(prenotazioni));
    }

    /**
     * @brief Crea un'istantanea senza dati, usata al primo avvio quando l'archivio non esiste.
     * @return un DatiArchivio con le tre liste vuote
     */
    public static DatiArchivio vuoto() {
        return new DatiArchivio(new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
    }

    /**
     * @brief Restituisce le aule.
     * @return lista non modificabile delle aule
     */
    public List<Aula> getAule() {
        return aule;
    }

    /**
     * @brief Restituisce i docenti.
     * @return lista non modificabile dei docenti
     */
    public List<Docente> getDocenti() {
        return docenti;
    }

    /**
     * @brief Restituisce le prenotazioni.
     * @return lista non modificabile delle prenotazioni
     */
    public List<Prenotazione> getPrenotazioni() {
        return prenotazioni;
    }
}
