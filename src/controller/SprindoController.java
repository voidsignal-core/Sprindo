package controller;
import contexte.ContexteApplication;
import view.Message;
import view.SprindoVue;
import model.*;

public class SprindoController {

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
        //TODO
        vue.afficherProjet(contexte.getProjetService().getProjets());
    }

    public void ajouterSprint() {
        //TODO
    }

    public void afficherSprints() {
        //TODO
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
