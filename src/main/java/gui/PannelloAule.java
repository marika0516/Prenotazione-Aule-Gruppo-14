package gui;

import java.util.List;
import java.util.Optional;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import model.aule.Aula;

/**
 * @brief Scheda di gestione delle aule (IU1): elenco, modulo, ricerca.
 *
 * Vista passiva: mostra dati e legge i campi, ma non decide nulla.
 * L'aspetto e' descritto in PannelloAule.fxml; le azioni dei pulsanti
 * sono collegate da ControllerAule tramite i metodi aggiungiAscoltatore...().
 *
 * Contenuto: tabella delle aule (IU1.5); modulo con codice, nome,
 * edificio, piano e capienza (IU1.2, IU1.3), con il codice non
 * modificabile in modifica (FI1.9); pulsanti Inserisci, Modifica,
 * Cancella, Annulla (IU1.4); ricerca per nome, codice e capienza
 * minima (IU1.6).
 */
public class PannelloAule {

    // Componenti definiti in PannelloAule.fxml: i nomi corrispondono agli fx:id
    @FXML private TableView<Aula> tabella;
    @FXML private TextField campoRicercaNome;
    @FXML private TextField campoRicercaCodice;
    @FXML private TextField campoRicercaCapienza;
    @FXML private TextField campoCodice;
    @FXML private TextField campoNome;
    @FXML private TextField campoEdificio;
    @FXML private TextField campoPiano;
    @FXML private TextField campoCapienza;
    @FXML private Button pulsanteCerca;
    @FXML private Button pulsanteInserisci;
    @FXML private Button pulsanteModifica;
    @FXML private Button pulsanteCancella;
    @FXML private Button pulsanteAnnulla;

    /**
     * @brief Mostra le aule nella tabella, sostituendo il contenuto precedente.
     * @param aule le aule da mostrare
     */
    public void mostraAule(List<Aula> aule) {
        tabella.getItems().setAll(aule);
        tabella.refresh();
    }

    /**
     * @brief Restituisce l'aula selezionata nella tabella.
     * @return l'aula selezionata, o vuoto se nessuna riga e' selezionata
     */
    public Optional<Aula> getAulaSelezionata() {
        return Optional.ofNullable(tabella.getSelectionModel().getSelectedItem());
    }

    /**
     * @brief Riempie il modulo con i dati di un'aula e blocca il campo codice (FI1.9).
     * @param aula l'aula da modificare
     */
    public void riempiModulo(Aula aula) {
        campoCodice.setText(aula.getCodice());
        campoNome.setText(aula.getNome());
        campoEdificio.setText(aula.getEdificio());
        campoPiano.setText(String.valueOf(aula.getPiano()));
        campoCapienza.setText(String.valueOf(aula.getCapienza()));
        campoCodice.setDisable(true);
    }

    /**
     * @brief Svuota il modulo, toglie la selezione e riabilita il campo codice.
     */
    public void svuotaModulo() {
        tabella.getSelectionModel().clearSelection();
        campoCodice.clear();
        campoNome.clear();
        campoEdificio.clear();
        campoPiano.clear();
        campoCapienza.clear();
        campoCodice.setDisable(false);
    }

    /** @brief Testo del campo codice. @return il codice digitato */
    public String getCodice() { return campoCodice.getText(); }

    /** @brief Testo del campo nome. @return il nome digitato */
    public String getNome() { return campoNome.getText(); }

    /** @brief Testo del campo edificio. @return l'edificio digitato */
    public String getEdificio() { return campoEdificio.getText(); }

    /** @brief Testo del campo piano, da convertire in intero. @return il piano digitato */
    public String getPiano() { return campoPiano.getText(); }

    /** @brief Testo del campo capienza, da convertire in intero. @return la capienza digitata */
    public String getCapienza() { return campoCapienza.getText(); }

    /** @brief Testo della ricerca per nome. @return il nome cercato, vuoto se non usato */
    public String getRicercaNome() { return campoRicercaNome.getText(); }

    /** @brief Testo della ricerca per codice. @return il codice cercato, vuoto se non usato */
    public String getRicercaCodice() { return campoRicercaCodice.getText(); }

    /** @brief Testo della ricerca per capienza minima. @return la capienza cercata, vuota se non usata */
    public String getRicercaCapienza() { return campoRicercaCapienza.getText(); }

    /** @brief Collega il pulsante Inserisci. @param a azione da eseguire */
    public void aggiungiAscoltatoreInserisci(Runnable a) { pulsanteInserisci.setOnAction(evento -> a.run()); }

    /** @brief Collega il pulsante Modifica. @param a azione da eseguire */
    public void aggiungiAscoltatoreModifica(Runnable a) { pulsanteModifica.setOnAction(evento -> a.run()); }

    /** @brief Collega il pulsante Cancella. @param a azione da eseguire */
    public void aggiungiAscoltatoreCancella(Runnable a) { pulsanteCancella.setOnAction(evento -> a.run()); }

    /** @brief Collega il pulsante Annulla del modulo. @param a azione da eseguire */
    public void aggiungiAscoltatoreAnnulla(Runnable a) { pulsanteAnnulla.setOnAction(evento -> a.run()); }

    /** @brief Collega il pulsante Cerca. @param a azione da eseguire */
    public void aggiungiAscoltatoreCerca(Runnable a) { pulsanteCerca.setOnAction(evento -> a.run()); }

    /** @brief Collega la selezione di una riga della tabella. @param a azione da eseguire */
    public void aggiungiAscoltatoreSelezione(Runnable a) {
        tabella.getSelectionModel().selectedItemProperty().addListener((osservato, prima, dopo) -> a.run());
    }
}