package service;

import model.*;
import service.ProjetImpl;

import java.util.List;

//Implémentation de la classe Sprint
public class SprintImpl {

    private ProjetImpl projet;

    //ajoute un sprint dans le array list du projet correspondant
    void ajouterSprint(String projetId, Sprint s) {
        Projet projTmp1 = projet.getProjet(projetId);
        if (projTmp1 == null) {
            throw new NullPointerException("");
        }
        projTmp1.getSprints().add(s);
        //
    }

    //renvoie le sprint demandé en paramètre se situant dans le projet aussi en paramètre
    Sprint getSprint(String projetId, String sprintId){
        Projet projTmp2 = projet.getProjet(projetId);
        if (projTmp2 == null || sprintId == null) {
            throw new NullPointerException("");
        }
        Sprint retour = null;
        for (int i = 0; i < projTmp2.getSprints().size(); i++) {
            if (projTmp2.getSprints().get(i).getId().equals(sprintId)) {
                retour = projTmp2.getSprints().get(i);
            }
        }
        return retour;
    }

    //retourne une liste de sprint contenant tous le contenu
    List<Sprint> getSprintsParProjet(String projetId){
        Projet projetTmp3 = projet.getProjet(projetId);
        return projetTmp3.getSprints();
    }

    //constructeur
    public SprintImpl(ProjetImpl projet) {
        this.projet = projet;
    }
}
