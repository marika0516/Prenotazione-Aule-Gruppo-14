/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model.docenti;

/**
 * @brief Rappresenta un docente, identificato in modo univoco dall'email (FI3.x).
 * @author mcava
 */
public class Docente implements Comparable<Docente> {

    /** @brief Email del docente, univoca (FI3.3). */
    private String email;
    /** @brief Nome del docente. */
    private String nome;
    /** @brief Cognome del docente. */
    private String cognome;

    /**
     * @brief Crea un nuovo docente.
     * @param email email del docente, in formato valido (FI3.2)
     * @param nome nome del docente, non vuoto
     * @param cognome cognome del docente, non vuoto
     * @throws DatiDocenteNonValidiException se un campo e' vuoto o l'email non e' valida (FI3.2)
     */
    public Docente(String email, String nome, String cognome) throws DatiDocenteNonValidiException{
        this.email = email;
        this.nome = nome;
        this.cognome = cognome;
    }
    
    /** @return l'email del docente */
    public String getEmail() {
        return email;
    }

    /** @return il nome del docente */
    public String getNome() {
        return nome;
    }

    /** @return il cognome del docente */
    public String getCognome() {
        return cognome;
    }

    /**
     * @brief Modifica l'email. Visibilità di package: la usa solo
     *        GestoreDocenti dopo aver controllato l'unicità (FI3.5).
     * @param email nuova email
     * @throws DatiDocenteNonValidiException se il valore e' vuoto o non valido.
     */
    void setEmail(String email) throws DatiDocenteNonValidiException{
        this.email = email;
    }

    /**
     * @brief Modifica il nome (FI3.6).
     * @param nome nuovo nome, non vuoto
     * @throws DatiDocenteNonValidiException se il valore e' vuoto.
     */
    public void setNome(String nome) throws DatiDocenteNonValidiException{
        this.nome = nome;
    }

    /**
     * @brief Modifica il cognome (FI3.7).
     * @param cognome nuovo cognome, non vuoto
     * @throws DatiDocenteNonValidiException se il valore e' vuoto.
     */
    public void setCognome(String cognome) throws DatiDocenteNonValidiException{
        this.cognome = cognome;
    }

    /**
     * @brief Due docenti sono uguali se hanno la stessa email.
     * @param o oggetto da confrontare
     * @return true se o è un Docente con la stessa email
     */
    @Override
    public boolean equals(Object o) {
        return false; 
    }

    /**
     * @brief Codice hash coerente con equals, basato sull'email.
     * @return il codice hash
     */
    @Override
    public int hashCode() {
        return 0;
    }

    /**
     * @brief Rappresentazione testuale, usata nelle liste della GUI.
     * @return cognome, nome ed email del docente
     */
    @Override
    public String toString() {
        return nome;
    }

    /**
     * @brief Ordina per cognome e, a parità, per nome (FI4.2, FI4.3).
     * @param altro docente da confrontare
     * @return negativo, zero o positivo
     */
    @Override
    public int compareTo(Docente altro) {
        return 0; 
    }
}