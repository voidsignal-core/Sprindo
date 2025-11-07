package ca.uqam.sprindo;

import ca.uqam.sprindo.view.Message;
import ca.uqam.sprindo.contexte.ContexteApplication;
import ca.uqam.sprindo.controller.SprindoController;
import ca.uqam.sprindo.util.SaisieUtils;

class Main {

    // Le main contient un boucle pour que l'utilisateur utilise les options
    // plusieurs fois si souhaité. Il appelle la méthode afficherMenu(), pour
    // réduire la quantité de code dans le main. Puis, un switch appelle la
    // bonne méthode selon ce qui a été choisit.

    private static void afficherMessageDeSortie() {
        System.out.print("\nFermeture de l’application ");
        for (int i = 0; i < 3; i++) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                // Ignorer
            }
            System.out.print(".");
        }

        System.out.println("\nDéconnexion réussie.");
        System.out.println("===============================");
        System.out.println("Merci d’avoir utilisé Sprindo !");
        System.out.println("===============================\n");
    }

    public static void main(String[] args) {
        ContexteApplication contexte = new ContexteApplication();
        SprindoController controller = new SprindoController(contexte, contexte.getSprindoVue());
        //controller.initialisation();//

        int choix = 0;
        System.out.println(Message.Menu.MARQUE);
        while (choix != 11) {
            choix = SaisieUtils.saisirEntierEntreBornes(Message.Menu.OPTION_MIN,
                    Message.Menu.OPTION_MAX, Message.Menu.MENU_PRINCIPAL, Message.Menu.MSG_ERREUR);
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
                    controller.afficherStat();
                    break;
                case 11:
                  afficherMessageDeSortie();
                    break;
                default:
                    System.out.println("Choix inattendu. Veuillez réessayer.");
            }
        }
    }
}
