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
        while (entreeSprint == null || !entreeProjet.equals("-1")) {
            System.out.println(Message.Stat.MSG_SOL_PROJET);
            entreeProjet = scanner.nextLine();

            if (!entreeProjet.equals("-1")) {
                System.out.println(Message.Stat.MSG_SOL_SPRINT);
                entreeSprint = scanner.nextLine();
                try {
                    totalTacheDevParSprint(contexte.getSprintService().getSprint(entreeProjet, entreeSprint));
                } catch (IllegalArgumentException e) {
                    System.out.println(Message.Stat.MSG_ERR_SPRINT_UTIL);
                    entreeSprint = null;
                }
            }
        }
    }

    public static void afficherTotalSprintUtilisateur(ContexteApplication contexte) {
        int nbSprint = (int) contexte.getSprintService().getSprintsParProjet("1").stream()
                .count();
        int nbUtilisateur = (int) contexte.getUtilisateurService().getUtilisateurs().stream()
                .count();

        System.out.println(Message.Stat.MSG_PRES_SPRINT_UTIL);
        System.out.println(Message.Stat.MSG_NB_SPRINT + nbSprint);
        System.out.println(Message.Stat.MSG_NB_UTULISATEUR + nbUtilisateur);
    }

    private static void totalTacheDevParSprint(Sprint s) {
        int nbTache = s.getTaches().size();
        int nbDevActif = (int) s.getTaches().stream()
                .map(t -> t.getAssigneA())
                .distinct()
                .count();

        System.out.println(Message.Stat.MSG_NB_TACHE + s.getId() + ": " + nbTache);
        System.out.println(Message.Stat.MSG_NB_DEV_ACTIF + s.getId() + ": " + nbDevActif);
    }
}
