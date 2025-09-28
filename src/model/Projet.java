package model;

import java.util.ArrayList;

/**
 * Classe qui modelise un projet avec attr. id, nom et description
 * qui lie une liste de sprint.
 * @author l'équipe G-PA-DI-D
 * @version Sept 2025
 */

public class Projet {
    //ATTRIBUT DE CLASSE
    private static int prochainId = 1;

    //ATTRIBUTS D'INSTANCE
    private String id;
    private String nom;
    private String description;
    private ArrayList<Sprint> sprints = new ArrayList<>();

    //CONSTRUCTEUR
    public Projet(String id, String nom, String description) {
        this.id = String.valueOf(prochainId++);     //convertir Int en String
        this.nom = nom;
        this.description = description;
    }

    //getter
    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }

    public ArrayList<Sprint> getSprints() {
        return sprints;
    }

    //setter
    public void setId(String id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String toString() {
        return id + " - " + nom + " - " + description;
    }
}
