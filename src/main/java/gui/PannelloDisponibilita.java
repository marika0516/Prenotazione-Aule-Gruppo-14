package gui;

import java.util.List;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import model.aule.Aula;

/**
 * @brief Scheda di ricerca delle aule disponibili (IU3).
 *
 * Vista passiva collegata da ControllerInserimentoPrenotazione.
 * Contenuto: campo data (IU3.2), ora di inizio e di fine (IU3.3),
 * pulsanti Cerca e Annulla, elenco delle aule libere (IU3.4) con
 * messaggio quando non ce ne sono (IU3.5).
 * I componenti sono definiti in PannelloDisponibilita.fxml.
 */
public class PannelloDisponibilita {

    /** @brief Calendario per scegliere la data (IU3.2). */
    @FXML private DatePicker campoData;
    /** @brief Campo dell'ora di inizio (hh:mm). */
    @FXML private TextField campoOraInizio;
    /** @brief Campo dell'ora di fine (hh:mm). */
    @FXML private TextField campoOraFine;
    /** @brief Pulsanti Cerca e Annulla. */
    @FXML private Button pulsanteCerca, pulsanteAnnulla;
    /** @brief Elenco delle aule libere. */
    @FXML private ListView<Aula> elencoAule;
    /** @brief Messaggio "nessuna aula disponibile". */
    @FXML private Label messaggio;

    /** @brief Data scelta nel calendario, nel formato aaaa-mm-gg. @return la data, o una stringa vuota se non e' stata scelta */
    public String getData() { return campoData.getValue() == null ? "" : campoData.getValue().toString(); }

    /** @brief Testo dell'ora di inizio, nel formato hh:mm. @return l'ora digitata */
    public String getOraInizio() { return campoOraInizio.getText(); }

    /** @brief Testo dell'ora di fine, nel formato hh:mm. @return l'ora digitata */
    public String getOraFine() { return campoOraFine.getText(); }

    /**
     * @brief Mostra le aule disponibili nell'intervallo cercato (IU3.4).
     * @param aule le aule libere
     */
    public void mostraAuleDisponibili(List<Aula> aule) {
        messaggio.setText("");
        elencoAule.setItems(FXCollections.observableArrayList(aule));
    }

    /**
     * @brief Mostra il messaggio "nessuna aula disponibile" (IU3.5).
     */
    public void mostraNessunRisultato() {
        elencoAule.getItems().clear();
        messaggio.setText("Nessuna aula disponibile nell'intervallo indicato");
    }

    /**
     * @brief Svuota campi, elenco e messaggio.
     */
    public void svuota() {
        campoData.setValue(null);
        campoOraInizio.clear();
        campoOraFine.clear();
        elencoAule.getItems().clear();
        messaggio.setText("");
    }

    /** @brief Collega il pulsante Cerca. @param a azione da eseguire */
    public void aggiungiAscoltatoreCerca(Runnable a) { pulsanteCerca.setOnAction(e -> a.run()); }

    /** @brief Collega il pulsante Annulla. @param a azione da eseguire */
    public void aggiungiAscoltatoreAnnulla(Runnable a) { pulsanteAnnulla.setOnAction(e -> a.run()); }
}