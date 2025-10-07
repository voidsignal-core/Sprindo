package view;

public class Message {

    //--------------
    // SECTION BORNE
    //--------------
    public static final int MENU_OPTION_MIN = 1;
    public static final int MENU_OPTION_MAX = 10;

    //----------------
    // SECTION MESSAGE
    //----------------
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

    public static final String MSG_ERREUR = "Entrée invalide. Assurez-vous d'entrer un nombre entre 1 et 10!\n";
}
