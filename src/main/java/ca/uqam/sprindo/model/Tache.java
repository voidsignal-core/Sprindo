/**
 * Classe qui modèlise une Tâche.
 *
 * @author Charles Roy (ROYC08128807)
 * @version 29 sept 2025
 */

package ca.uqam.sprindo.model;

import java.util.Objects;

public class Tache {

    //ATTRIBUTS D'INSTANCE
    private String id;
    private String titre;
    private String description;
    private String statut;
    private String assigneA;

    //Constructeur


    public Tache(String id, String titre, String description, String statut, String assigneA) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.statut = statut;
        this.assigneA = assigneA;
    }


    /**
     * Retourne l'ID
     *
     * @return l'ID
     */
    public String getId() {
        return id;
    }

    /**
     * Déterminer l'id
     *
     * @param id
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Retourne le titre
     *
     * @return le tire
     */
    public String getTitre() {
        return titre;
    }

    /**
     * Déterminer le titre
     *
     * @param titre
     */
    public void setTitre(String titre) {
        this.titre = titre;
    }

    /**
     * Retourne la description
     *
     * @return la description
     */
    public String getDescription() {
        return description;
    }


    /**
     * Déterminer la description
     *
     * @param description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Retourne le statut
     *
     * @return le statut
     */
    public String getStatut() {
        return statut;
    }

    /**
     * Déterminer le statut
     *
     * @param statut
     */
    public void setStatut(String statut) {
        this.statut = statut;
    }

    /**
     * La personne assignée
     *
     * @return la personne assignée
     */
    public String getAssigneA() {
        return assigneA;
    }

    /**
     * Déterminer la personne assignée
     *
     * @param assigneA
     */
    public void setAssigneA(String assigneA) {
        this.assigneA = assigneA;
    }

    /**
     * Retourne la valeur de l'objet en chaine de caractere
     *
     * @return la valeur de l'objet en chaine de caractere
     */
    @Override
    public String toString() {
        return "\nTâche\n" + "───────────────\n" + "ID           : " + id + "\n" + "Titre        : "
                + titre + "\n" + "Description  : " + description + "\n" + "Statut       : " + statut + "\n"
                + "Assignée à   : " + assigneA + "\n";
    }

    /**
     * Retourne vrai si les deux objets sont égaux
     *
     * @param o la référence pour la comparaison
     * @return la valeur de l'objet en chaine de caractere
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Tache tache)) {
            return false;
        }
        return Objects.equals(id, tache.id) && Objects.equals(titre, tache.titre) && Objects.equals(
                description, tache.description) && Objects.equals(statut, tache.statut) && Objects.equals(
                assigneA, tache.assigneA);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, titre, description, statut, assigneA);
    }


}
