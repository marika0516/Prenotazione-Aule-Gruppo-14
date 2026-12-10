package gui;

import java.util.List;
import java.util.Optional;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import model.aule.Aula;
import model.docenti.Docente;
import model.prenotazioni.TipoAttivita;

/**
 * @brief Scheda di inserimento di una prenotazione singola o ricorrente (IU4).
 *
 * Vista passiva collegata da ControllerInserimentoPrenotazione; l'aspetto
 * e' descritto in PannelloNuovaPrenotazione.fxml.
 * Contenuto: menu a tendina per aula (IU4.2) e docente (IU4.3), tipo di
 * attivita' (IU4.4), denominazione (IU4.5), data e ora di inizio e di fine
 * (IU4.6, IU4.7), casella "ricorrente" (IU4.8) che abilita le date di
 * inizio e fine della ricorrenza (IU4.9, IU4.10), pulsanti Conferma
 * (IU4.11) e Annulla. Le date si scelgono dal calendario.
 */
public class PannelloNuovaPrenotazione {

    // Componenti definiti in PannelloNuovaPrenotazione.fxml: i nomi corrispondono agli fx:id
    @FXML private ComboBox<Aula> sceltaAula;
    @FXML private ComboBox<Docente> sceltaDocente;
    @FXML private ComboBox<TipoAttivita> sceltaTipo;
    @FXML private TextField campoDenominazione;
    @FXML private DatePicker dataInizio;
    @FXML private TextField campoOraInizio;
    @FXML private DatePicker dataFine;
    @FXML private TextField campoOraFine;
    @FXML private CheckBox casellaRicorrente;
    @FXML private DatePicker inizioRicorrenza;
    @FXML private DatePicker fineRicorrenza;
    @FXML private Button pulsanteConferma;
    @FXML private Button pulsanteAnnulla;

    /**
     * @brief Prepara il menu dei tipi di attivita'; chiamato da JavaFX dopo il caricamento del file FXML.
     */
    @FXML
    private void initialize() {
        sceltaTipo.getItems().setAll(TipoAttivita.values());
        sceltaTipo.setValue(TipoAttivita.LEZIONE);
    }

    /**
     * @brief Aggiorna le scelte possibili nei menu a tendina di aula e docente.
     *
     * Una scelta gia' fatta viene mantenuta se e' ancora presente.
     *
     * @param aule    le aule registrate
     * @param docenti i docenti registrati
     */
    public void impostaScelte(List<Aula> aule, List<Docente> docenti) {
        Aula aulaScelta = sceltaAula.getValue();
        Docente docenteScelto = sceltaDocente.getValue();
        sceltaAula.getItems().setAll(aule);
        sceltaDocente.getItems().setAll(docenti);
        sceltaAula.setValue(aule.contains(aulaScelta) ? aulaScelta : null);
        sceltaDocente.setValue(docenti.contains(docenteScelto) ? docenteScelto : null);
    }

    /** @brief Aula scelta nel menu. @return l'aula selezionata, o vuoto se nessuna */
    public Optional<Aula> getAula() { return Optional.ofNullable(sceltaAula.getValue()); }

    /** @brief Docente scelto nel menu. @return il docente selezionato, o vuoto se nessuno */
    public Optional<Docente> getDocente() { return Optional.ofNullable(sceltaDocente.getValue()); }

    /** @brief Tipo di attivita' scelto. @return il tipo selezionato */
    public TipoAttivita getTipo() { return sceltaTipo.getValue(); }

    /** @brief Denominazione dell'attivita'. @return il testo digitato */
    public String getDenominazione() { return campoDenominazione.getText(); }

    /** @brief Data di inizio, nel formato aaaa-mm-gg. @return la data scelta, stringa vuota se manca */
    public String getDataInizio() { return testoData(dataInizio); }

    /** @brief Ora di inizio, nel formato hh:mm. @return il testo digitato */
    public String getOraInizio() { return campoOraInizio.getText(); }

    /** @brief Data di fine, nel formato aaaa-mm-gg. @return la data scelta, stringa vuota se manca */
    public String getDataFine() { return testoData(dataFine); }

    /** @brief Ora di fine, nel formato hh:mm. @return il testo digitato */
    public String getOraFine() { return campoOraFine.getText(); }

    /** @brief Stato della casella "ricorrente". @return true se la prenotazione e' ricorrente */
    public boolean isRicorrente() { return casellaRicorrente.isSelected(); }

    /** @brief Data iniziale della ricorrenza, nel formato aaaa-mm-gg. @return la data scelta, stringa vuota se manca */
    public String getInizioRicorrenza() { return testoData(inizioRicorrenza); }

    /** @brief Data finale della ricorrenza, nel formato aaaa-mm-gg. @return la data scelta, stringa vuota se manca */
    public String getFineRicorrenza() { return testoData(fineRicorrenza); }

    /**
     * @brief Abilita o disabilita i campi della ricorrenza.
     * @param abilitati true per abilitarli, false per disabilitarli
     */
    public void abilitaCampiRicorrenza(boolean abilitati) {
        inizioRicorrenza.setDisable(!abilitati);
        fineRicorrenza.setDisable(!abilitati);
    }

    /**
     * @brief Svuota il modulo (UC-FI6-19, UC-FI7-12).
     */
    public void svuota() {
        sceltaAula.setValue(null);
        sceltaDocente.setValue(null);
        sceltaTipo.setValue(TipoAttivita.LEZIONE);
        campoDenominazione.clear();
        dataInizio.setValue(null);
        campoOraInizio.clear();
        dataFine.setValue(null);
        campoOraFine.clear();
        casellaRicorrente.setSelected(false);
        inizioRicorrenza.setValue(null);
        fineRicorrenza.setValue(null);
        abilitaCampiRicorrenza(false);
    }

    /** @brief Collega il pulsante Conferma. @param a azione da eseguire */
    public void aggiungiAscoltatoreConferma(Runnable a) { pulsanteConferma.setOnAction(evento -> a.run()); }

    /** @brief Collega il pulsante Annulla. @param a azione da eseguire */
    public void aggiungiAscoltatoreAnnulla(Runnable a) { pulsanteAnnulla.setOnAction(evento -> a.run()); }

    /** @brief Collega il cambio della casella "ricorrente". @param a azione da eseguire */
    public void aggiungiAscoltatoreRicorrente(Runnable a) { casellaRicorrente.setOnAction(evento -> a.run()); }

    /**
     * @brief Converte in testo la data scelta in un calendario.
     * @param campo il calendario da leggere
     * @return la data nel formato aaaa-mm-gg, o una stringa vuota se non e' stata scelta
     */
    private static String testoData(DatePicker campo) {
        return campo.getValue() == null ? "" : campo.getValue().toString();
    }
}