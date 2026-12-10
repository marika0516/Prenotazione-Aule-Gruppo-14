package gui;

import it.gruppo14.ContestoApplicazione;
import model.aule.*;
import persistenza.ArchivioException;




public class ControllerAule {

    private final PannelloAule vista;
    private final ContestoApplicazione contesto;
    private final Notificatore notificatore;

    public ControllerAule(PannelloAule vista, ContestoApplicazione contesto, Notificatore notificatore) {
        this.vista = vista;
        this.contesto = contesto;
        this.notificatore = notificatore;
    }

    public void inizializza() {
        vista.aggiungiAscoltatoreInserisci(this::inserisci);
        vista.aggiungiAscoltatoreModifica(this::modifica);
        vista.aggiungiAscoltatoreCancella(this::cancella);
        vista.aggiungiAscoltatoreAnnulla(this::annulla);
        vista.aggiungiAscoltatoreCerca(this::cerca);
        vista.aggiungiAscoltatoreSelezione(
                () -> vista.getAulaSelezionata().ifPresent(vista::riempiModulo));
        aggiornaElenco();
    }

    void inserisci() {
        try {
            int piano = Integer.parseInt(vista.getPiano().trim());
            int capienza = Integer.parseInt(vista.getCapienza().trim());
            Aula aula = new Aula(vista.getCodice(), vista.getNome(), vista.getEdificio(), piano, capienza);
            contesto.getGestoreAule().inserisci(aula);
            contesto.salva();
            notificatore.conferma("Aula " + aula.getCodice() + " inserita");
            vista.svuotaModulo();
            aggiornaElenco();
        } catch (NumberFormatException e) {
            notificatore.datiNonValidi("Piano e capienza devono essere numeri interi");
        } catch (DatiAulaNonValidiException e) {
            notificatore.datiNonValidi(e.getMessage());
        } catch (CodiceAulaDuplicatoException | ArchivioException e) {
            notificatore.errore(e.getMessage());
        }
    }

    void modifica() {
        if (!vista.getAulaSelezionata().isPresent()) {
            notificatore.errore("Seleziona prima un'aula dalla tabella");
            return;
        }
        String codice = vista.getAulaSelezionata().get().getCodice(); 
        try {
            int piano = Integer.parseInt(vista.getPiano().trim());
            int capienza = Integer.parseInt(vista.getCapienza().trim());
            contesto.getGestoreAule().modifica(codice, vista.getNome(), vista.getEdificio(), piano, capienza);
            contesto.salva();
            notificatore.conferma("Aula " + codice + " modificata");
            vista.svuotaModulo();
            aggiornaElenco();
        } catch (NumberFormatException e) {
            notificatore.datiNonValidi("Piano e capienza devono essere numeri interi");
        } catch (DatiAulaNonValidiException e) {
            notificatore.datiNonValidi(e.getMessage());
        } catch (AulaNonTrovataException | ArchivioException e) {
            notificatore.errore(e.getMessage());
        }
    }

    void cancella() {
        if (!vista.getAulaSelezionata().isPresent()) {
            notificatore.errore("Seleziona prima un'aula dalla tabella");
            return;
        }
        String codice = vista.getAulaSelezionata().get().getCodice();
        if (!notificatore.chiediConferma("Vuoi cancellare l'aula " + codice + "?")) {
            return; // l'utente ha annullato (FI1.12)
        }
        try {
            contesto.getGestoreAule().cancella(codice);
            contesto.salva();
            notificatore.conferma("Aula " + codice + " cancellata");
            vista.svuotaModulo();
            aggiornaElenco();
        } catch (AulaNonTrovataException | AulaConPrenotazioniException | ArchivioException e) {
            notificatore.errore(e.getMessage());
        }
    }

    void annulla() {
        vista.svuotaModulo();
    }

    void cerca() {
        String nome = vuotoANull(vista.getRicercaNome());
        String codice = vuotoANull(vista.getRicercaCodice());
        String testoCapienza = vuotoANull(vista.getRicercaCapienza());
        Integer capienzaMin = null;
        if (testoCapienza != null) {
            try {
                capienzaMin = Integer.parseInt(testoCapienza);
            } catch (NumberFormatException e) {
                notificatore.datiNonValidi("La capienza minima deve essere un numero intero");
                return;
            }
        }
        vista.mostraAule(contesto.getGestoreAule().cerca(nome, codice, capienzaMin));
    }

    void aggiornaElenco() {
        vista.mostraAule(contesto.getGestoreAule().elenco());
    }

    /** @brief Trasforma un testo vuoto o fatto solo di spazi in null (criterio non compilato). */
    private String vuotoANull(String s) {
        return (s == null || s.trim().isEmpty()) ? null : s.trim();
    }
}