package gui;

import it.gruppo14.ContestoApplicazione;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import model.aule.Aula;
import model.docenti.Docente;
import model.prenotazioni.Conflitto;
import model.prenotazioni.ConflittoPrenotazioneException;
import model.prenotazioni.DatiPrenotazioneNonValidiException;
import model.prenotazioni.Prenotazione;
import model.prenotazioni.TipoConflitto;
import persistenza.ArchivioException;

/**
 * @brief Collega PannelloNuovaPrenotazione e PannelloDisponibilita al GestorePrenotazioni (BF5, BF6, BF7).
 *
 * Legge i campi dalle viste, converte date (aaaa-mm-gg) e orari (hh:mm) in
 * LocalDate e LocalDateTime, chiama il GestorePrenotazioni, salva tramite
 * il contesto e aggiorna le viste. Non contiene regole di dominio: il
 * controllo delle sovrapposizioni e la generazione della serie settimanale
 * restano nel GestorePrenotazioni.
 *
 * Gestione degli errori:
 * - data o ora in formato errato: Notificatore.datiNonValidi
 * - DatiPrenotazioneNonValidiException (campi mancanti, fine non successiva
 *   all'inizio, date di ricorrenza errate): Notificatore.datiNonValidi
 * - ConflittoPrenotazioneException (sovrapposizione con la stessa aula o lo
 *   stesso docente, FI6.15, FI7.9): Notificatore.sovrapposizione, indicando
 *   le prenotazioni in conflitto ottenute con getConflitti()
 * - ArchivioException (salvataggio fallito): Notificatore.errore, e
 *   l'operazione non viene dichiarata completata
 *
 * @author mcava
 */
public class ControllerInserimentoPrenotazione {

    /** @brief La scheda di inserimento di una prenotazione. */
    private final PannelloNuovaPrenotazione vistaInserimento;
    /** @brief Per i messaggi all'utente. */
    private final Notificatore notificatore;
    /** @brief Gestori e archivio. */
    private final ContestoApplicazione contesto;
    /** @brief La scheda di ricerca delle aule disponibili. */
    private final PannelloDisponibilita vistaDisponibilita;

    /**
     * @brief Crea il controller.
     * @param vistaInserimento   il pannello di inserimento della prenotazione
     * @param vistaDisponibilita il pannello di ricerca delle aule disponibili
     * @param contesto           gestori e archivio
     * @param notificatore       per i messaggi all'utente
     */
    public ControllerInserimentoPrenotazione(PannelloNuovaPrenotazione vistaInserimento, PannelloDisponibilita vistaDisponibilita, ContestoApplicazione contesto, Notificatore notificatore) {
        this.vistaInserimento = vistaInserimento;
        this.vistaDisponibilita = vistaDisponibilita;
        this.contesto = contesto;
        this.notificatore = notificatore;
    }

    /**
     * @brief Collega i pulsanti delle due viste ai metodi del controller e carica aule e docenti nei menu.
     */
    public void inizializza() {
        vistaDisponibilita.aggiungiAscoltatoreCerca(this::cercaDisponibili);
        vistaDisponibilita.aggiungiAscoltatoreAnnulla(this::annullaRicerca);
        vistaInserimento.aggiungiAscoltatoreConferma(this::conferma);
        vistaInserimento.aggiungiAscoltatoreAnnulla(this::annullaInserimento);
        vistaInserimento.aggiungiAscoltatoreRicorrente(this::cambiaRicorrente);
        aggiornaScelte();
        cambiaRicorrente();
    }

    /**
     * @brief Aggiorna i menu a tendina di aula e docente con i dati attuali.
     *
     * Va richiamato quando si apre la scheda, perche' nel frattempo aule e
     * docenti potrebbero essere stati inseriti o cancellati. Usa
     * GestoreAule.elenco() e GestoreDocenti.elenco().
     */
    public void aggiornaScelte() {
        vistaInserimento.impostaScelte(contesto.getGestoreAule().elenco(),
                                       contesto.getGestoreDocenti().elenco());
    }

    /**
     * @brief Cerca le aule libere nella data e nella fascia oraria indicate (FI5.1-FI5.7, UC-FI5).
     *
     * Usa GestorePrenotazioni.auleDisponibili(inizio, fine, aule). Se non ci
     * sono aule libere chiama PannelloDisponibilita.mostraNessunRisultato() (IU3.5).
     */
    void cercaDisponibili() {
        try {
            LocalDate data = LocalDate.parse(vistaDisponibilita.getData().trim());
            LocalDateTime inizio = data.atTime(LocalTime.parse(vistaDisponibilita.getOraInizio().trim()));
            LocalDateTime fine = data.atTime(LocalTime.parse(vistaDisponibilita.getOraFine().trim()));
            if (!fine.isAfter(inizio)) {
                notificatore.datiNonValidi("L'ora di fine deve essere successiva all'ora di inizio");
                return;
            }
            List<Aula> libere = contesto.getGestorePrenotazioni()
                    .auleDisponibili(inizio, fine, contesto.getGestoreAule().elenco());
            if (libere.isEmpty()) {
                vistaDisponibilita.mostraNessunRisultato();
            } else {
                vistaDisponibilita.mostraAuleDisponibili(libere);
            }
        } catch (DateTimeParseException e) {
            notificatore.datiNonValidi("Data (aaaa-mm-gg) o ora (hh:mm) in formato non valido");
        }
    }

    /**
     * @brief Svuota la ricerca delle aule disponibili (UC-FI5-7).
     */
    void annullaRicerca() {
        vistaDisponibilita.svuota();
    }

    /**
     * @brief Inserisce la prenotazione con i dati del modulo e salva.
     *
     * Se la casella "ricorrente" non e' selezionata usa
     * GestorePrenotazioni.inserisciSingola(...) (FI6); altrimenti usa
     * GestorePrenotazioni.inserisciRicorrente(...) (FI7), passando come
     * dataTermine la data di fine della ricorrenza. Una serie viene inserita
     * solo se nessuna occorrenza si sovrappone ad altre prenotazioni.
     * La data "Ripeti dal" deve coincidere con la data di inizio.
     */
    void conferma() {
        Aula aula = vistaInserimento.getAula().orElse(null);
        Docente docente = vistaInserimento.getDocente().orElse(null);
        if (aula == null || docente == null) {
            notificatore.datiNonValidi("Scegli un'aula e un docente");
            return;
        }
        try {
            LocalDateTime inizio = LocalDate.parse(vistaInserimento.getDataInizio().trim())
                    .atTime(LocalTime.parse(vistaInserimento.getOraInizio().trim()));
            LocalDateTime fine = LocalDate.parse(vistaInserimento.getDataFine().trim())
                    .atTime(LocalTime.parse(vistaInserimento.getOraFine().trim()));

            if (vistaInserimento.isRicorrente()) {
                LocalDate ripetiDal = LocalDate.parse(vistaInserimento.getInizioRicorrenza().trim());
                if (!ripetiDal.equals(inizio.toLocalDate())) {
                    notificatore.datiNonValidi("La data \"Ripeti dal\" deve coincidere con la data di inizio della prenotazione");
                    return;
                }
                LocalDate dataTermine = LocalDate.parse(vistaInserimento.getFineRicorrenza().trim());
                if (!notificatore.chiediConferma("Confermare la serie \"" + vistaInserimento.getDenominazione()
                        + "\" in aula " + aula.getCodice() + ", ogni settimana dal "
                        + inizio.toLocalDate() + " al " + dataTermine + "?")) {
                    return;
                }
                int quante = contesto.getGestorePrenotazioni().inserisciRicorrente(aula, docente,
                        vistaInserimento.getTipo(), vistaInserimento.getDenominazione(),
                        inizio, fine, dataTermine).size();
                contesto.salva();
                notificatore.conferma("Serie inserita: " + quante + " prenotazioni");
            } else {
                    if (!notificatore.chiediConferma("Confermare la prenotazione \"" + vistaInserimento.getDenominazione()
                        + "\" in aula " + aula.getCodice() + " il " + inizio.toLocalDate()
                        + " alle " + inizio.toLocalTime() + "?")) {
                    return;
                }
                contesto.getGestorePrenotazioni().inserisciSingola(aula, docente,
                        vistaInserimento.getTipo(), vistaInserimento.getDenominazione(),
                        inizio, fine);
                contesto.salva();
                notificatore.conferma("Prenotazione inserita");
            }
            vistaInserimento.svuota();
            cambiaRicorrente();
        } catch (DateTimeParseException e) {
            notificatore.datiNonValidi("Date (aaaa-mm-gg) o orari (hh:mm) in formato non valido");
        } catch (DatiPrenotazioneNonValidiException e) {
            notificatore.datiNonValidi(e.getMessage());
        } catch (ConflittoPrenotazioneException e) {
            notificatore.sovrapposizione(descriviConflitti(e.getConflitti()));
        } catch (ArchivioException e) {
            notificatore.errore(e.getMessage());
        }
    }

    /**
     * @brief Svuota il modulo senza inserire nulla (UC-FI6-19, UC-FI7-12).
     */
    void annullaInserimento() {
        vistaInserimento.svuota();
        cambiaRicorrente();
    }

    /**
     * @brief Abilita o disabilita i campi della ricorrenza secondo la casella "ricorrente" (IU4.8-IU4.10).
     */
    void cambiaRicorrente() {
        vistaInserimento.abilitaCampiRicorrenza(vistaInserimento.isRicorrente());
    }

     /**
     * @brief Costruisce il testo che descrive le prenotazioni in conflitto.
     * @param conflitti i conflitti restituiti da ConflittoPrenotazioneException.getConflitti()
     * @return una riga per ogni prenotazione in conflitto, con aula, docente, orario e motivo
     */
    private String descriviConflitti(List<Conflitto> conflitti) {
        StringBuilder testo = new StringBuilder();
        for (Conflitto c : conflitti) {
            Prenotazione p = c.getPrenotazioneEsistente();
            testo.append("- ").append(p.getDenominazione())
                 .append(", aula ").append(p.getAula().getCodice())
                 .append(", ").append(p.getDocente().getCognome())
                 .append(", ").append(p.getInizio().toLocalDate())
                 .append(" ").append(p.getInizio().toLocalTime())
                 .append("-").append(p.getFine().toLocalTime())
                 .append(" (").append(c.getTipo() == TipoConflitto.AULA ? "stessa aula" : "stesso docente")
                 .append(")\n");
        }
        return testo.toString();
    }
}