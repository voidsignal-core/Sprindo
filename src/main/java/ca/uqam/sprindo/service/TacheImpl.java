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
        if (projetId == null || sprintId == null || t == null || projetId.isEmpty() || sprintId.isEmpty()) {
            throw new IllegalArgumentException("Le projet, le sprint ou la tache n'existe pas.");
        }
        Sprint sprint = sprintImpl.getSprint(projetId, sprintId);
        sprint.getTaches().add(t);
    }

    public Tache getTache(String projetId, String sprintId, String tacheId) {
        if (projetId == null || sprintId == null || tacheId == null || projetId.isEmpty() || sprintId.isEmpty() || tacheId.isEmpty()) {
            throw new IllegalArgumentException("Le projet, le sprint ou la tache n'existe pas.");
        }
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
        if (projetId == null || sprintId == null || projetId.isEmpty() || sprintId.isEmpty() ) {
            throw new IllegalArgumentException("Le projet ou le sprint n'existe pas.");
        }
        Sprint sprint = sprintImpl.getSprint(projetId, sprintId);
        return sprint.getTaches();
    }

    public void assignerTache(String projetId, String sprintId, String tacheId, String utilisateur) {
        if (projetId == null || sprintId == null || tacheId == null || utilisateur == null || projetId.isEmpty() || sprintId.isEmpty() || tacheId.isEmpty() || utilisateur.isEmpty()) {
            throw new IllegalArgumentException("Le projet, le sprint, la tache ou l'utilisateur n'existe pas.");
        }
        getTache(projetId, sprintId, tacheId).setAssigneA(utilisateur);
    }

    public void changerStatut(String projetId, String sprintId, String tacheId, String nouveauStatut) {
        if (projetId == null || sprintId == null || tacheId == null || nouveauStatut == null || projetId.isEmpty() || sprintId.isEmpty() || tacheId.isEmpty() || nouveauStatut.isEmpty()) {
            throw new IllegalArgumentException("Le projet, le sprint, la tache ou le nouveau statut " +
                    "n'existe pas.");
        }
        getTache(projetId, sprintId, tacheId).setStatut(nouveauStatut);
    }

    public void supprimerTache(String projetId, String sprintId, String tacheId) {
        if (projetId == null || sprintId == null || tacheId == null || projetId.isEmpty() || sprintId.isEmpty() || tacheId.isEmpty()) {
            throw new IllegalArgumentException("Le projet, le sprint ou la tache n'existe pas.");
        }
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