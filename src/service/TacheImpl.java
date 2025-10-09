/**
 * Classe qui implémente la classe Utilisateur.
 *
 * @author Charles Roy (ROYC08128807)
 * @version 30 sept 2025
 */

package service;

import model.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TacheImpl {

    //attribut d'instance
    private ArrayList<Tache> taches = new ArrayList<>(); //liste des taches
    private ProjetImpl projetImpl;
    private SprintImpl sprintImpl;

    // Constructeur
    public TacheImpl(ProjetImpl projetImpl, SprintImpl sprintImpl) {
        this.projetImpl = projetImpl;
        this.sprintImpl = sprintImpl;
    }

    /**
     * Une javadoc
     */
    void ajouterTache(String projetId, String sprintId, Tache t) {
        Sprint sprint = sprintImpl.getSprint(projetId, sprintId);
        sprint.getTaches().add(t);
    }

    /**
     * Une javadoc
     */
    Tache getTache(String projetId, String sprintId, String tacheId) {
        Tache tache = null;
        Iterator<Tache> it = getTachesParSprint(projetId, sprintId).iterator();

        while (it.hasNext()) {
            tache = it.next();
            if(tacheId.equals(tache.getId())) {
                return tache;
            }
        }
        return tache;
    }

    /**
     * Une javadoc
     */
    List<Tache> getTachesParSprint(String projetId, String sprintId) {
        Sprint sprint = sprintImpl.getSprint(projetId, sprintId);
        return sprint.getTaches();
        }

    /**
     * Une javadoc
     */
    void assignerTache(String projetId, String sprintId, String tacheId, String utilisateur) {
        getTache(projetId, sprintId, tacheId).setAssigneA(utilisateur);
    }

    /**
     * Une javadoc
     */
    void changerStatut(String projetId, String sprintId, String tacheId, String nouveauStatut) {
        getTache(projetId, sprintId, tacheId).setStatut(nouveauStatut);
    }

    /**
     * Une javadoc
     */
    void supprimerTache(String projetId, String sprintId, String tacheId) {
        Tache tache;
        List<Tache> laListe = getTachesParSprint(projetId, sprintId);
        Iterator<Tache> it = laListe.iterator();

        while (it.hasNext()) {
            tache = it.next();
            if(tacheId.equals(tache.getId())) {
                laListe.remove(tache);
            }
        }
    }
}