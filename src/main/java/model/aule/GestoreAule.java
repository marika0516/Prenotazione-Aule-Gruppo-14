/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model.aule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @brief Gestisce l'insieme delle aule: inserimento, modifica,
 *        cancellazione, elenco e ricerca (BF1, BF2).
 * @author chric
 */
public class GestoreAule {

    /** @brief Aule registrate, indicizzate per codice. */
    private Map<String, Aula> aule;

    /** @brief Serve a sapere se un'aula ha prenotazioni (FI1.11). */
    private VerificaPrenotazioni verificaPrenotazioni;

    /**
     * @brief Crea un gestore senza aule.
     * @param verificaPrenotazioni oggetto che verifica le prenotazioni di un'aula
     */
    public GestoreAule(VerificaPrenotazioni verificaPrenotazioni) {
        this.verificaPrenotazioni = verificaPrenotazioni;
        this.aule = new HashMap<>();
    }

    /**
     * @brief Inserisce una nuova aula (FI1.1).
     * @param aula aula da inserire
     * @throws CodiceAulaDuplicatoException se esiste già un'aula con lo stesso codice (FI1.3)
     */
    public void inserisci(Aula aula) throws CodiceAulaDuplicatoException {
        if (aule.containsKey(aula.getCodice())) {
            throw new CodiceAulaDuplicatoException("Esiste già un'aula con codice " + aula.getCodice());
        }
        aule.put(aula.getCodice(), aula);
    }

    /**
     * @brief Modifica i dati di un'aula esistente; il codice non cambia (FI1.5-1.9).
     * @param codice codice dell'aula da modificare
     * @param nome nuovo nome
     * @param edificio nuovo edificio
     * @param piano nuovo piano
     * @param capienza nuova capienza, positiva
     * @throws AulaNonTrovataException se non esiste un'aula con il codice indicato
     * @throws DatiAulaNonValidiException se i nuovi dati non sono validi
     */
    public void modifica(String codice, String nome, String edificio, int piano, int capienza) throws AulaNonTrovataException, DatiAulaNonValidiException {
        Aula aula = aule.get(codice);
        if (aula == null) {
            throw new AulaNonTrovataException("Nessuna aula con codice " + codice);
        }
        new Aula(codice, nome, edificio, piano, capienza); // lancia DatiAulaNonValidiException se i dati non vanno bene
        aula.setNome(nome);
        aula.setEdificio(edificio);
        aula.setPiano(piano);
        aula.setCapienza(capienza);
    }

    /**
     * @brief Cancella un'aula (FI1.10).
     * @param codice codice dell'aula da cancellare
     * @throws AulaNonTrovataException se non esiste un'aula con il codice indicato
     * @throws AulaConPrenotazioniException se l'aula ha prenotazioni (FI1.11)
     */
    public void cancella(String codice) throws AulaNonTrovataException, AulaConPrenotazioniException {
        if (!aule.containsKey(codice)) {
            throw new AulaNonTrovataException("Nessuna aula con codice " + codice);
        }
        if (verificaPrenotazioni.haPrenotazioni(codice)) {
            throw new AulaConPrenotazioniException("L'aula " + codice + " ha prenotazioni e non può essere cancellata");
        }
        aule.remove(codice);
    
    }

    /**
     * @brief Restituisce l'aula con il codice indicato.
     * @param codice codice dell'aula
     * @return l'aula trovata, oppure null se non esiste
     */
    public Aula getAula(String codice) {
        return aule.get(codice);
    }

    /**
     * @brief Restituisce l'elenco di tutte le aule (FI2.1).
     * @return copia della lista delle aule
     */
    public List<Aula> elenco() {
        return new ArrayList<>(aule.values());
    }

    /**
     * @brief Cerca le aule combinando i criteri; quelli null o vuoti vengono ignorati (FI2.2-2.6).
     * @param nome testo contenuto nel nome
    * @param codice codice esatto
    * @param capienzaMin capienza minima
     * @return aule trovate (lista vuota se nessuna)
     */
    public List<Aula> cerca(String nome, String codice, Integer capienzaMin) {
        List<Aula> risultato = new ArrayList<>();
        for (Aula a : aule.values()) {
            boolean okCodice = codice == null || codice.trim().isEmpty() || a.getCodice().equalsIgnoreCase(codice.trim());
            boolean okNome = nome == null || nome.trim().isEmpty() || a.getNome().toLowerCase().contains(nome.trim().toLowerCase());
            boolean okCapienza = capienzaMin == null || a.getCapienza() >= capienzaMin;
        if (okCodice && okNome && okCapienza) {
            risultato.add(a);
        }
    }
        return risultato;
    }
    
    /**
     * @brief Sostituisce l'elenco delle aule con quello indicato.
     *
     * Usato all'avvio da ContestoApplicazione per caricare le aule lette
     * dall'archivio: svuota l'elenco attuale e inserisce le aule ricevute
     * senza ripetere i controlli dell'inserimento (dati gia' salvati).
     *
     * @param elenco aule da ripristinare (se null o vuoto, l'elenco risultante e' vuoto)
     */
    public void ripristina(List<Aula> elenco){
        aule.clear();
        if (elenco != null) {
            for (Aula a : elenco) {
                aule.put(a.getCodice(), a);
            }
        }
    }
}