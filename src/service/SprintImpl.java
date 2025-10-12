package service;

import model.*;
import service.ProjetImpl;

import java.util.List;

//Implémentation de la classe Sprint
public class SprintImpl {

    private ProjetImpl projet;

    //constructeur
    public SprintImpl(ProjetImpl projet) {
        this.projet = projet;
    }

    //ajoute un sprint dans le array list du projet correspondant
    public void ajouterSprint(String projetId, Sprint s) {
        Projet projetTemps = projet.getProjet(projetId);
        if (projetTemps == null) {
            throw new IllegalArgumentException("Projet introuvable pour l'ID : " + projetId);
        }
        projetTemps.getSprints().add(s);
    }

    //renvoie le sprint demandé en paramètre se situant dans le projet aussi en paramètre
    public Sprint getSprint(String projetId, String sprintId){
        Projet projetTemps = projet.getProjet(projetId);
        if (projetTemps == null || sprintId == null) {
            throw new NullPointerException("");
        }
        Sprint retour = null;
        for (int i = 0; i < projetTemps.getSprints().size(); i++) {
            if (projetTemps.getSprints().get(i).getId().equals(sprintId)) {
                retour = projetTemps.getSprints().get(i);
            }
        }
        return retour;
    }

    //retourne une liste de sprint contenant tous le contenu
    public List<Sprint> getSprintsParProjet(String projetId){
        Projet projetTemps = projet.getProjet(projetId);
        if  (projetTemps == null) {
            throw new IllegalArgumentException("Projet introuvable pour l'ID : " + projetId);
        }
        return projetTemps.getSprints();
    }
}
