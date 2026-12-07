/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import it.gruppo14.ContestoApplicazione;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;

/**
 * @brief Finestra principale dell'applicazione: contiene le schede della GUI (IU1-IU7).
 *
 * Schede, nell'ordine: Aule (PannelloAule), Docenti (PannelloDocenti),
 * Disponibilita' (PannelloDisponibilita), Nuova prenotazione
 * (PannelloNuovaPrenotazione), Prenotazioni (PannelloPrenotazioni).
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

public class FinestraPrincipale extends JFrame{
    /** @brief Gestori e archivio, condivisi da tutti i controller. */
    private final ContestoApplicazione contesto;
    /** @brief Contenitore delle schede. */
    private final JTabbedPane schede;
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
    
    /**
     * @brief Crea la finestra, le schede e i controller.
     *
     * Non mostra la finestra: va chiamato setVisible(true) dopo la costruzione.
     *
     * @param contesto gestori e archivio gia' caricati
     */
    
    public FinestraPrincipale(ContestoApplicazione contesto) {
        super("Prenotazione aule");
        this.contesto = contesto;
        this.schede = new JTabbedPane();
        this.pannelloAule = new PannelloAule();
        this.pannelloDocenti = new PannelloDocenti();
        this.pannelloDisponibilita = new PannelloDisponibilita();
        this.pannelloNuovaPrenotazione = new PannelloNuovaPrenotazione();
        this.pannelloPrenotazioni = new PannelloPrenotazioni();
    }
    
    /**
     * @brief Aggiunge le cinque schede al JTabbedPane e lo inserisce nella finestra.
     */
    
    void creaSchede(){
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief Crea il NotificatoreSwing e i quattro controller, e chiama inizializza() su ciascuno.
     */
    
    void collegaController(){
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief Aggiorna i dati della scheda selezionata quando l'utente cambia scheda.
     *
     * Ad esempio, aprendo "Nuova prenotazione" i menu di aule e docenti
     * vengono ricaricati con ControllerInserimentoPrenotazione.aggiornaScelte().
     */
    
    void collegaCambioScheda() {
        throw new UnsupportedOperationException("Da implementare");
    }
    
    /**
     * @brief Gestisce la chiusura della finestra (NF2.3).
     *
     * Se ci sono modifiche non salvate chiede se riprovare il salvataggio
     * con ContestoApplicazione.salva(); se il salvataggio fallisce ancora,
     * chiede se uscire comunque perdendo le modifiche.
     */
    
    void gestisciChiusura(){
        throw new UnsupportedOperationException("Da implementare");
    }
}
