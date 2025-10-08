package service;

import model.*;
import service.ProjetImpl;

import java.util.List;

public class SprintImpl {

    private ProjetImpl projet;
    void ajouterSprint(String projetId, Sprint s) {
        Projet projet1 = projet.getProjet(projetId);
        if (projet1 == null) {
            throw new NullPointerException("");
        }
        projet1.getSprints().add(s);
        //
    }

    Sprint getSprint(String projetId, String sprintId){
        return null;
    }

    List<Sprint> getSprintsParProjet(String projetId){
        return null;
    }

    public SprintImpl(ProjetImpl projet) {
        this.projet = projet;
    }
}
