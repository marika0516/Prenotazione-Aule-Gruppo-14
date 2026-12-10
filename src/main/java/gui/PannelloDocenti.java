/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import java.util.List;
import java.util.Optional;
import model.docenti.Docente;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.beans.property.SimpleStringProperty;


/**
 * @brief Scheda di gestione dei docenti (IU2): elenco ordinato, modulo, ricerca.
 *
 * Vista passiva collegata da ControllerDocenti. Contenuto: tabella dei
 * docenti ordinata per cognome e nome (IU2.5); modulo con e-mail, nome e
 * cognome (IU2.2, IU2.3); pulsanti Inserisci, Modifica, Cancella, Annulla
 * (IU2.4); ricerca per cognome (IU2.6) e per e-mail (IU2.7).
 */
public class PannelloDocenti {
    /** @brief Tabella dei docenti. */
    @FXML private TableView<Docente> tabella;
    /** @brief Colonna del cognome. */
    @FXML private TableColumn<Docente, String> colonnaCognome;
    /** @brief Colonna del nome. */
    @FXML private TableColumn<Docente, String> colonnaNome;
    /** @brief Colonna dell'e-mail. */
    @FXML private TableColumn<Docente, String> colonnaEmail;
    /** @brief Campi del modulo. */
    @FXML private TextField campoEmail, campoNome, campoCognome;
    /** @brief Campi di ricerca. */
    @FXML private TextField campoRicercaCognome, campoRicercaEmail;
    /** @brief Pulsanti. */
    @FXML private Button pulsanteInserisci, pulsanteModifica, pulsanteCancella,pulsanteAnnulla, pulsanteCercaCognome, pulsanteCercaEmail;

    
    /**
     * @brief Chiamato da FXMLLoader dopo aver creato i componenti: imposta le colonne della tabella.
     */
    @FXML
    private void initialize() {
        colonnaCognome.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCognome()));
        colonnaNome.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNome()));
        colonnaEmail.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEmail()));
    }
    
    /**
     * @brief Mostra i docenti nella tabella, sostituendo il contenuto precedente.
     * @param docenti i docenti da mostrare, gia' ordinati per cognome e nome
     */
    public void mostraDocenti(List<Docente> docenti) {
        tabella.setItems(FXCollections.observableArrayList(docenti));
    }

    /**
     * @brief Restituisce il docente selezionato nella tabella.
     * @return il docente selezionato, o vuoto se nessuna riga e' selezionata
     */
    public Optional<Docente> getDocenteSelezionato() {
        return Optional.ofNullable(tabella.getSelectionModel().getSelectedItem());
    }

    /**
     * @brief Riempie il modulo con i dati di un docente, per la modifica.
     * @param docente il docente da modificare
     */
    public void riempiModulo(Docente docente) {
        campoEmail.setText(docente.getEmail());
        campoNome.setText(docente.getNome());
        campoCognome.setText(docente.getCognome());
    }

    /**
     * @brief Svuota il modulo.
     */
    public void svuotaModulo() {
        campoEmail.clear();
        campoNome.clear();
        campoCognome.clear();
        tabella.getSelectionModel().clearSelection();
    }

    /** @brief Testo del campo e-mail. @return l'e-mail digitata */
    public String getEmail() { 
        return campoEmail.getText();
    }

    /** @brief Testo del campo nome. @return il nome digitato */
    public String getNome() {
        return campoNome.getText();
    }

    /** @brief Testo del campo cognome. @return il cognome digitato */
    public String getCognome() { 
        return campoCognome.getText();
    }

    /** @brief Testo della ricerca per cognome. @return il cognome cercato */
    public String getRicercaCognome() { 
        return campoRicercaCognome.getText();
    }

    /** @brief Testo della ricerca per e-mail. @return l'e-mail cercata */
    public String getRicercaEmail() {
        return campoRicercaEmail.getText();
    }

    /** @brief Collega il pulsante Inserisci. @param a azione da eseguire */
    public void aggiungiAscoltatoreInserisci(Runnable a) { 
        pulsanteInserisci.setOnAction(e -> a.run());
    }

    /** @brief Collega il pulsante Modifica. @param a azione da eseguire */
    public void aggiungiAscoltatoreModifica(Runnable a) {
        pulsanteModifica.setOnAction(e -> a.run());
    }

    /** @brief Collega il pulsante Cancella. @param a azione da eseguire */
    public void aggiungiAscoltatoreCancella(Runnable a) { 
        pulsanteCancella.setOnAction(e -> a.run());
    }

    /** @brief Collega il pulsante Annulla. @param a azione da eseguire */
    public void aggiungiAscoltatoreAnnulla(Runnable a) {
        pulsanteAnnulla.setOnAction(e -> a.run());
    }

    /** @brief Collega il pulsante Cerca per cognome. @param a azione da eseguire */
    public void aggiungiAscoltatoreCercaCognome(Runnable a) {
        pulsanteCercaCognome.setOnAction(e -> a.run());
    }

    /** @brief Collega il pulsante Cerca per e-mail. @param a azione da eseguire */
    public void aggiungiAscoltatoreCercaEmail(Runnable a) { 
        pulsanteCercaEmail.setOnAction(e -> a.run());
    }

    /** @brief Collega la selezione di una riga della tabella. @param a azione da eseguire */
    public void aggiungiAscoltatoreSelezione(Runnable a) {
        tabella.getSelectionModel().selectedItemProperty().addListener((obs, vecchio, nuovo) -> {
            if (nuovo != null) {
                a.run();
            }
        });
    }
    
}
