package model.prenotazioni;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import model.aule.Aula;
import model.aule.VerificaPrenotazioni;
import model.docenti.Docente;
import model.docenti.VerificaPrenotazioniDocente;
import java.util.UUID;
import java.util.Collections;

/**
 * @brief Gestisce le prenotazioni: inserimento singolo e ricorrente con
 * controllo dei conflitti, ricerca, filtri e cancellazione. Implementa le
 * interfacce di A e B per bloccare la cancellazione di aule e docenti che hanno
 * prenotazioni (FI1.11, FI3.9).
 */
public class GestorePrenotazioni implements VerificaPrenotazioni, VerificaPrenotazioniDocente {

    /**
     * @brief Tutte le prenotazioni registrate.
     */
    private List<Prenotazione> prenotazioni;

    /**
     * @brief Crea un gestore senza prenotazioni.
     */
    public GestorePrenotazioni() {
        this.prenotazioni = new ArrayList<>();
    }

    /**
     * @brief Inserisce una prenotazione singola, dopo aver controllato dati e
     * conflitti (FI6.x).
     * @param aula aula da prenotare
     * @param docente docente che prenota
     * @param tipo tipo di attività
     * @param denominazione denominazione dell'attività
     * @param inizio data e ora di inizio
     * @param fine data e ora di fine, successiva all'inizio
     * @return la prenotazione creata
     */
    public Prenotazione inserisciSingola(Aula aula, Docente docente, TipoAttivita tipo, String denominazione, LocalDateTime inizio, LocalDateTime fine) throws DatiPrenotazioneNonValidiException, ConflittoPrenotazioneException {
        Prenotazione p = new Prenotazione(UUID.randomUUID().toString(), aula, docente, tipo, denominazione, inizio, fine, null);
        List<Conflitto> conflitti = trovaConflitti(p);
        if (!conflitti.isEmpty()) {
            throw new ConflittoPrenotazioneException(conflitti);
        }
        prenotazioni.add(p);
        return p;
    }

    /**
     * @brief Inserisce una serie settimanale fino a dataTermine compresa; se
     * anche una sola occorrenza è in conflitto, non inserisce nulla (FI7.x).
     * @param aula aula da prenotare
     * @param docente docente che prenota
     * @param tipo tipo di attività
     * @param denominazione denominazione dell'attività
     * @param inizio data e ora di inizio della prima occorrenza
     * @param fine data e ora di fine della prima occorrenza
     * @param dataTermine ultima data della serie, compresa
     * @return le prenotazioni create
     */
    public List<Prenotazione> inserisciRicorrente(Aula aula, Docente docente, TipoAttivita tipo, String denominazione, LocalDateTime inizio, LocalDateTime fine, LocalDate dataTermine) throws DatiPrenotazioneNonValidiException, ConflittoPrenotazioneException {
        Ricorrenza serie = new Ricorrenza(UUID.randomUUID().toString(), inizio.toLocalDate(), dataTermine);
        List<Prenotazione> nuove = new ArrayList<>();
        List<Conflitto> conflitti = new ArrayList<>();
        LocalDateTime i = inizio;
        LocalDateTime f = fine;
        while (!i.toLocalDate().isAfter(dataTermine)) {
            Prenotazione p = new Prenotazione(UUID.randomUUID().toString(), aula, docente, tipo, denominazione, i, f, serie);
            conflitti.addAll(trovaConflitti(p));
            nuove.add(p);
            i = i.plusWeeks(1);
            f = f.plusWeeks(1);
        }
        if (!conflitti.isEmpty()) {
            throw new ConflittoPrenotazioneException(conflitti);
        }
        prenotazioni.addAll(nuove);
        return nuove;
    }

    /**
     * @brief Cerca le prenotazioni esistenti che si sovrappongono alla
     * candidata nella stessa aula o con lo stesso docente (FI6.15, FI7.9).
     * @param candidata prenotazione da verificare
     * @return i conflitti trovati (lista vuota se nessuno)
     */
    private List<Conflitto> trovaConflitti(Prenotazione candidata) {
        List<Conflitto> conflitti = new ArrayList<>();
        for (Prenotazione esistente : prenotazioni) {
            if (esistente.siSovrapponeA(candidata)) {
                if (esistente.getAula().getCodice().equals(candidata.getAula().getCodice())) {
                    conflitti.add(new Conflitto(esistente, TipoConflitto.AULA));
                }
                if (esistente.getDocente().getEmail().equals(candidata.getDocente().getEmail())) {
                    conflitti.add(new Conflitto(esistente, TipoConflitto.DOCENTE));
                }
            }
        }
        return conflitti;
    }

    /**
     * @brief Restituisce le aule libere nell'intervallo indicato.
     * @param inizio inizio dell'intervallo
     * @param fine fine dell'intervallo
     * @param aule aule tra cui cercare
     * @return le aule senza prenotazioni sovrapposte
     */
    public List<Aula> auleDisponibili(LocalDateTime inizio, LocalDateTime fine, List<Aula> aule) {
        List<Aula> libere = new ArrayList<>();
        for (Aula a : aule) {
            boolean occupata = false;
            for (Prenotazione p : prenotazioni) {
                if (p.getAula().getCodice().equals(a.getCodice()) && p.getInizio().isBefore(fine) && inizio.isBefore(p.getFine())) {
                    occupata = true;
                    break;
                }
            }
            if (!occupata) {
                libere.add(a);
            }
        }
        return libere;
    }

    /**
     * @brief Elenco di tutte le prenotazioni ordinate per data e ora di inizio.
     * @return copia ordinata della lista
     */
    public List<Prenotazione> elencoOrdinato() {
        List<Prenotazione> copia = new ArrayList<>(prenotazioni);
        Collections.sort(copia);
        return copia;
    }

    /**
     * @brief Restituisce tutte le occorrenze di una serie (FI8.x).
     * @param idSerie identificativo della serie
     * @return le prenotazioni della serie
     */
    public List<Prenotazione> getSerie(String idSerie) {
        List<Prenotazione> risultato = new ArrayList<>();
        for (Prenotazione p : prenotazioni) {
            if (p.isRicorrente() && p.getRicorrenza().getIdSerie().equals(idSerie)) {
                risultato.add(p);
            }
        }
        Collections.sort(risultato);
        return risultato;
    }

    /**
     * @brief Filtra per aula e/o docente; i parametri null vengono ignorati.
     * @param aula aula da filtrare, oppure null
     * @param docente docente da filtrare, oppure null
     * @return le prenotazioni che rispettano i filtri
     */
    public List<Prenotazione> filtra(Aula aula, Docente docente) {
        List<Prenotazione> risultato = new ArrayList<>();
        for (Prenotazione p : elencoOrdinato()) {
            boolean okAula = aula == null || p.getAula().getCodice().equals(aula.getCodice());
            boolean okDocente = docente == null || p.getDocente().getEmail().equals(docente.getEmail());
            if (okAula && okDocente) {
                risultato.add(p);
            }
        }
        return risultato;
    }

    /**
     * @brief Cancella una singola prenotazione.
     * @param prenotazione prenotazione da cancellare
     */
    public void cancella(Prenotazione prenotazione) {
        prenotazioni.remove(prenotazione);
    }

    /**
     * @brief Conta le occorrenze future di una serie, da mostrare nella
     * conferma.
     * @param idSerie identificativo della serie
     * @param da istante da cui contare
     * @return numero di occorrenze future
     */
    public int contaFutureSerie(String idSerie, LocalDateTime da) {
        int n = 0;
        for (Prenotazione p : getSerie(idSerie)) {
            if (!p.getInizio().isBefore(da)) {
                n++;
            }
        }
        return n;
    }

    /**
     * @brief Cancella le occorrenze future di una serie.
     * @param idSerie identificativo della serie
     * @param da istante da cui cancellare
     * @return numero di occorrenze cancellate
     */
    public int cancellaFutureSerie(String idSerie, LocalDateTime da) {
        int n = 0;
        for (Prenotazione p : getSerie(idSerie)) {
            if (!p.getInizio().isBefore(da)) {
                prenotazioni.remove(p);
                n++;
            }
        }
        return n;
    }

    /**
     * @brief Usato da GestoreAule prima di cancellare un'aula (FI1.11).
     * @param codiceAula codice dell'aula
     * @return true se l'aula ha almeno una prenotazione
     */
    @Override
    public boolean haPrenotazioni(String codiceAula) {
        for (Prenotazione p : prenotazioni) {
            if (p.getAula().getCodice().equals(codiceAula)) {
                return true;
            }
        }
        return false;
    }

    /**
     * @brief Usato da GestoreDocenti prima di cancellare un docente (FI3.9).
     * @param email email del docente
     * @return true se il docente ha almeno una prenotazione
     */
    @Override
    public boolean haPrenotazioniDocente(String email) {
        for (Prenotazione p : prenotazioni) {
            if (p.getDocente().getEmail().equals(email)) {
                return true;
            }
        }
        return false;
    }

    /**
     * @brief Ripristina le prenotazioni lette dall'archivio all'avvio (ED4.4).
     *
     * Le prenotazioni vengono aggiunte cosi' come sono, mantenendo id e serie
     * di appartenenza, senza ricontrollare dati e sovrapposizioni: erano gia'
     * state verificate quando sono state inserite la prima volta. Gli id
     * generati dai successivi inserimenti saranno diversi da quelli gia'
     * caricati.
     *
     * Va chiamato una sola volta, subito dopo la creazione del gestore, da
     * ContestoApplicazione.avvia().
     *
     * @param prenotazioni le prenotazioni caricate dall'archivio; non deve
     * essere null
     */
    public void ripristina(List<Prenotazione> prenotazioni) {
        this.prenotazioni.addAll(prenotazioni);
    }
}
