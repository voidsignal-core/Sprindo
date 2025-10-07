import view.Message;
import contexte.ContexteApplication;
import controller.SprindoController;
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
        ContexteApplication contexte = new ContexteApplication();
        SprindoController controller = new SprindoController(contexte,contexte.getSprindoVue());

        int choix = 0;
        System.out.println(Message.MARQUE);
        while (choix != 10) {
            choix = SaisieUtils.saisirEntierEntreBornes(Message.MENU_OPTION_MIN,
                    Message.MENU_OPTION_MAX, Message.MENU_PRINCIPAL);
            switch (choix) {
                case 1:
                    controller.ajouterProjet();
                    break;
                case 2:
                    controller.afficherProjets();
                    break;
                case 3:
                    controller.ajouterSprint();
                    break;
                case 4:
                    controller.afficherSprints();
                    break;
                case 5:
                    controller.ajouterTache();
                    break;
                case 6:
                    controller.afficherTache();
                    break;
                case 7:
                    controller.assignerTache();
                    break;
                case 8:
                    controller.modifierTache();
                    break;
                case 9:
                    controller.supprimerTache();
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
