import view.Message;
import util.SaisieUtils;

class main {

    // Le main contient un boucle pour que l'utilisateur utilise les options
    // plusieurs fois si souhaité. Il appelle la méthode afficherMenu(), pour
    // réduire la quantité de code dans le main. Puis, un switch appelle la
    // bonne méthode selon ce qui a été choisit.

    private static void afficherMessageDeSortie() {
        System.out.print("\nFermeture de l’application");
        for (int i = 0; i < 3; i++) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                // Ignorer
            }
            System.out.print(".");
        }

        System.out.println("\nDéconnexion réussie.");
        System.out.println("==============================");
        System.out.println("Merci d’avoir utilisé Sprindo !");
        System.out.println("==============================\n");
    }

    public static void main(String[] args) {
        int choix = 0;
        System.out.println(Message.MARQUE);
        while (choix != 10) {
            choix = SaisieUtils.saisirEntierEntreBornes(1, 10, Message.MENU_PRINCIPAL);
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
                    afficherMessageDeSortie();
                    break;
                default:
                    System.out.println(Message.MSG_ERREUR);
            }
        }
    }
}
