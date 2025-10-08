package view;

public class Message {

    public static final String ANNULATION = " (laisser vide pour annuler) : ";

    //-------------
    // SECTION MENU
    //-------------
    public static class Menu {
        public static final int OPTION_MIN = 1;
        public static final int OPTION_MAX = 10;

        public static final String MARQUE = "--------- SPRINDO : Gestion de projets agile -------- \n";

        public static final String MENU_PRINCIPAL = """
            \t 1. Ajouter un projet
            \t 2. Afficher les projets
            \t 3. Ajouter un sprint
            \t 4. Afficher les sprints
            \t 5. Ajouter une tâche
            \t 6. Afficher les tâches
            \t 7. Assigner une tâche
            \t 8. Modifier une tâche
            \t 9. Supprimer une tâche
            \t 10. Quitter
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
}
