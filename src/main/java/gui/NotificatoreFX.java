package gui;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.Region;
import javafx.stage.Window;

/**
 * @brief Implementazione del Notificatore con finestre di dialogo JavaFX (Alert).
 *
 * I controller usano solo l'interfaccia Notificatore: nei test questa classe
 * puo' essere sostituita da un notificatore finto, senza aprire finestre.
 */
public class NotificatoreFX implements Notificatore {

    /** @brief Finestra su cui centrare i messaggi. */
    private final Window finestraMadre;

    /**
     * @brief Crea il notificatore.
     * @param finestraMadre finestra su cui centrare i messaggi, o null se non esiste ancora
     */
    public NotificatoreFX(Window finestraMadre) {
        this.finestraMadre = finestraMadre;
    }

    /** @brief {@inheritDoc} */
    @Override
    public void conferma(String messaggio) {
        creaAvviso(AlertType.INFORMATION, "Operazione completata", messaggio, ButtonType.OK).showAndWait();
    }

    /** @brief {@inheritDoc} */
    @Override
    public void errore(String messaggio) {
        creaAvviso(AlertType.ERROR, "Errore", messaggio, ButtonType.OK).showAndWait();
    }

    /** @brief {@inheritDoc} */
    @Override
    public void datiNonValidi(String messaggio) {
        creaAvviso(AlertType.WARNING, "Dati non validi", messaggio, ButtonType.OK).showAndWait();
    }

    /** @brief {@inheritDoc} */
    @Override
    public void sovrapposizione(String messaggio) {
        creaAvviso(AlertType.WARNING, "Prenotazione non possibile", messaggio, ButtonType.OK).showAndWait();
    }

    /** @brief {@inheritDoc} */
    @Override
    public boolean chiediConferma(String domanda) {
        return creaAvviso(AlertType.CONFIRMATION, "Conferma", domanda, ButtonType.YES, ButtonType.NO)
                .showAndWait().orElse(ButtonType.NO) == ButtonType.YES;
    }

    /**
     * @brief Prepara una finestra di dialogo, senza mostrarla.
     * @param tipo     tipo di avviso, da cui dipende l'icona
     * @param titolo   titolo della finestra
     * @param testo    messaggio per l'utente
     * @param pulsanti pulsanti da mostrare
     * @return la finestra di dialogo pronta
     */
    private Alert creaAvviso(AlertType tipo, String titolo, String testo, ButtonType... pulsanti) {
        Alert avviso = new Alert(tipo, testo, pulsanti);
        avviso.initOwner(finestraMadre);
        avviso.setTitle(titolo);
        avviso.setHeaderText(null);
        avviso.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
        return avviso;
    }
}