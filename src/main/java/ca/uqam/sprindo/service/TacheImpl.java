/**
 * Classe qui implémente la classe Utilisateur.
 *
 * @author Charles Roy (ROYC08128807)
 * @version 30 sept 2025
 */

package ca.uqam.sprindo.service;

import ca.uqam.sprindo.model.Sprint;
import ca.uqam.sprindo.model.Tache;

import java.util.Iterator;
import java.util.List;

public class TacheImpl {

    //attribut d'instance
    private ProjetImpl projetImpl;
    private SprintImpl sprintImpl;

    // Constructeur
    public TacheImpl(ProjetImpl projetImpl, SprintImpl sprintImpl) {
        this.projetImpl = projetImpl;
        this.sprintImpl = sprintImpl;
    }

    public void ajouterTache(String projetId, String sprintId, Tache t) {
        Sprint sprint = sprintImpl.getSprint(projetId, sprintId);
        sprint.getTaches().add(t);
    }

    public Tache getTache(String projetId, String sprintId, String tacheId) {
        Tache tache = null;
        Iterator<Tache> it = getTachesParSprint(projetId, sprintId).iterator();

        while (it.hasNext()) {
            tache = it.next();
            if (tacheId.equals(tache.getId())) {
                return tache;
            }
        }
        return tache;
    }

    public List<Tache> getTachesParSprint(String projetId, String sprintId) {
        Sprint sprint = sprintImpl.getSprint(projetId, sprintId);
        return sprint.getTaches();
    }

    public void assignerTache(String projetId, String sprintId, String tacheId, String utilisateur) {
        getTache(projetId, sprintId, tacheId).setAssigneA(utilisateur);
    }

    public void changerStatut(String projetId, String sprintId, String tacheId, String nouveauStatut) {
        getTache(projetId, sprintId, tacheId).setStatut(nouveauStatut);
    }

    public void supprimerTache(String projetId, String sprintId, String tacheId) {
        Tache tache;
        List<Tache> laListe = getTachesParSprint(projetId, sprintId);
        Iterator<Tache> it = laListe.iterator();

        while (it.hasNext()) {
            tache = it.next();
            if (tacheId.equals(tache.getId())) {
                it.remove();
            }
        }
    }
}