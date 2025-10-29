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

    /**
     * Constructeur de l'objet Tache
     *
     * @param id
     * @param titre
     * @param description
     * @param statut
     * @param assigneA
     */
    public Tache(String id, String titre, String description, String statut, String assigneA) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.statut = statut;
        this.assigneA = assigneA;
    }

    //Getters

    /**
     * Permet d'obtenir l'id de la tâche
     *
     * @return l'id de la tâche
     */
    public String getId() {
        return id;
    }

    /**
     * Permet d'obtenir le titre de la tâche
     *
     * @return le titre de la tâche
     */
    public String getTitre() {
        return titre;
    }

    /**
     * Permet d'obtenir la description de la tâche
     *
     * @return la description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Permet d'obtenir le statut de la tâche
     *
     * @return le statut de la tâche
     */
    public String getStatut() {
        return statut;
    }

    /**
     * Permet d'obtenir le nom de la personne à qui est assignée cette tâche
     *
     * @return le nom de la personne à qui est assignée cette tâche
     */
    public String getAssigneA() {
        return assigneA;
    }


    //Setters

    /**
     * Permet de modifier l'id  par la valeur passee en parametre
     *
     * @param id
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Permet de modifier le titre par la valeur passee en parametre
     *
     * @param titre
     */
    public void setTitre(String titre) {
        this.titre = titre;
    }

    /**
     * Permet de modifier la description par la valeur passee en parametre
     *
     * @param description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Permet de modifier le statut par la valeur passee en parametre
     *
     * @param statut
     */
    public void setStatut(String statut) {
        this.statut = statut;
    }

    /**
     * Permet de modifier la personne assignée à la tâche par la valeur passee en parametre
     *
     * @param assigneA
     */
    public void setAssigneA(String assigneA) {
        this.assigneA = assigneA;
    }

    @Override
    public String toString() {
        return "\nTâche\n" +
                "───────────────\n" +
                "ID           : " + id + "\n" +
                "Titre        : " + titre + "\n" +
                "Description  : " + description + "\n" +
                "Statut       : " + statut + "\n" +
                "Assignée à   : " + assigneA + "\n";
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Tache tache)) return false;
        return Objects.equals(id, tache.id) && Objects.equals(titre, tache.titre) && Objects.equals(description,
                tache.description) && Objects.equals(statut, tache.statut) && Objects.equals(assigneA, tache.assigneA);
    }


}
