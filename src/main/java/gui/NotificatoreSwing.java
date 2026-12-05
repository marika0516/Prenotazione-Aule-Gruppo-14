/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

/**
 *
 * @author anton
 */
import java.awt.Component;
import javax.swing.JOptionPane;

/**
 * @brief Implementazione del Notificatore con finestre di dialogo Swing (JOptionPane).
 *
 * Ogni tipo di messaggio usa un'icona diversa, cosi' l'utente distingue
 * subito una conferma da un errore (NF1.3).
 */
public class NotificatoreSwing implements Notificatore{
    /** @brief Componente su cui centrare le finestre di dialogo. */
    private final Component finestraMadre;

    /**
     * @brief Crea il notificatore.
     * @param finestraMadre componente su cui centrare le finestre di dialogo,
     *                      di solito la FinestraPrincipale
     */
    public NotificatoreSwing(Component finestraMadre) {
        this.finestraMadre = finestraMadre;
    }

    /** @brief {@inheritDoc} */
    @Override
    public void conferma(String messaggio) {
        JOptionPane.showMessageDialog(finestraMadre, messaggio,
                "Operazione completata", JOptionPane.INFORMATION_MESSAGE);
    }

    /** @brief {@inheritDoc} */
    @Override
    public void errore(String messaggio) {
        JOptionPane.showMessageDialog(finestraMadre, messaggio,
                "Errore", JOptionPane.ERROR_MESSAGE);
    }

    /** @brief {@inheritDoc} */
    @Override
    public void datiNonValidi(String messaggio) {
        JOptionPane.showMessageDialog(finestraMadre, messaggio,
                "Dati non validi", JOptionPane.WARNING_MESSAGE);
    }

    /** @brief {@inheritDoc} */
    @Override
    public void sovrapposizione(String messaggio) {
        JOptionPane.showMessageDialog(finestraMadre, messaggio,
                "Prenotazione non possibile", JOptionPane.WARNING_MESSAGE);
    }

    /** @brief {@inheritDoc} */
    @Override
    public boolean chiediConferma(String domanda) {
        int scelta = JOptionPane.showConfirmDialog(finestraMadre, domanda,
                "Conferma", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        return scelta == JOptionPane.YES_OPTION;
    }
}
