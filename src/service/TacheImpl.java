/**
 * Classe qui implémente la classe Utilisateur.
 *
 * @author Charles Roy (ROYC08128807)
 * @version 30 sept 2025
 */

package service;

import model.*;
import service.*;
import model.Utilisateur;
import java.util.ArrayList;
import java.util.List;

public class TacheImpl {

    //attribut d'instance
    private ArrayList<Tache> taches = new ArrayList<>(); //liste des taches

    // Constructeur
    public TacheImpl() {
    }

    /**
     * Une javadoc
     */
    void ajouterTache(String projetId, String sprintId, Tache t){
        SprintImpl service = new SprintImpl();


        Projet p = new Projet();
        p.getProjet(projetId);


        taches.add(t);
//    Tache(String id, String titre, String description, String statut, String assigneA)
    }

    /**
     * Une javadoc
     */
    Tache getTache(String projetId, String sprintId, String tacheId){



    }

    /**
     * Une javadoc
     */
    List<Tache> getTachesParSprint(String projetId, String sprintId){



    }

    /**
     * Une javadoc
     */
    void assignerTache(String projetId, String sprintId, String tacheId, String utilisateur){



    }

    /**
     * Une javadoc
     */
    void changerStatut(String projetId, String sprintId, String tacheId, String nouveauStatut){



    }

    /**
     * Une javadoc
     */
    void supprimerTache(String projetId, String sprintId, String tacheId){



    }




}