package ca.uqam.sprindo.service;

import ca.uqam.sprindo.contexte.ContexteApplication;
import ca.uqam.sprindo.model.Projet;
import ca.uqam.sprindo.model.Sprint;
import ca.uqam.sprindo.model.Tache;
import ca.uqam.sprindo.model.Utilisateur;
import java.time.LocalDate;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;


/**
 * Classe de test JUnit pour les méthodes statiques de la classe {@link StatSprint},
 * permettant de calculer diverses statistiques liées aux sprints, tâches et utilisateurs
 * d’un projet.
 * Cette classe vérifie notamment :
 * le calcul du nombre total de sprints d’un projet ;
 * le calcul du nombre total d’utilisateurs présents dans le contexte ;
 * le calcul du nombre de tâches associées à un sprint particulier ;
 * le calcul du nombre de développeurs actifs (utilisateurs assignés aux tâches) d’un sprint ;
 * la levée correcte des exceptions en cas d’entrées invalides ou nulles.
 *
 * @see StatSprint
 * @see ContexteApplication
 * @see Projet
 * @see Sprint
 * @see Tache
 * @see Utilisateur
 */
// La première méthode (statParProjetEtParSprint) est ignorée pour les tests
// à cause de la nature I/O avec l'utilisateur (pas de fonctionnalité sur les objets à tester).
// Nous n'avons pas encore vu Mock pour traiter les tests de fonctionnalités I/O.

public class StatSprintTest {

  private ContexteApplication contexte;
  private LocalDate debut;
  private LocalDate fin;
  private Projet projet1;
  private Sprint sprint3;
  private Sprint sprint4;
  private Tache tache6;
  private Tache tache7;
  private Tache tache8;
  private Utilisateur utilisateur6;
  private Utilisateur utilisateur7;
  private Utilisateur utilisateur8;
  private String entreProjet;
  private String entreeSprint;

  /**
   * Initialise un contexte complet avec :
   * un projet contenant deux sprints ;
   * trois tâches réparties sur ces sprints ;
   * trois utilisateurs associés ;
   * les services du {@link ContexteApplication} renseignés en conséquence.
   *
   * Structure du test :
   * sprint3 possède 2 tâches (tache6, tache7) → 2 utilisateurs actifs ;
   * sprint4 possède 1 tâche (tache8) → 1 utilisateur actif ;
   * les trois utilisateurs sont ajoutés au contexte.
   */
  @Before
  public void amorcage() {
    contexte = new ContexteApplication();
    debut = LocalDate.of(2025, 1, 1);
    fin = LocalDate.of(2025, 12, 31);
    projet1 = new Projet("1", "1", "1");
    sprint3 = new Sprint("3", 3, "3", debut, fin);
    sprint4 = new Sprint("4", 4, "4", debut, fin);
    tache6 = new Tache("6", "6", "6", "6", "u6");
    tache7 = new Tache("7", "7", "7", "7", "u7");
    tache8 = new Tache("8", "8", "8", "8", "u8");
    utilisateur6 = new Utilisateur("u6", "6");
    utilisateur7 = new Utilisateur("u7", "7");
    utilisateur8 = new Utilisateur("u8", "8");
    entreProjet = "1";
    entreeSprint = "3";

    //sprint3 : 2 taches assignées et 2 utilisateurs : rattaché au projet1
    //sprint4 : 1 tache assignee et 1 utililisateur : rattaché au projet1
    contexte.getProjetService().ajouterProjet(projet1);
    contexte.getSprintService().ajouterSprint("1", sprint3);
    contexte.getSprintService().ajouterSprint("1", sprint4);
    contexte.getTacheService().ajouterTache("1", "3", tache6);
    contexte.getTacheService().ajouterTache("1", "3", tache7);
    contexte.getTacheService().ajouterTache("1", "4", tache8);
    contexte.getUtilisateurService().ajouterUtilisateur(utilisateur6);
    contexte.getUtilisateurService().ajouterUtilisateur(utilisateur7);
    contexte.getUtilisateurService().ajouterUtilisateur(utilisateur8);
  }

  /**
   * Vérifie que le nombre de sprints d’un projet est correctement calculé.
   */
  @Test
  public void calculNbSprintTest() {
    Assert.assertEquals("le nombre de Sprint est mal calculé", 2,
        StatSprint.calculNbSprint(contexte, entreProjet));
  }

  /**
   * Vérifie qu’un contexte {@code null} entraîne une {@link NullPointerException}.
   */
  @Test(expected = NullPointerException.class)
  public void calculNbSprintTestNull() {
    StatSprint.calculNbSprint(null, entreProjet);
  }

  /**
   * Vérifie qu’un identifiant de projet {@code null} déclenche une {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void calculNbSprintTestNull2() {
    StatSprint.calculNbSprint(contexte, null);
  }

  /**
   * Vérifie qu’un identifiant de projet vide déclenche une {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void calculNbSprintTestVide() {
    StatSprint.calculNbSprint(contexte, "");
  }

  /**
   * Vérifie que le nombre total d’utilisateurs présents dans le contexte
   * est correctement calculé.
   */
  @Test
  public void calculNbUtilisateurTest() {
    Assert.assertEquals("le nombre d'utilisateur du projet est mal calculé", 3,
        StatSprint.calculNbUtilisateur(contexte));
  }

  /**
   * Vérifie que l’appel avec un contexte {@code null} déclenche une {@link NullPointerException}.
   */
  @Test(expected = NullPointerException.class)
  public void calculNbUtilisateurTestNull() {
    StatSprint.calculNbUtilisateur(null);
  }

  /**
   * Vérifie le calcul correct du nombre de tâches assignées à un sprint donné.
   */
  @Test
  public void calculNbTacheParSprintTest() {
    Assert.assertEquals("le nombre de tache par sprint est mal calculé", 2,
        StatSprint.calculNbTacheParSprint(contexte, entreProjet, entreeSprint));
  }

  /**
   * Vérifie que l’appel avec un contexte {@code null} déclenche une {@link NullPointerException}.
   */
  @Test(expected = NullPointerException.class)
  public void calculNbTacheParSprintTestNull() {
    StatSprint.calculNbTacheParSprint(null, entreProjet, entreeSprint);
  }

  /**
   * Vérifie qu’un identifiant de projet {@code null} entraîne une {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void calculNbTacheParSprintTestNull2() {
    StatSprint.calculNbTacheParSprint(contexte, null, entreeSprint);
  }

  /**
   * Vérifie qu’un identifiant de sprint {@code null} entraîne une {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void calculNbTacheParSprintTestNull3() {
    StatSprint.calculNbTacheParSprint(contexte, entreProjet, null);
  }


  /**
   * Vérifie que le nombre d’utilisateurs actifs (assignés aux tâches du sprint)
   * est correctement calculé.
   */
  @Test
  public void calculNbDevActifParSprintTest() {
    Assert.assertEquals("le nombre d'utilisateur par Sprint est mal calculé", 2,
        StatSprint.calculNbDevActifParSprint(contexte, entreProjet, entreeSprint));
  }

  /**
   * Vérifie que l’appel avec un contexte {@code null} déclenche une {@link NullPointerException}.
   */
  @Test(expected = NullPointerException.class)
  public void calculNbDevActifParSprintTestNull() {
    StatSprint.calculNbDevActifParSprint(null, entreProjet, entreeSprint);
  }

  /**
   * Vérifie qu’un identifiant de projet {@code null} entraîne une {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void calculNbDevActifParSprintTestNull2() {
    StatSprint.calculNbDevActifParSprint(contexte, null, entreeSprint);
  }

  /**
   * Vérifie qu’un identifiant de sprint {@code null} entraîne une {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void calculNbDevActifParSprintTestNull3() {
    StatSprint.calculNbDevActifParSprint(contexte, entreProjet, null);
  }


}
