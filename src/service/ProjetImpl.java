package service;

import model.Projet;
import java.util.ArrayList;

/**
 * Classe qui permet d'Ajouter un projet, récupérer un projet par identifiant,
 * lister tous les projets.
 * @author l'équipe G-PA-DI-D
 * @version Sept, 2025
 */

public class ProjetImpl implements ProjetInt {
    //ATTRIBUTS D'INSTANCE
    private ArrayList<Projet> projets = new ArrayList<>();

    //Construteur
    public ProjetImpl() {

    }

    //Ajouter un projet
    @Override
    public void ajouterProjet(Projet p) {
        projets.add(p);
    }

    //Récupérer un projet par un id
    @Override
    public Projet getProjet(String id) {
        for (Projet p : projets) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    //lister tous les projets
    @Override
    public ArrayList<Projet> getProjets() {
        return projets;
    }

}
