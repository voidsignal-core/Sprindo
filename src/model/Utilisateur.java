/**
 * Classe qui modèlise une Tâche.
 *
 * @author Charles Roy (ROYC08128807)
 * @version 29 sept 2025
 */

package model;

public class Utilisateur {


    //Attributs d'instance
    /**
     * Nom de l'utilisateur
     */
    String nom;

    /**
     * Rôle de l'utilisateur
     */
    String role;



    //Constructeur
    public Utilisateur(String nom, String role) {
        this.nom = nom;
        this.role = role;
    }

    // GETTERS //
    public String getNom() {
        return nom;
    }

    public String getRole() {
        return role;
    }

    // SETTERS //
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setRole(String role) {
        this.role = role;
    }

}





