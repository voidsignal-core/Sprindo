package ca.uqam.sprindo.controller;

import ca.uqam.sprindo.contexte.ContexteApplication;
import ca.uqam.sprindo.model.Projet;
import ca.uqam.sprindo.model.Sprint;
import ca.uqam.sprindo.model.Tache;
import ca.uqam.sprindo.model.Utilisateur;
import ca.uqam.sprindo.service.StatSprint;
import ca.uqam.sprindo.view.Message;
import ca.uqam.sprindo.view.SprindoVue;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Contrôleur principal de l'application Sprindo.
 *
 * <p>Cette classe coordonne les actions entre la vue (console) et les services
 * du modèle (Projet, Sprint, Tâche, Utilisateur). Elle gère les opérations
 * CRUD et les interactions utilisateur via le menu.</p>
 */
public class SprindoController {

    /**
     * Vue console utilisée pour l'affichage et la saisie.
     */
    private final ContexteApplication contexte;

    /**
     * Contexte applicatif contenant les services.
     */
    private final SprindoVue vue;

    /**
     * Constructeur du contrôleur.
     *
     * @param contexte contexte applicatif contenant les services
     * @param vue      vue console pour l'affichage et la saisie
     */
    public SprindoController(ContexteApplication contexte, SprindoVue vue) {
        this.contexte = contexte;
        this.vue = vue;
    }

    /**
     * Initialise l'application avec un projet, un sprint et une tâche par défaut.
     * <p>Utilisé principalement pour tester ou démontrer la structure initiale.</p>
     */
    public void initialisation() {
        Projet projet = new Projet("1", "Jénova", "Hypérion Project");
        contexte.getProjetService().ajouterProjet(projet);

        LocalDate dateDebut = LocalDate.of(2000, 1, 1);
        LocalDate dateFin = LocalDate.now();
        Sprint sprint = new Sprint("1", 100, "La fin du monde", dateDebut, dateFin);
        contexte.getSprintService().ajouterSprint("1", sprint);

        Tache tache =
                new Tache("1", "Conquérir New York", "Pas encore de plan", Message.STATUT_FAIRE, null);
        contexte.getTacheService().ajouterTache("1", "1", tache);
    }

    /**
     * Ajoute un projet saisi par l'utilisateur.
     * Affiche un message de succès ou d'annulation.
     */
    public void ajouterProjet() {
        Projet projet = vue.saisirProjet();
        if (projet == null) {
            vue.afficherMessage(Message.Projet.MSG_ANNULATION);
            return;
        }
        contexte.getProjetService().ajouterProjet(projet);
        vue.afficherMessage(Message.Projet.MSG_SUCCES_AJOUT);
    }

    /**
     * Affiche la liste des projets existants.
     * Si aucun projet n'est présent, affiche un message approprié.
     */
    public void afficherProjets() {
        List<Projet> projets = contexte.getProjetService().getProjets();
        vue.afficherListe(projets, Message.Projet.MSG_AFF_PROJET, Message.Projet.MSG_AUNCUN_PROJET);
    }

    /**
     * Ajoute un sprint à un projet existant.
     * Gère les erreurs si l'identifiant du projet est invalide.
     */
    public void ajouterSprint() {
        try {
            String projetID = vue.saisirID(Message.Sprint.MSG_ENTREE_ID_PROJET);
            Sprint sprint = vue.saisirSprint();
            contexte.getSprintService().ajouterSprint(projetID, sprint);
            vue.afficherMessage(Message.Sprint.MSG_SUCCES_AJOUT);
        } catch (IllegalArgumentException | NoSuchElementException e) {
            vue.afficherMessage(Message.ERREUR + e.getMessage());
        }
    }

    /**
     * Affiche les sprints d'un projet donné.
     * Affiche un message d'erreur si le projet est introuvable.
     */
    public void afficherSprints() {
        try {
            List<Sprint> sprint = contexte.getSprintService()
                    .getSprintsParProjet(vue.saisirID(Message.Sprint.MSG_AFF_ENTREE_PROJET));
            vue.afficherListe(sprint, Message.Sprint.MSG_AFF_SPRINT, Message.Sprint.MSG_AUNCUN_SPRINT);
            return;
        } catch (IllegalArgumentException e) {
            vue.afficherMessage(Message.ERREUR + e.getMessage());
        }
        vue.afficherMessage(Message.Menu.MSG_RETOUR_MENU);
    }

    /**
     * Ajoute une tâche à un sprint existant.
     * Gère les erreurs si les identifiants sont invalides.
     */
    public void ajouterTache() {
        try {
            String projetID = vue.saisirID(Message.Tache.MSG_ENTREE_ID_PROJET);
            String sprint = vue.saisirID(Message.Tache.MSG_ENTREE_ID_SPRINT);
            Tache tache = vue.saisirTache();

            contexte.getTacheService().ajouterTache(projetID, sprint, tache);
            vue.afficherMessage(Message.Tache.MSG_SUCCES_AJOUT);
        } catch (IllegalArgumentException | NoSuchElementException e) {
            vue.afficherMessage(Message.ERREUR + e.getMessage());
        }
    }

    /**
     * Affiche les tâches d'un sprint donné.
     * Affiche un message d'erreur si les identifiants sont invalides.
     */
    public void afficherTache() {
        try {
            List<Tache> taches = contexte.getTacheService()
                    .getTachesParSprint(vue.saisirID(Message.Tache.MSG_AFF_ENTREE_PROJET),
                            vue.saisirID(Message.Tache.MSG_AFF_ENTREE_SPRINT));
            vue.afficherListe(taches, Message.Tache.MSG_AFF_TACHE, Message.Tache.MSG_AUNCUN_TACHE);

        } catch (IllegalArgumentException | NoSuchElementException e) {
            vue.afficherMessage(Message.ERREUR + e.getMessage());
        }
    }

    /**
     * Assigne une tâche à un utilisateur.
     * Si l'utilisateur n'existe pas, il est créé avant l'assignation.
     */
    public void assignerTache() {
        try {
            String projetId = vue.saisirID(Message.Tache.MSG_ENTREE_ID_PROJET);
            String sprintId = vue.saisirID(Message.Tache.MSG_ENTREE_ID_SPRINT);
            String tacheId = vue.saisirID(Message.Tache.MSG_ENTREE_ID_TACHE);
            String nomUtilisateur = vue.saisirID(Message.Tache.MSG_ENTREE_NOM_UTILISATEUR);
            Utilisateur utilistaeur = contexte.getUtilisateurService().getUtilisateur(nomUtilisateur);

            if (utilistaeur == null) {
                vue.afficherMessage(Message.Utilisateur.MSG_CREE_UTILISATEUR);
                String role = vue.saisirID(Message.Utilisateur.MSG_ENTRRE_ROLE);
                Utilisateur utilisateur = new Utilisateur(nomUtilisateur, role);
                contexte.getUtilisateurService().ajouterUtilisateur(utilisateur);
                vue.afficherMessage(Message.Utilisateur.MSG_SUCCES_AJOUT);
            }

            contexte.getTacheService().assignerTache(projetId, sprintId, tacheId, nomUtilisateur);
            vue.afficherMessage(Message.Tache.MSG_SUCCES_ASIG_UTILISATEUR);
        } catch (IllegalArgumentException | NoSuchElementException e) {
            vue.afficherMessage(Message.ERREUR + e.getMessage());
        }
    }

    /**
     * Modifie le statut d'une tâche existante.
     * Gère les erreurs si les identifiants sont invalides.
     */
    public void modifierTache() {
        try {
            String projetId = vue.saisirID(Message.Tache.MSG_ENTREE_ID_PROJET);
            String sprintId = vue.saisirID(Message.Tache.MSG_ENTREE_ID_SPRINT);
            String tacheId = vue.saisirID(Message.Tache.MSG_ENTREE_ID_TACHE);
            String nouvelleTache = vue.saisirID(Message.Tache.MSG_ENTREE_NOUVEAU_STATUT);

            contexte.getTacheService().changerStatut(projetId, sprintId, tacheId, nouvelleTache);
            vue.afficherMessage(Message.Tache.MSG_SUCCES_MODIF);
        } catch (IllegalArgumentException | NoSuchElementException e) {
            vue.afficherMessage(Message.ERREUR + e.getMessage());
        }
    }

    /**
     * Supprime une tâche d'un sprint donné.
     * Gère les erreurs si les identifiants sont invalides.
     */
    public void supprimerTache() {
        try {
            String projetId = vue.saisirID(Message.Tache.MSG_ENTREE_ID_PROJET);
            String sprintId = vue.saisirID(Message.Tache.MSG_ENTREE_ID_SPRINT);
            String tacheId = vue.saisirID(Message.Tache.MSG_ENTREE_ID_TACHE);

            contexte.getTacheService().supprimerTache(projetId, sprintId, tacheId);
            vue.afficherMessage(Message.Tache.MSG_SUCCES_SUPPRESSION);
        } catch (IllegalArgumentException | NoSuchElementException e) {
            vue.afficherMessage(Message.ERREUR + e.getMessage());
        }

    }

    public void afficherStat() {
        StatSprint.statParProjetEtParSprint(contexte);
    }
}
