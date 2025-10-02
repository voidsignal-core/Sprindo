/**
 *
 */
 class Principal {
     public static void main(String[] args) {
         afficherMenu();
     }
    public static void afficherMenu() {
        System.out.println("--------- SPRINDO : Gestion de projets agile -------- \n");
        System.out.println("Veuillez choisir une option: \n");
        System.out.println("      1. Ajouter un projet");
        System.out.println("      2. Afficher la liste des projets");
        System.out.println("      3. Ajouter un sprint à un projet");
        System.out.println("      4. Afficher les sprints d'un projet");
        System.out.println("      5. Ajouter une tâche à un sprint");
        System.out.println("      6. Afficher les tâches d'un sprint");
        System.out.println("      7. Assigner une tâche à un utilisateur");
        System.out.println("      8. Modifier le statut d'une tâche");
        System.out.println("      9. Supprimer une tâche");
        System.out.println("     10. Quitter l'application");
    }
}
