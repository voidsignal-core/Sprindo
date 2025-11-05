package ca.uqam.sprindo.view;

public class Message {

    public static final String ANNULATION = " (laisser vide pour annuler) : ";
    public static final String ERREUR = "Erreur ! ";

    public static final String STATUT_FAIRE = "À faire";
    public static final String STATUT_COURS = "En cours";
    public static final String STATUT_TERMINER = "Terminer";

    public static final String[] STATUTS = {STATUT_FAIRE, STATUT_COURS, STATUT_TERMINER};

    //-------------
    // SECTION MENU
    //-------------
    public static class Menu {
        public static final int OPTION_MIN = 1;
        public static final int OPTION_MAX = 11;

        public static final String MARQUE = "--------- SPRINDO : Gestion de projets agile -------- \n";

        public static final String MENU_PRINCIPAL = """
            \t 1. Ajouter un projet
            \t 2. Afficher la liste des projets
            \t 3. Ajouter un sprint à un projet
            \t 4. Afficher les sprints dʼun projet
            \t 5. Ajouter une tâche à un sprint
            \t 6. Afficher les tâches dʼun sprint
            \t 7. Assigner une tâche à un utilisateur
            \t 8. Modifier le statut dʼune tâche
            \t 9. Supprimer une tâche
            \t 10. Afficher les statistiques
            \t 11. Quitter
            \n Veuillez entrer votre choix :
            """;

        public static final String MSG_RETOUR_MENU = "\nAction terminée. Retour au menu principal...\n";

        public static final String MSG_ERREUR = "Entrée invalide. Assurez-vous d'entrer un nombre entre "
                + OPTION_MIN + " et " + OPTION_MAX + "!\n";
    }

    //---------------
    // SECTION PROJET
    //---------------
    public static class Projet {
        public static final String MSG_ID = "Veuillez entrer un ID pour le projet" + ANNULATION;
        public static final String MSG_NOM = "Veuillez entrer un nom pour le projet" + ANNULATION;
        public static final String MSF_DESC = "Veuillez entrer une description pour le projet" + ANNULATION;


        public static final String MSG_ANNULATION = "*** OPERATION ANNULEE ! ***\n";
        public static final String MSG_SUCCES_AJOUT = "==> Projet crée avec succès ! <==\n";
        public static final String MSG_AFF_PROJET = "Projets enregistrés — état actuel du tableau de bord :\n";
        public static final String MSG_AUNCUN_PROJET = "*** Aucun projet enregistré pour le moment. ***\n";
    }

    //---------------
    // SECTION SPRINT
    //---------------
    public static class Sprint {
        public static final String MSG_ENTREE_ID_PROJET = "Veuillez entrer l’identifiant du projet auquel ce sprint appartient : ";
        public static final String MSG_ENTREE_ID_SPRINT = "Veuillez entrer l’identifiant du sprint : ";
        public static final String MSG_ENTREE_NO_SPRINT = "Veuillez entrer le numéro du sprint : ";
        public static final String MSG_ENTREE_OBJ_SPRINT = "Veuillez entrer l’objectif du sprint : ";
        public static final String MSG_ENTREE_DATE_DEBUT = "Veuillez entrer la date de début (AAAA-MM-JJ) : ";
        public static final String MSG_ENTREE_DATE_FIN = "Veuillez entrer la date de fin (AAAA-MM-JJ) : ";

        public static final String MSG_ERR_PROJET_INEXISTANT = "Projet introuvable : impossible d’ajouter le sprint.";
        public static final String MSG_ERR_SPRINT_EXISTANT = "Identifiant de sprint déjà utilisé pour ce projet.";
        public static final String MSG_ERR_FORMAT_DATE = "Format de date invalide. Veuillez utiliser AAAA-MM-JJ.";
        public static final String MSG_ERR_SPRINT_INEXISTANT = "Sprint introuvable pour ce projet.";
        public static final String MSG_ERR_FIN_AVANT_DEBUT = "La date de fin ne peut pas être antérieure à la date de début.";

        public static final String MSG_SUCCES_AJOUT = "✔️ Sprint ajouté au projet avec succès.\n";
        public static final String MSG_AFF_SPRINT = "Sprints enregistrés — état actuel du tableau de bord :\n";
        public static final String MSG_AFF_ENTREE_PROJET = "Veuillez entrer le nom ou l’identifiant du projet pour afficher ses sprints : ";
        public static final String MSG_PROJET_INTROUVABLE = "Projet introuvable. Veuillez vérifier l'identifiant.";
        public static final String MSG_AUNCUN_SPRINT = "*** Aucun sprint enregistré dans le projet pour le moment. ***\n";
    }

    //--------------
    // SECTION TACHE
    //--------------
    public static class Tache {
        public static final String MSG_ENTREE_ID_PROJET = "Veuillez entrer l’identifiant du projet auquel cette tache appartient : ";
        public static final String MSG_ENTREE_ID_SPRINT = "Veuillez entrer l’identifiant du sprint auquel cette tache appartient : ";;
        public static final String MSG_ENTREE_ID_TACHE = "Veuillez entrer l’identifiant de la tache : ";
        public static final String MSG_ENTREE_NOM_UTILISATEUR = "Veuillez entrer le nom de l'utilisateur à associer à cette tache : ";
        public static final String MSG_ENTREE_TITRE_TACHE = "Veuillez entrer le titre de la tache : ";
        public static final String MSG_ENTREE_DESC_TACHE = "Veuillez entrer la description de la tache : ";
        public static final String MSG_ENTREE_NOUVEAU_STATUT = "Entrez le nouveau statut de la tâche (À faire, En cours, Terminée) : ";


        public static final String MSG_SUCCES_AJOUT = "✔️ Tache ajouté au sprint avec succès.\n";
        public static final String MSG_SUCCES_ASIG_UTILISATEUR = "✔️ Tâche assignée avec succès.\n";
        public static final String MSG_SUCCES_MODIF = "✔️ Tâche modifiée avec succès.";
        public static final String MSG_AFF_TACHE = "Taches enregistrés — état actuel du tableau de bord :\n";
        public static final String MSG_AUNCUN_TACHE = "*** Aucun sprint enregistré dans le projet pour le moment. ***\n";
        public static final String MSG_AFF_ENTREE_PROJET = "Veuillez entrer l’identifiant du projet pour afficher les taches : ";
        public static final String MSG_AFF_ENTREE_SPRINT = "Veuillez entrer l’identifiant du sprint pour afficher les taches : ";
        public static final String MSG_SUCCES_SUPPRESSION = "✔️ Tâche supprimée avec succès.";
    }

    //-------------
    // SECTION USER
    //-------------
    public static class Utilisateur {
        public static final String MSG_CREE_UTILISATEUR = "Utilisateur non trouvé. Création d'un nouvel utilisateur. ";
        public static final String MSG_ENTRRE_ROLE = "Entrez le rôle de l'utilisateur (PO, SM, Dev) : ";
        public static final String MSG_SUCCES_AJOUT = "Utilisateur créé avec succès.";
    }
    //---------------
    // SECTION STATISTIQUE
    //---------------
    public static class Stat {
        public static final String MSG_PRES_SPRINT_UTIL = "Voici les statistiques de vos projets :";
        public static final String MSG_NB_SPRINT = "Nombre total de sprint : ";
        public static final String MSG_NB_UTULISATEUR = "Nombre total d'utilisateur : ";
        public static final String MSG_SOL_SPRINT = "Veuillez entrer un numéro de sprint valide :";
        public static final String MSG_SOL_PROJET = "Veuillez entrer un numéro de projet valide (ou \"m\" pour " +
                "retourner au menu):";
        public static final String MSG_ERR_SPRINT_UTIL = "Numéro de sprint ou de projet invalide. Recommencez.";
        public static final String MSG_NB_TACHE = "Nombre de tâches pour pour le sprint ";
        public static final String MSG_NB_DEV_ACTIF = "Nombre de développeur(s) actif(s) dʼaprès les tâches qui leur " +
                "sont assignées pour pour le sprint ";
    }
}
