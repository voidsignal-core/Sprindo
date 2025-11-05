package ca.uqam.sprindo.service;

import ca.uqam.sprindo.contexte.ContexteApplication;
import ca.uqam.sprindo.model.Sprint;
import ca.uqam.sprindo.view.Message;

import java.util.Scanner;

public class StatSprint {

    public static void afficherTotalTacheDevParSprint(ContexteApplication contexte) {
        String entreeSprint = null;
        String entreeProjet = null;
        Scanner scanner = new Scanner(System.in);

        //demande un projet et un sprint
        while (entreeProjet == null || !entreeProjet.equals("q")) {
            System.out.println(Message.Stat.MSG_SOL_PROJET);
            entreeProjet = scanner.nextLine();

            if (!entreeProjet.equals("q")) {
                try {
                    afficherTotalSprintUtilisateur(contexte, entreeProjet);
                    System.out.println(Message.Stat.MSG_SOL_SPRINT);
                    entreeSprint = scanner.nextLine();
                    afficherTotalTacheDevParSprint(contexte, entreeProjet, entreeSprint);
                } catch (IllegalArgumentException e) {
                    System.out.println(Message.Stat.MSG_ERR_SPRINT_UTIL);
                    entreeProjet = null;
                }
            }
        }
    }

    private static void afficherTotalSprintUtilisateur(ContexteApplication contexte, String entreProjet) {
        int nbSprint = (int) contexte.getSprintService().getSprintsParProjet(entreProjet).stream()
                .count();
        int nbUtilisateur = (int) contexte.getUtilisateurService().getUtilisateurs().stream()
            .distinct()
            .count();

        System.out.println(Message.Stat.MSG_PRES_SPRINT_UTIL);
        System.out.println(Message.Stat.MSG_NB_SPRINT + nbSprint);
        System.out.println(Message.Stat.MSG_NB_UTULISATEUR + nbUtilisateur + "\n");
    }

    private static void afficherTotalTacheDevParSprint(ContexteApplication contexte, String entreeProjet,
                                                 String entreeSprint) {
        int nbTache = contexte.getTacheService().getTachesParSprint(entreeProjet, entreeSprint).size();
        int nbDevActif = (int) contexte.getTacheService().getTachesParSprint(entreeProjet, entreeSprint).stream()
                .map(t -> t.getAssigneA())
                .distinct()
                .count();

        System.out.println(Message.Stat.MSG_NB_TACHE + entreeSprint + ": " + nbTache);
        System.out.println(Message.Stat.MSG_NB_DEV_ACTIF + entreeSprint + ": " + nbDevActif+ "\n");
    }
}
