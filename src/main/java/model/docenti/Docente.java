/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model.docenti;

import java.util.Objects;
/**
 * @brief Rappresenta un docente, identificato in modo univoco dall'email (FI3.x).
 * @author mcava
 */
public class Docente implements Comparable<Docente> {

    /** @brief Formato valido dell'email: nome@dominio.estensione (FI3.2). */
    private static final String FORMATO_EMAIL = "^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)*\\.[A-Za-z]{2,}$";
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
        if (email == null || email.trim().isEmpty() || nome == null || nome.trim().isEmpty() || cognome == null || cognome.trim().isEmpty()) {
        throw new DatiDocenteNonValidiException("Email, nome e cognome sono obbligatori");
        }
        if (!emailValida(email)) {
            throw new DatiDocenteNonValidiException("E-mail non valida: " + email.trim());
        }
        this.email = email.trim();
        this.nome = nome.trim();
        this.cognome = cognome.trim();
    }
    
    /**
     * @brief Controlla che l'email abbia un formato valido (FI3.2).
     * @param email l'email da controllare
     * @return true se l'email e' del tipo nome@dominio.estensione
     */
    private static boolean emailValida(String email) {
        return email != null && email.trim().matches(FORMATO_EMAIL);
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
     void setEmail(String email) throws DatiDocenteNonValidiException {
        if (email == null || email.trim().isEmpty()) {
            throw new DatiDocenteNonValidiException("L'e-mail è obbligatoria");
        }
        if (!emailValida(email)) {
            throw new DatiDocenteNonValidiException("E-mail non valida: " + email.trim());
        }
        this.email = email.trim();
    }

    /**
     * @brief Modifica il nome (FI3.6).
     * @param nome nuovo nome, non vuoto
     * @throws DatiDocenteNonValidiException se il valore e' vuoto.
     */
    public void setNome(String nome) throws DatiDocenteNonValidiException{
        if (nome == null || nome.trim().isEmpty()) {
            throw new DatiDocenteNonValidiException("Il nome è obbligatorio");
        }
        this.nome = nome.trim();
    }

    /**
     * @brief Modifica il cognome (FI3.7).
     * @param cognome nuovo cognome, non vuoto
     * @throws DatiDocenteNonValidiException se il valore e' vuoto.
     */
    public void setCognome(String cognome) throws DatiDocenteNonValidiException{
        if (cognome == null || cognome.trim().isEmpty()) {
            throw new DatiDocenteNonValidiException("Il cognome è obbligatorio");
        }
        this.cognome = cognome.trim();
    }

    /**
     * @brief Due docenti sono uguali se hanno la stessa email.
     * @param o oggetto da confrontare
     * @return true se o è un Docente con la stessa email
     */
    @Override
    public boolean equals(Object o) {
        if ( this == o){
            return true;
        }
        if (!(o instanceof Docente)){
            return false;
        } 
        return email.equals(((Docente) o).email);
    }

    /**
     * @brief Codice hash coerente con equals, basato sull'email.
     * @return il codice hash
     */
    @Override
    public int hashCode() {
        return Objects.hash(email);
    }

    /**
     * @brief Rappresentazione testuale, usata nelle liste della GUI.
     * @return cognome, nome ed email del docente
     */
    @Override
    public String toString() {
        return cognome + " " + nome + " (" + email + ")";
    }

    /**
     * @brief Ordina per cognome e, a parità, per nome (FI4.2, FI4.3).
     * @param altro docente da confrontare
     * @return negativo, zero o positivo
     */
    @Override
    public int compareTo(Docente altro) {
        int c = cognome.compareToIgnoreCase(altro.cognome);
        return c != 0 ? c : nome.compareToIgnoreCase(altro.nome);
    }
    
}
