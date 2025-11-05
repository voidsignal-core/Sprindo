package ca.uqam.sprindo.service;

import ca.uqam.sprindo.contexte.ContexteApplication;
import ca.uqam.sprindo.view.Message;
import java.util.Scanner;

public class StatSprint {

  public static void statParProjetEtParSprint(ContexteApplication contexte) {
    String entreeSprint = null;
    String entreeProjet = null;
    Scanner scanner = new Scanner(System.in);

    //demande un projet et un sprint
    while (entreeProjet == null || !entreeProjet.equals("m")) {
      System.out.println(Message.Stat.MSG_SOL_PROJET);
      entreeProjet = scanner.nextLine();

      if (!entreeProjet.equals("m")) {
        try {
          System.out.println(Message.Stat.MSG_PRES_SPRINT_UTIL);
          System.out.println(Message.Stat.MSG_NB_SPRINT + calculNbSprint(contexte, entreeProjet);
          System.out.println(
              Message.Stat.MSG_NB_UTULISATEUR + calculNbUtilisateur(contexte) + "\n");
          System.out.println(Message.Stat.MSG_SOL_SPRINT);
          entreeSprint = scanner.nextLine();
          System.out.println(
              Message.Stat.MSG_NB_TACHE + entreeSprint + ": " + calculNbTacheParSprint(contexte,
                  entreeProjet, entreeSprint));
          System.out.println(
              Message.Stat.MSG_NB_DEV_ACTIF + entreeSprint + ": " + calculNbDevActifParSprint(
                  contexte, entreeProjet, entreeSprint) + "\n");
        } catch (IllegalArgumentException e) {
          System.out.println(Message.Stat.MSG_ERR_SPRINT_UTIL);
          entreeProjet = null;
        }
      }
    }
  }


  private static int calculNbSprint(ContexteApplication contexte, String entreProjet) {
    int nbSprint = (int) contexte.getSprintService().getSprintsParProjet(entreProjet).stream()
        .count();
    return nbSprint;
  }

  private static int calculNbUtilisateur(ContexteApplication contexte) {
        return (int) contexte.getUtilisateurService().getUtilisateurs().stream()
        .distinct()
        .count();
  }

  public static int calculNbTacheParSprint(ContexteApplication contexte, String entreeProjet,
      String entreeSprint) {
    return contexte.getTacheService().getTachesParSprint(entreeProjet, entreeSprint).size();
  }

  public static int calculNbDevActifParSprint(ContexteApplication contexte, String entreeProjet,
      String entreeSprint) {
    return (int) contexte.getTacheService().getTachesParSprint(entreeProjet, entreeSprint).stream()
        .map(t -> t.getAssigneA())
        .distinct()
        .count();
  }
}
