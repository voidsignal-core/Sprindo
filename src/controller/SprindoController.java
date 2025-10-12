package controller;
import contexte.ContexteApplication;
import util.SaisieUtils;
import view.Message;
import view.SprindoVue;
import model.*;
import service.*;

import java.time.LocalDate;
import java.util.List;

public class SprindoController {

    public void initialisation () {
        Projet projet = new Projet("1","Jénova","Hypérion Project");
        contexte.getProjetService().ajouterProjet(projet);
        LocalDate dateDebut = LocalDate.of(2000, 1, 1);
        LocalDate dateFin = LocalDate.now();
        Sprint sprint = new Sprint("1",100,"La fin du monde",dateDebut,dateFin);
        contexte.getSprintService().ajouterSprint("1",sprint);
    }
    private ContexteApplication contexte;
    private SprindoVue vue;

    public SprindoController(ContexteApplication contexte, SprindoVue vue) {
        this.contexte = contexte;
        this.vue = vue;
    }

    public void ajouterProjet () {
        Projet projet = vue.saisirProjet();
        if (projet == null) {
            vue.afficherMessage(Message.Projet.MSG_ANNULATION);
            return;
        }
        contexte.getProjetService().ajouterProjet(projet);
        vue.afficherMessage(Message.Projet.MSG_SUCCES_AJOUT);
    }

    public void afficherProjets () {
        vue.afficherProjet(contexte.getProjetService().getProjets());
    }

    public void ajouterSprint() {
        try {
            String projetID = vue.saisirIDProjetPourString(Message.Sprint.MSG_ENTREE_ID_PROJET);
            Sprint sprint = vue.saisirSprint();
            contexte.getSprintService().ajouterSprint(projetID, sprint);
        } catch (IllegalArgumentException e) {
            vue.afficherMessage(Message.ERREUR + e.getMessage());
        }
    }

    public void afficherSprints() {
        //TODO
        try {
            List<Sprint> sprint = contexte.getSprintService().getSprintsParProjet(
                    vue.saisirIDProjetPourString(Message.Sprint.MSG_AFF_ENTREE_SPRINT)
            );
            vue.afficherSprint(sprint);
            return;
        } catch (IllegalArgumentException e) {
            vue.afficherMessage(Message.ERREUR + e.getMessage());
        }
        vue.afficherMessage(Message.Menu.MSG_RETOUR_MENU);
    }

    public void ajouterTache () {
        //TODO
    }

    public void afficherTache() {
        //TODO
    }

    public void assignerTache() {
        //TODO
    }

    public void modifierTache() {
        //TODO
    }

    public void supprimerTache () {
        //TODO
    }
}
