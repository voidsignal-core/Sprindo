package ca.uqam.sprindo.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Classe qui modelise un projet avec attr. id, nom et description qui lie une liste de sprint.
 *
 * @author l'équipe G-PA-DI-D
 * @version 1 oct, 2025
 */
public class Projet {

    //ATTRIBUTS D'INSTANCE
    private String id;
    private String nom;
    private String description;
    private final List<Sprint> sprints;

    /**
     * Constructeur
     *
     * @param id          Id du projet
     * @param nom         le nom du projet
     * @param description la description du projet
     */
    public Projet(String id, String nom, String description) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.sprints = new ArrayList<>();
    }

    //Getter

    /**
     * Permet d'obtenir le ID d'un projet.
     *
     * @return le ID du projet
     */
    public String getId() {
        return id;
    }

    /**
     * Permet de modifire le Id de projet par la valeur passee en parametre
     *
     * @param id ID du projet
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Permet d'obtenir le nom d'un projet.
     *
     * @return le nom du projet
     */
    public String getNom() {
        return nom;
    }

    /**
     * Permet de modifire le nom de projet par la valeur passee en parametre
     *
     * @param nom le nom du projet
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    //setter

    /**
     * Permet d'obtenir la description d'un projet.
     *
     * @return la description du projet
     */
    public String getDescription() {
        return description;
    }

    /**
     * Permet de modifire la description de projet par la valeur passee en parametre
     *
     * @param description la description du projet
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Permet d'obtenir la liste des sprints d'un projet.
     *
     * @return la liste des sprints du projet
     */
    public List<Sprint> getSprints() {
        return sprints;
    }

    /**
     * Formatter l'affichage d"objet
     */
    @Override
    public String toString() {
        return "\nProjet\n" + "───────────────\n" + "ID           : " + id + "\n" + "Nom          : "
                + nom + "\n" + "Description  : " + description + "\n";
    }

    /**
     * Détermine si un autre objet est « égal » à celui-ci.
     *
     * @param o l'objet à comparer avec cette instance
     * @return {@code true} si cet objet est égal à l'objet spécifié ;
     * {@code false} sinon
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Projet projet)) {
            return false;
        }
        return Objects.equals(id, projet.id) && Objects.equals(nom, projet.nom) && Objects.equals(
                description, projet.description) && Objects.equals(sprints, projet.sprints);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nom, description, sprints);
    }

}
