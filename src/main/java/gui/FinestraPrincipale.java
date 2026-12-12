package gui;

import it.gruppo14.ContestoApplicazione;
import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;
import persistenza.ArchivioException;

/**
 * @brief Finestra principale dell'applicazione: contiene le schede della GUI (IU1-IU7).
 *
 * Schede, nell'ordine: Aule (PannelloAule), Docenti (PannelloDocenti),
 * Disponibilita' (PannelloDisponibilita), Nuova prenotazione
 * (PannelloNuovaPrenotazione), Prenotazioni (PannelloPrenotazioni).
 * L'aspetto di ogni scheda e' descritto nel file FXML con lo stesso nome.
 *
 * E' il punto in cui vengono creati il Notificatore e i controller
 * (ControllerAule, ControllerDocenti, ControllerInserimentoPrenotazione,
 * ControllerConsultazionePrenotazioni), collegando ogni pannello al
 * proprio controller. La finestra non contiene logica: si limita a
 * mostrare le schede.
 *
 * Quando l'utente passa a una scheda, i controller interessati aggiornano
 * i dati mostrati, cosi' i menu di aule e docenti sono sempre attuali.
 *
 * Alla chiusura, se ContestoApplicazione.haModificheNonSalvate() e' vero,
 * chiede all'utente se riprovare il salvataggio prima di uscire (NF2.3).
 */
public class FinestraPrincipale {

    /** @brief Finestra JavaFX in cui vengono mostrate le schede. */
    private final Stage stage;
    /** @brief Gestori e archivio, condivisi da tutti i controller. */
    private final ContestoApplicazione contesto;
    /** @brief Per i messaggi all'utente. */
    private final Notificatore notificatore;
    /** @brief Contenitore delle schede. */
    private final TabPane schede;
    /** @brief Scheda di gestione delle aule (IU1). */
    private final PannelloAule pannelloAule;
    /** @brief Scheda di gestione dei docenti (IU2). */
    private final PannelloDocenti pannelloDocenti;
    /** @brief Scheda di ricerca delle aule disponibili (IU3). */
    private final PannelloDisponibilita pannelloDisponibilita;
    /** @brief Scheda di inserimento di una prenotazione (IU4). */
    private final PannelloNuovaPrenotazione pannelloNuovaPrenotazione;
    /** @brief Scheda di consultazione delle prenotazioni (IU5-IU7). */
    private final PannelloPrenotazioni pannelloPrenotazioni;
    /** @brief Controller dell'inserimento, aggiornato al cambio di scheda. */
    private ControllerInserimentoPrenotazione controllerInserimento;
    /** @brief Controller della consultazione, aggiornato al cambio di scheda. */
    private ControllerConsultazionePrenotazioni controllerConsultazione;
    /**
     * @brief Crea le schede e prepara la finestra.
     *
     * Non mostra la finestra: va chiamato mostra() dopo la costruzione.
     *
     * @param stage    finestra JavaFX ricevuta da App.start()
     * @param contesto gestori e archivio gia' caricati
     * @throws IOException se un file FXML non puo' essere letto
     */
    public FinestraPrincipale(Stage stage, ContestoApplicazione contesto) throws IOException {
        this.stage = stage;
        this.contesto = contesto;
        this.notificatore = new NotificatoreFX(stage);
        this.schede = new TabPane();
        this.pannelloAule = aggiungiScheda("Aule", "PannelloAule.fxml");
        this.pannelloDocenti = aggiungiScheda("Docenti", "PannelloDocenti.fxml");
        this.pannelloDisponibilita = aggiungiScheda("Disponibilità", "PannelloDisponibilita.fxml");
        this.pannelloNuovaPrenotazione = aggiungiScheda("Nuova prenotazione", "PannelloNuovaPrenotazione.fxml");
        this.pannelloPrenotazioni = aggiungiScheda("Prenotazioni", "PannelloPrenotazioni.fxml");
        stage.setTitle("Prenotazione aule");
        Scene scena = new Scene(schede, 1000, 650);
        scena.getStylesheets().add(FinestraPrincipale.class.getResource("stile.css").toExternalForm());
        stage.setScene(scena);
        collegaController();
        collegaCambioScheda();
        gestisciChiusura();
    }

    /**
     * @brief Mostra la finestra.
     */
    public void mostra() {
        stage.show();
    }

    /**
     * @brief Carica un file FXML e lo aggiunge come nuova scheda.
     * @param titolo   titolo della scheda
     * @param nomeFile nome del file FXML, nella cartella gui delle risorse
     * @return il pannello indicato da fx:controller nel file
     * @throws IOException se il file non puo' essere letto
     */
    private <T> T aggiungiScheda(String titolo, String nomeFile) throws IOException {
        FXMLLoader loader = new FXMLLoader(FinestraPrincipale.class.getResource(nomeFile));
        Parent contenuto = loader.load();
        Tab scheda = new Tab(titolo, contenuto);
        scheda.setClosable(false);
        schede.getTabs().add(scheda);
        return loader.getController();
    }

    /**
     * @brief Crea i quattro controller e chiama inizializza() su ciascuno.
     */
    void collegaController() {
        new ControllerAule(pannelloAule, contesto, notificatore).inizializza();
        new ControllerDocenti(pannelloDocenti, contesto, notificatore).inizializza();
        controllerInserimento = new ControllerInserimentoPrenotazione(
                pannelloNuovaPrenotazione, pannelloDisponibilita, contesto, notificatore);
        controllerInserimento.inizializza();
        controllerConsultazione = new ControllerConsultazionePrenotazioni(
                pannelloPrenotazioni, contesto, notificatore);
        controllerConsultazione.inizializza();
    }

    /**
     * @brief Aggiorna i dati della scheda selezionata quando l'utente cambia scheda.
     *
     * Ad esempio, aprendo "Nuova prenotazione" i menu di aule e docenti
     * vengono ricaricati con ControllerInserimentoPrenotazione.aggiornaScelte().
     */
    void collegaCambioScheda() {
                schede.getSelectionModel().selectedItemProperty().addListener((osservato, prima, dopo) -> {
            controllerInserimento.aggiornaScelte();
            controllerConsultazione.aggiornaElenco();
        });
    }

    /**
     * @brief Gestisce la chiusura della finestra (NF2.3).
     *
     * Se possoChiudere() restituisce false, la richiesta di chiusura
     * viene annullata e la finestra resta aperta.
     */
    void gestisciChiusura() {
        stage.setOnCloseRequest(evento -> {
            if (!possoChiudere()) {
                evento.consume();
            }
        });
    }

    /**
     * @brief Decide se la finestra puo' essere chiusa.
     *
     * Se ci sono modifiche non salvate chiede se riprovare il salvataggio
     * con ContestoApplicazione.salva(); se il salvataggio fallisce ancora,
     * chiede se uscire comunque perdendo le modifiche.
     *
     * @return true se la finestra puo' essere chiusa
     */
    private boolean possoChiudere() {
        if (!contesto.haModificheNonSalvate()) {
            return true;
        }
        if (!notificatore.chiediConferma("Ci sono modifiche non salvate.\nRiprovare il salvataggio?")) {
            return true;
        }
        try {
            contesto.salva();
            return true;
        } catch (ArchivioException e) {
            return notificatore.chiediConferma("Salvataggio non riuscito.\nChiudere comunque perdendo le modifiche?");
        }
    }
}