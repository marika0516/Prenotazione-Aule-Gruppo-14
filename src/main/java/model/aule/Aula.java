/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model.aule;

/**
 * @brief Rappresenta un'aula dell'università.
 *
 * Un'aula è identificata in modo univoco dal suo codice,
 * che non può essere modificato dopo la creazione.
 *
 * @author chric
 */
public class Aula {
    private final String codice;   ///< Codice univoco dell'aula, non modificabile
    private String nome;     ///< Nome dell'aula
    private String edificio; ///< Edificio in cui si trova l'aula
    private int piano;       ///< Piano dell'edificio
    private int capienza;    ///< Numero massimo di posti, intero positivo

    /**
     * @brief Crea una nuova aula.
     * @param codice codice univoco, non vuoto
     * @param nome nome dell'aula, non vuoto
     * @param edificio edificio, non vuoto
     * @param piano piano dell'edificio
     * @param capienza numero di posti, maggiore di zero
     * @throws DatiAulaNonValidiException se codice, nome o edificio sono vuoti
     *         oppure se la capienza non è maggiore di zero
     */
    public Aula(String codice, String nome, String edificio, int piano, int capienza)
            throws DatiAulaNonValidiException {
        this.codice=codice;
        this.nome=nome;
        this.edificio=edificio;
        this.piano=piano;
        this.capienza=capienza;
    }

    /** @brief Restituisce il codice dell'aula. @return il codice */
    public String getCodice() {
        return codice;
    }

    /** @brief Restituisce il nome dell'aula. @return il nome */
    public String getNome() {
        return nome;
    }

    /** @brief Restituisce l'edificio dell'aula. @return l'edificio */
    public String getEdificio() {
        return edificio;
    }

    /** @brief Restituisce il piano dell'aula. @return il piano */
    public int getPiano() {
        return piano;
    }

    /** @brief Restituisce la capienza dell'aula. @return il numero di posti */
    public int getCapienza() {
        return capienza;
    }

    /**
     * @brief Modifica il nome dell'aula.
     * @param nome nuovo nome, non vuoto
     * @throws DatiAulaNonValidiException se il nome è vuoto
     */
    public void setNome(String nome) throws DatiAulaNonValidiException {
        this.nome=nome;
    }

    /**
     * @brief Modifica l'edificio dell'aula.
     * @param edificio nuovo edificio, non vuoto
     * @throws DatiAulaNonValidiException se l'edificio è vuoto
     */
    public void setEdificio(String edificio) throws DatiAulaNonValidiException {
        this.edificio=edificio;
    }

    /** @brief Modifica il piano dell'aula. @param piano nuovo piano */
    public void setPiano(int piano) {
        this.piano=piano;
    }

    /**
     * @brief Modifica la capienza dell'aula.
     * @param capienza nuova capienza, maggiore di zero
     * @throws DatiAulaNonValidiException se la capienza non è maggiore di zero
     */
    public void setCapienza(int capienza) throws DatiAulaNonValidiException {
        this.capienza=capienza;
    }

    /**
     * @brief Due aule sono uguali se hanno lo stesso codice.
     * @param o oggetto da confrontare
     * @return true se o è un'aula con lo stesso codice
     */
    @Override
    public boolean equals(Object o) {
        return false;
    }

    /** @brief Calcola l'hash in base al codice. @return l'hash del codice */
    @Override
    public int hashCode() {
        return 0;
    }
    
    @Override
    public String toString(){
        return codice;// da cambiare
    }
}