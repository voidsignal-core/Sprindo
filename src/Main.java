import java.util.Scanner;

 class Principal {

     // Le main contient un boucle pour que l'utilisateur utilise les options
     // plusieurs fois si souhaité. Il appelle la méthode afficherMenu(), pour
     // réduire la quantité de code dans le main. Puis, un switch appelle la
     // bonne méthode selon ce qui a été choisit.
     public static void main(String[] args) {
         int choix = 0;
         while (choix != 10){
             afficherMenu();
             Scanner scanner = new Scanner(System.in);
             choix = scanner.nextInt();
                     switch (choix) {
                         case 1:
                             //ajouterProjet();
                             break;
                         case 2:
                             //afficherProjets();
                             break;
                         case 3:
                             //ajouterSprint();
                             break;
                         case 4:
                             //afficherSprints();
                             break;
                         case 5:
                             //ajouterTache();
                             break;
                         case 6:
                             //afficherTaches();
                             break;
                         case 7:
                             //assignerTache();
                             break;
                         case 8:
                             //modifierTache();
                             break;
                         case 9:
                             //supprimerTache();
                             break;
                         case 10:
                             System.out.println("Au revoir! À bientôt!");
                             break;
                         default:
                             System.out.println("Entrée invalide. Assurez-vous d'entrer un nombre entre 1 et 10!");
                     }
         }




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
