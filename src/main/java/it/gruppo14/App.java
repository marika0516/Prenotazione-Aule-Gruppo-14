package it.gruppo14;

import gui.FinestraPrincipale;
import gui.NotificatoreFX;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import persistenza.ArchivioException;
import persistenza.ArchivioFile;

/**
 * @brief Punto di avvio dell'applicazione di prenotazione delle aule.
 *
 * Crea l'archivio su file, carica i dati con ContestoApplicazione.avvia()
 * e apre la FinestraPrincipale. Se l'archivio esiste ma non puo' essere
 * letto (ArchivioException), mostra un messaggio di errore e non avvia
 * l'applicazione, per non sovrascrivere i dati esistenti (NF2.3).
 */
public class App extends Application {

    /** @brief Cartella in cui vengono salvati aule.csv, docenti.csv e prenotazioni.csv. */
    public static final Path CARTELLA_DATI = Paths.get("dati");

    /**
     * @brief Carica i dati e apre la finestra principale.
     *
     * Viene chiamato da JavaFX, nel thread della GUI, dopo launch().
     *
     * @param stage la finestra creata da JavaFX
     */
    @Override
    public void start(Stage stage) {
        try {
            ContestoApplicazione contesto = ContestoApplicazione.avvia(new ArchivioFile(CARTELLA_DATI));
            new FinestraPrincipale(stage, contesto).mostra();
        } catch (ArchivioException e) {
            new NotificatoreFX(null).errore("Impossibile leggere l'archivio.\n" + e.getMessage());
            Platform.exit();
        } catch (IOException e) {
            new NotificatoreFX(null).errore("Impossibile caricare l'interfaccia.\n" + e.getMessage());
            Platform.exit();
        }
    }

    /**
     * @brief Avvia l'applicazione JavaFX.
     * @param args argomenti da riga di comando, non usati
     */
    public static void main(String[] args) {
        launch(args);
    }
}