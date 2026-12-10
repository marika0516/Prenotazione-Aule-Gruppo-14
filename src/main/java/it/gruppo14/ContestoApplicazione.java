/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.gruppo14;

import model.aule.GestoreAule;
import model.docenti.GestoreDocenti;
import model.prenotazioni.GestorePrenotazioni;
import persistenza.Archivio;
import persistenza.ArchivioException;
import persistenza.DatiArchivio;

/**
 * @brief Tiene insieme i tre gestori e l'archivio, e coordina caricamento e salvataggio.
 *
 * E' l'unico punto che conosce sia i gestori sia l'archivio: i gestori non
 * sanno nulla dei file e l'archivio non sa nulla dei gestori (basso
 * accoppiamento, NF4.2). I controller della GUI chiamano salva() dopo ogni
 * operazione andata a buon fine, cosi' l'archivio resta sempre aggiornato (ED4.5).
 *
 * Se il salvataggio fallisce, la modifica resta in memoria e viene segnata
 * come non salvata; verra' scritta al prossimo salvataggio riuscito. Alla
 * chiusura della finestra l'utente puo' riprovare il salvataggio.
 */

public class ContestoApplicazione {
    private final Archivio archivio;
    
    private final GestoreAule gestoreAule;
    
    private final GestoreDocenti gestoreDocenti;
    
    private final GestorePrenotazioni gestorePrenotazioni;
    
    private boolean modificheNonSalvate;
    
    /**
     * @brief Crea il contesto a partire da gestori gia' costruiti.
     *
     * Usato anche nei test, passando un archivio finto in memoria.
     *
     * @param archivio            l'archivio su cui salvare
     * @param gestoreAule         gestore delle aule
     * @param gestoreDocenti      gestore dei docenti
     * @param gestorePrenotazioni gestore delle prenotazioni
     */
    
    public ContestoApplicazione(Archivio archivio, GestoreAule gestoreAule, GestoreDocenti gestoreDocenti, GestorePrenotazioni gestorePrenotazioni){
        this.archivio = archivio;
        this.gestoreAule = gestoreAule;
        this.gestoreDocenti = gestoreDocenti;
        this.gestorePrenotazioni = gestorePrenotazioni;
    }
    /**
     * @brief Carica l'archivio e costruisce i tre gestori con i dati letti.
     *
     * E' l'unico punto in cui gli oggetti vengono creati e collegati
     * (composition root). Ordine:
     * -# carica i dati con archivio.carica();
     * -# crea GestorePrenotazioni;
     * -# crea GestoreAule e GestoreDocenti passando GestorePrenotazioni
     *    come VerificaPrenotazioni e VerificaPrenotazioniDocente (FI1.11, FI3.9);
     * -# consegna a ciascun gestore le entita' lette, con ripristina() (ED4.4).
     *
     * @param archivio l'archivio da cui caricare
     * @return il contesto pronto per la GUI
     * @throws ArchivioException se l'archivio esiste ma non puo' essere letto
     */
    public static ContestoApplicazione avvia(Archivio archivio) throws ArchivioException{
        DatiArchivio dati = archivio.carica();

        GestorePrenotazioni gestorePrenotazioni = new GestorePrenotazioni();
        GestoreAule gestoreAule = new GestoreAule(gestorePrenotazioni);
        GestoreDocenti gestoreDocenti = new GestoreDocenti(gestorePrenotazioni);

        gestoreAule.ripristina(dati.getAule());
        gestoreDocenti.ripristina(dati.getDocenti());
        gestorePrenotazioni.ripristina(dati.getPrenotazioni());

        return new ContestoApplicazione(archivio, gestoreAule, gestoreDocenti, gestorePrenotazioni);
    }
    /**
     * @brief Raccoglie lo stato dai tre gestori e lo salva nell'archivio.
     *
     * Se il salvataggio riesce azzera il segnale di modifiche non salvate,
     * altrimenti lo imposta e rilancia l'eccezione.
     *
     * @throws ArchivioException se la scrittura fallisce
     */
    public void salva() throws ArchivioException{
        try {
            archivio.salva(istantanea());
            modificheNonSalvate = false;
        } catch (ArchivioException e) {
            modificheNonSalvate = true;
            throw e;
        }
    }
    /**
     * @brief Indica se esistono modifiche in memoria non ancora scritte su file.
     * @return true se l'ultimo salvataggio e' fallito
     */
    
    public boolean haModificheNonSalvate(){
        return modificheNonSalvate;
    }
    /**
     * @brief Costruisce l'istantanea dello stato attuale dei tre gestori.
     * @return i dati correnti di aule, docenti e prenotazioni
     */
    public DatiArchivio istantanea(){
        return new DatiArchivio(gestoreAule.elenco(), gestoreDocenti.elenco(), gestorePrenotazioni.elencoOrdinato());
    }
    /**
     * @brief Restituisce il gestore delle aule.
     * @return il gestore delle aule
     */
    
    public GestoreAule getGestoreAule(){
        return gestoreAule;
    }
    
    /**
     * @brief Restituisce il gestore dei docenti.
     * @return il gestore dei docenti
     */
    public GestoreDocenti getGestoreDocenti(){
        return gestoreDocenti;
    }
    
    /**
     * @brief Restituisce il gestore delle prenotazioni.
     * @return il gestore delle prenotazioni
     */
    
    public GestorePrenotazioni getGestorePrenotazioni(){
        return gestorePrenotazioni;
    }
    
    /**
     * @brief Restituisce l'archivio in uso.
     * @return l'archivio
     */
    
    public Archivio getArchivio(){
        return archivio;
    }
}
