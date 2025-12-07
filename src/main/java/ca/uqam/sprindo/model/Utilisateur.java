/**
 * Classe qui modèlise un Utilisateur.
 *
 * @author Charles Roy (ROYC08128807)
 * @version 29 sept 2025
 */

package ca.uqam.sprindo.model;

import java.util.Objects;

public class Utilisateur {


    //ATTRIBUTS D'INSTANCE
    private String nom;
    private String role;

    //Constructeur

    /**
     * Constructeur d'un objet Utilisateur
     *
     * @param nom  Nom de l'utilisateur
     * @param role Rôle de l'utilisateur
     */
    public Utilisateur(String nom, String role) {
        this.nom = nom;
        this.role = role;
    }

    //Getters

    /**
     * Permet d'obtenir le nom de l'utilisateur
     *
     * @return le nom de l'utilisateur
     */
    public String getNom() {
        return nom;
    }

    /**
     * Permet de modifier le nom de l'utilisateur
     *
     * @param nom le nom de l'utilisateur
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    //Setters

    /**
     * Permet d'obtenir le rôle de l'utilisateur
     *
     * @return le rôle de l'utilisateur
     */
    public String getRole() {
        return role;
    }

    /**
     * Permet de modifier le rôle de l'utilisateur
     *
     * @param role le rôle de l'utilisateur
     */
    public void setRole(String role) {
        this.role = role;
    }

    /**
     * Retourne la valeur de l'objet en chaine de caractere
     *
     * @return la valeur de l'objet en chaine de caractere
     */
    @Override
    public String toString() {
        return "\nUtilisateur\n" + "───────────────\n" + "Nom          : " + nom + "\n"
                + "Rôle         : " + role + "\n";
    }

    /**
     * Retourne vrai si les deux objets sont égaux
     *
     * @param o la référence pour la comparaison
     * @return la valeur de l'objet en chaine de caractere
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Utilisateur that)) {
            return false;
        }
        return Objects.equals(nom, that.nom) && Objects.equals(role, that.role);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nom, role);
    }
}





