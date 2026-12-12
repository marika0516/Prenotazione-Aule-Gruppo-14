package gui;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import model.aule.Aula;
import model.docenti.Docente;
import model.prenotazioni.Prenotazione;

/**
 * @brief Scheda di consultazione, filtraggio e cancellazione delle prenotazioni (IU5, IU6, IU7).
 *
 * Vista passiva collegata da ControllerConsultazionePrenotazioni; l'aspetto
 * e' descritto in PannelloPrenotazioni.fxml.
 * Contenuto: tabella in ordine cronologico (IU5.2, IU5.3); area dei
 * dettagli della prenotazione selezionata (IU5.4); pulsante "Mostra serie"
 * (IU5.5); filtri per aula e docente combinabili e pulsante "Rimuovi
 * filtri" (IU6.1-IU6.4); pulsanti "Cancella prenotazione" e "Cancella
 * future della serie" (IU7.2, IU7.3).
 */
public class PannelloPrenotazioni {

    /** @brief Formato con cui data e ora sono mostrate all'utente. */
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    // Componenti definiti in PannelloPrenotazioni.fxml: i nomi corrispondono agli fx:id
    @FXML private ComboBox<Aula> filtroAula;
    @FXML private ComboBox<Docente> filtroDocente;
    @FXML private Button pulsanteFiltra;
    @FXML private Button pulsanteRimuoviFiltri;
    @FXML private TableView<Prenotazione> tabella;
    @FXML private TableColumn<Prenotazione, String> colonnaInizio;
    @FXML private TableColumn<Prenotazione, String> colonnaFine;
    @FXML private TableColumn<Prenotazione, String> colonnaAula;
    @FXML private TableColumn<Prenotazione, String> colonnaDocente;
    @FXML private TableColumn<Prenotazione, String> colonnaTipo;
    @FXML private TableColumn<Prenotazione, String> colonnaDenominazione;
    @FXML private TableColumn<Prenotazione, String> colonnaSerie;
    @FXML private Label etichettaDettagli;
    @FXML private Button pulsanteMostraSerie;
    @FXML private Button pulsanteCancella;
    @FXML private Button pulsanteCancellaSerie;

    /**
     * @brief Prepara le colonne della tabella; chiamato da JavaFX dopo il caricamento del file FXML.
     */
    @FXML
    private void initialize() {
        impostaColonna(colonnaInizio, p -> p.getInizio().format(FORMATO));
        impostaColonna(colonnaFine, p -> p.getFine().format(FORMATO));
        impostaColonna(colonnaAula, p -> p.getAula().getCodice() + " - " + p.getAula().getNome());
        impostaColonna(colonnaDocente, p -> p.getDocente().getCognome() + " " + p.getDocente().getNome());
        impostaColonna(colonnaTipo, p -> p.getTipo().toString());
        impostaColonna(colonnaDenominazione, p -> p.getDenominazione());
        impostaColonna(colonnaSerie, p -> p.isRicorrente() ? "Ricorrente" : ""); // FI8.6
    }

    /**
     * @brief Mostra le prenotazioni nella tabella, sostituendo il contenuto precedente.
     *
     * Toglie la selezione e svuota l'area dei dettagli.
     *
     * @param prenotazioni le prenotazioni da mostrare, gia' in ordine cronologico
     */
    public void mostraPrenotazioni(List<Prenotazione> prenotazioni) {
        tabella.getSelectionModel().clearSelection();
        tabella.getItems().setAll(prenotazioni);
        etichettaDettagli.setText("");
    }

    /**
     * @brief Mostra i dettagli completi di una prenotazione (IU5.4).
     * @param p la prenotazione selezionata
     */
    public void mostraDettagli(Prenotazione p) {
        etichettaDettagli.setText(
                "Attività: " + p.getDenominazione() + " (" + p.getTipo() + ")\n"
                + "Aula: " + p.getAula() + "\n"
                + "Docente: " + p.getDocente() + "\n"
                + "Inizio: " + p.getInizio().format(FORMATO) + "\n"
                + "Fine: " + p.getFine().format(FORMATO) + "\n"
                + "Ricorrente: " + (p.isRicorrente() ? "sì, ogni settimana" : "no"));
    }

    /**
     * @brief Restituisce la prenotazione selezionata nella tabella.
     * @return la prenotazione selezionata, o vuoto se nessuna riga e' selezionata
     */
    public Optional<Prenotazione> getPrenotazioneSelezionata() {
        return Optional.ofNullable(tabella.getSelectionModel().getSelectedItem());
    }

    /**
     * @brief Aggiorna le scelte dei menu dei filtri.
     *
     * Un filtro gia' scelto viene mantenuto se e' ancora presente.
     *
     * @param aule    le aule registrate
     * @param docenti i docenti registrati
     */
    public void impostaScelteFiltri(List<Aula> aule, List<Docente> docenti) {
        Aula aulaScelta = filtroAula.getValue();
        Docente docenteScelto = filtroDocente.getValue();
        filtroAula.getItems().setAll(aule);
        filtroDocente.getItems().setAll(docenti);
        filtroAula.setValue(aule.contains(aulaScelta) ? aulaScelta : null);
        filtroDocente.setValue(docenti.contains(docenteScelto) ? docenteScelto : null);
    }

    /** @brief Aula scelta nel filtro. @return l'aula, o vuoto se il filtro non e' usato */
    public Optional<Aula> getFiltroAula() { return Optional.ofNullable(filtroAula.getValue()); }

    /** @brief Docente scelto nel filtro. @return il docente, o vuoto se il filtro non e' usato */
    public Optional<Docente> getFiltroDocente() { return Optional.ofNullable(filtroDocente.getValue()); }

    /**
     * @brief Riporta i due filtri su "tutti".
     */
    public void azzeraFiltri() {
        filtroAula.setValue(null);
        filtroDocente.setValue(null);
    }

    /** @brief Collega l'applicazione dei filtri. @param a azione da eseguire */
    public void aggiungiAscoltatoreFiltra(Runnable a) { pulsanteFiltra.setOnAction(evento -> a.run()); }

    /** @brief Collega il pulsante Rimuovi filtri. @param a azione da eseguire */
    public void aggiungiAscoltatoreRimuoviFiltri(Runnable a) { pulsanteRimuoviFiltri.setOnAction(evento -> a.run()); }

    /** @brief Collega il pulsante Mostra serie. @param a azione da eseguire */
    public void aggiungiAscoltatoreMostraSerie(Runnable a) { pulsanteMostraSerie.setOnAction(evento -> a.run()); }

    /** @brief Collega il pulsante Cancella prenotazione. @param a azione da eseguire */
    public void aggiungiAscoltatoreCancella(Runnable a) { pulsanteCancella.setOnAction(evento -> a.run()); }

    /** @brief Collega il pulsante Cancella future della serie. @param a azione da eseguire */
    public void aggiungiAscoltatoreCancellaSerie(Runnable a) { pulsanteCancellaSerie.setOnAction(evento -> a.run()); }

    /** @brief Collega la selezione di una riga della tabella. @param a azione da eseguire */
    public void aggiungiAscoltatoreSelezione(Runnable a) {
        tabella.getSelectionModel().selectedItemProperty().addListener((osservato, prima, dopo) -> a.run());
    }

    /**
     * @brief Stabilisce quale testo mostrare in una colonna della tabella.
     * @param colonna la colonna da preparare
     * @param testo   funzione che ricava il testo da una prenotazione
     */
    private static void impostaColonna(TableColumn<Prenotazione, String> colonna, Function<Prenotazione, String> testo) {
        colonna.setCellValueFactory(riga -> new SimpleStringProperty(testo.apply(riga.getValue())));
    }
}