package ca.uqam.sprindo.service;

import ca.uqam.sprindo.contexte.ContexteApplication;
import ca.uqam.sprindo.view.Message;
import java.util.Scanner;

/**
 * Classe qui affiche les statistiques des sprints.
 *
 * @author l'équipe G-PA-DI-D
 * @version 5 déc, 2025
 */
public class StatSprint {

  /**
   * Affiche les statistiques liées aux projets et aux sprints
   *
   * @param contexte toutes les informations stockées jusqu'à maintenant
   */
  public static void statParProjetEtParSprint(ContexteApplication contexte) {
    String entreeSprint;
    String entreeProjet = "";
    Scanner scanner = new Scanner(System.in);

    //demande un projet et un sprint
    while (!entreeProjet.equals("m")) {
      System.out.println(Message.Stat.MSG_SOL_PROJET);
      entreeProjet = scanner.nextLine();

      if (!entreeProjet.equals("m")) {
        System.out.println(Message.Stat.MSG_PRES_SPRINT_UTIL);
        System.out.println(Message.Stat.MSG_NB_SPRINT + calculNbSprint(contexte, entreeProjet));
        System.out.println(
                Message.Stat.MSG_NB_UTULISATEUR + calculNbUtilisateur(contexte) + "\n");
        System.out.println(Message.Stat.MSG_SOL_SPRINT);

        entreeSprint = scanner.nextLine();
        System.out.println(Message.Stat.MSG_NB_TACHE + entreeSprint + " : "
                + calculNbTacheParSprint(contexte, entreeProjet, entreeSprint));
        System.out.println(Message.Stat.MSG_NB_DEV_ACTIF + entreeSprint + " : "
                + calculNbDevActifParSprint(contexte, entreeProjet, entreeSprint) + "\n");
      }
    }
  }

  /**
   * Compte le nombre de sprints dans un projet passé en paramètre
   *
   * @param contexte toutes les informations stockées jusqu'à maintenant
   * @param entreeProjet projet dans lequel on veut compter le nombre de sprints
   * @return le nombre de sprints dans le projet
   */
  public static int calculNbSprint(ContexteApplication contexte, String entreeProjet) {
    return (int) contexte.getSprintService().getSprintsParProjet(entreeProjet).stream()
            .count();
  }

  /**
   * Compte le nombre d'utilisateurs ajoutés jusqu'à maintenant
   *
   * @param contexte toutes les informations stockées jusqu'à maintenant
   * @return le nombre d'utilisateurs
   */
  public static int calculNbUtilisateur(ContexteApplication contexte) {
    return (int) contexte.getUtilisateurService().getUtilisateurs().stream()
            .distinct()
            .count();
  }

  /**
   * Compte le nombre de tâches dans un sprint passé en paramètre
   *
   * @param contexte toutes les informations stockées jusqu'à maintenant
   * @param entreeProjet projet dans lequel se trouve le sprint
   * @param entreeSprint sprint dans lequel on veut compter le nombre de tâches
   * @return le nombre de tâches dans le sprint
   */
  public static int calculNbTacheParSprint(ContexteApplication contexte, String entreeProjet,
                                           String entreeSprint) {
    return contexte.getTacheService().getTachesParSprint(entreeProjet, entreeSprint).size();
  }

  /**
   * Compte le nombre d'utilisateurs actifs dans un sprint passé en paramètre
   *
   * @param contexte toutes les informations stockées jusqu'à maintenant
   * @param entreeProjet projet dans lequel se trouve le sprint
   * @param entreeSprint sprint dans lequel on veut compter le nombre d'utilisateurs actifs
   * @return le nombre d'utilisateurs actifs dans le sprint
   */
  public static int calculNbDevActifParSprint(ContexteApplication contexte, String entreeProjet,
                                              String entreeSprint) {
    return (int) contexte.getTacheService().getTachesParSprint(entreeProjet, entreeSprint).stream()
            .map(t -> t.getAssigneA())
            .distinct()
            .count();
  }
}
