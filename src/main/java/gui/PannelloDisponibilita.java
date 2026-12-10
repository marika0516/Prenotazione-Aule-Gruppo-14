package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import model.aule.Aula;

/**
 * @brief Scheda di ricerca delle aule disponibili (IU3).
 *
 * Vista passiva collegata da ControllerInserimentoPrenotazione.
 * Contenuto: campo data (IU3.2), ora di inizio e di fine (IU3.3),
 * pulsanti Cerca e Annulla, elenco delle aule libere (IU3.4) con
 * messaggio quando non ce ne sono (IU3.5).
 */
public class PannelloDisponibilita extends JPanel {

    /** @brief Campo della data (aaaa-mm-gg). */
    private final JTextField campoData = new JTextField(10);
    /** @brief Campo dell'ora di inizio (hh:mm). */
    private final JTextField campoOraInizio = new JTextField(5);
    /** @brief Campo dell'ora di fine (hh:mm). */
    private final JTextField campoOraFine = new JTextField(5);
    /** @brief Pulsante che avvia la ricerca. */
    private final JButton pulsanteCerca = new JButton("Cerca");
    /** @brief Pulsante che svuota la ricerca. */
    private final JButton pulsanteAnnulla = new JButton("Annulla");
    /** @brief Contenuto dell'elenco dei risultati. */
    private final DefaultListModel<String> modelloRisultati = new DefaultListModel<>();
    /** @brief Elenco delle aule libere. */
    private final JList<String> listaRisultati = new JList<>(modelloRisultati);
    /** @brief Messaggio mostrato sotto l'elenco. */
    private final JLabel etichettaMessaggio = new JLabel(" ");

    /**
     * @brief Crea il pannello e dispone i componenti.
     */
    public PannelloDisponibilita() {
        super(new BorderLayout(5, 5));

        JPanel criteri = new JPanel(new FlowLayout(FlowLayout.LEFT));
        criteri.add(new JLabel("Data (aaaa-mm-gg):"));
        criteri.add(campoData);
        criteri.add(new JLabel("Dalle (hh:mm):"));
        criteri.add(campoOraInizio);
        criteri.add(new JLabel("Alle (hh:mm):"));
        criteri.add(campoOraFine);
        criteri.add(pulsanteCerca);
        criteri.add(pulsanteAnnulla);

        add(criteri, BorderLayout.NORTH);
        add(new JScrollPane(listaRisultati), BorderLayout.CENTER);
        add(etichettaMessaggio, BorderLayout.SOUTH);
    }

    /** @brief Testo della data, nel formato aaaa-mm-gg. @return la data digitata */
    public String getData() { return campoData.getText(); }

    /** @brief Testo dell'ora di inizio, nel formato hh:mm. @return l'ora digitata */
    public String getOraInizio() { return campoOraInizio.getText(); }

    /** @brief Testo dell'ora di fine, nel formato hh:mm. @return l'ora digitata */
    public String getOraFine() { return campoOraFine.getText(); }

    /**
     * @brief Mostra le aule disponibili nell'intervallo cercato (IU3.4).
     * @param aule le aule libere
     */
    public void mostraAuleDisponibili(List<Aula> aule) {
        modelloRisultati.clear();
        for (Aula a : aule) {
            modelloRisultati.addElement(a.getCodice() + " - " + a.getNome()
                    + " (edificio " + a.getEdificio() + ", piano " + a.getPiano()
                    + ", " + a.getCapienza() + " posti)");
        }
        etichettaMessaggio.setText(aule.size() + " aule disponibili");
    }

    /**
     * @brief Mostra il messaggio "nessuna aula disponibile" (IU3.5).
     */
    public void mostraNessunRisultato() {
        modelloRisultati.clear();
        etichettaMessaggio.setText("Nessuna aula disponibile nella fascia oraria indicata");
    }

    /**
     * @brief Svuota i campi e l'elenco dei risultati (UC-FI5-7).
     */
    public void svuota() {
        campoData.setText("");
        campoOraInizio.setText("");
        campoOraFine.setText("");
        modelloRisultati.clear();
        etichettaMessaggio.setText(" ");
    }

    /** @brief Collega il pulsante Cerca. @param a azione da eseguire */
    public void aggiungiAscoltatoreCerca(Runnable a) { pulsanteCerca.addActionListener(e -> a.run()); }

    /** @brief Collega il pulsante Annulla. @param a azione da eseguire */
    public void aggiungiAscoltatoreAnnulla(Runnable a) { pulsanteAnnulla.addActionListener(e -> a.run()); }
}
