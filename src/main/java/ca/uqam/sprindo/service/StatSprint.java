package ca.uqam.sprindo.service;

import ca.uqam.sprindo.model.Sprint;
import ca.uqam.sprindo.view.Message;

import java.util.Scanner;

public class StatSprint {

    public static void afficherStats() {
        String entreeSprint = null;
        String entreeProjet = null;
        Sprint s = null;
        Scanner scanner = new Scanner(System.in);

        afficheTotalSprintUtilisateur();

        //demande un projet et un sprint
        while (entreeSprint == null || !entreeProjet.equals("-1")) {
            System.out.println(Message.Stat.MSG_SOL_PROJET);
            entreeProjet = scanner.nextLine();

            if (!entreeProjet.equals("-1")) {
                System.out.println(Message.Stat.MSG_SOL_SPRINT);
                entreeSprint = scanner.nextLine();
                try {
                    //TODO trouver l'objet : s = *******.getSprint(entreeProjet, entreeSprint)
                } catch (IllegalArgumentException e) {
                    System.out.println(Message.Stat.MSG_ERR_SPRINT_UTIL);
                    entreeSprint = null;
                }
            }
        }
        if (s != null) {
            AfficheTotalTacheDevParSprint(s);
        }
    }

public static void afficheTotalSprintUtilisateur() {
    int nbSprint = 0;
    int nbUtilisateur = 0;

    System.out.println(Message.Stat.MSG_PRES_SPRINT_UTIL);
    System.out.println(Message.Stat.MSG_NB_SPRINT + nbSprint);
    System.out.println(Message.Stat.MSG_NB_UTULISATEUR + nbUtilisateur);
}

public static void AfficheTotalTacheDevParSprint(Sprint s) {
    int nbTache = 0;
    int nbDevActif = 0;

    System.out.println(Message.Stat.MSG_NB_TACHE + s.getId() + ": " + nbTache);
    System.out.println(Message.Stat.MSG_NB_DEV_ACTIF + s.getId() + ": " + nbDevActif);
}
}
