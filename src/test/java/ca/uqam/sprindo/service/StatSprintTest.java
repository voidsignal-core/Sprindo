package ca.uqam.sprindo.service;

import ca.uqam.sprindo.contexte.ContexteApplication;
import ca.uqam.sprindo.controller.SprindoController;
import ca.uqam.sprindo.model.Projet;
import ca.uqam.sprindo.model.Sprint;
import ca.uqam.sprindo.model.Tache;
import ca.uqam.sprindo.model.Utilisateur;
import ca.uqam.sprindo.view.SprindoVue;
import java.time.LocalDate;
import junit.framework.TestCase;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class StatSprintTest extends TestCase {

// première méthode ignorée à cause de la nature I/O avec l'utilisateur
// (pas de fonctionnalité sur les objets)


  private ContexteApplication contexte = new ContexteApplication();
  private SprindoVue vue = new SprindoVue();
  private SprindoController controller = new SprindoController(contexte, vue);
  private ProjetImpl projetService = new ProjetImpl();
  private SprintImpl sprintService = new SprintImpl(projetService);
  private TacheImpl tacheService = new TacheImpl(projetService, sprintService);
  private UtilisateurImpl utilisateurService = new UtilisateurImpl();
  private LocalDate debut = LocalDate.of(2025, 1, 1);
  private LocalDate fin = LocalDate.of(2025, 12, 31);
  private Projet projet1 = new Projet("1", "1", "1");
  private Sprint sprint3 = new Sprint("3", 3, "3", debut, fin);
  private Sprint sprint4 = new Sprint("4", 4, "4", debut, fin);
  private Tache tache6 = new Tache("6", "6", "6", "6", "u6");
  private Tache tache7 = new Tache("7", "7", "7", "7", "u7");
  private Tache tache8 = new Tache("8", "8", "8", "8", "u8");
  private Utilisateur utilisateur6 = new Utilisateur("u6", "6");
  private Utilisateur utilisateur7 = new Utilisateur("u7", "7");
  private Utilisateur utilisateur8 = new Utilisateur("u8", "8");
  private String entreProjet = "1";
  private String entreeSprint = "3";

  //NbSprint
  @Test
  public void calculNbSprintTest() {
    Assert.assertEquals("le nombre de Sprint est mal calculé", 3,
        StatSprint.calculNbSprint(contexte, entreProjet));
  }

  @Test(expected = IllegalArgumentException.class)
  public void ccalculNbSprintTestNull() {
    StatSprint.calculNbSprint(null, entreProjet);
  }

  @Test(expected = IllegalArgumentException.class)
  public void calculNbSprintTestNull2() {
    StatSprint.calculNbSprint(contexte, null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void calculNbSprintTestVide() {
    StatSprint.calculNbSprint(contexte, "");
  }

  //NbUtilisateur
  @Test
  public void calculNbUtilisateurTest() {
    Assert.assertEquals("le nombre d'utilisateur du projet est mal calculé", 3,
        StatSprint.calculNbUtilisateur(contexte));
  }

  @Test(expected = IllegalArgumentException.class)
  public void calculNbUtilisateurTestNull() {
    StatSprint.calculNbUtilisateur(null);
  }

  //NbTache/Sprint
  @Test
  public void calculNbTacheParSprintTest() {
    Assert.assertEquals("le nombre de tache par sprint est mal calculé", 2,
        StatSprint.calculNbTacheParSprint(contexte, entreProjet, entreeSprint));
  }

  @Test(expected = IllegalArgumentException.class)
  public void calculNbTacheParSprintTestNull() {
    StatSprint.calculNbTacheParSprint(null, entreProjet, entreeSprint);
  }

  @Test(expected = IllegalArgumentException.class)
  public void calculNbTacheParSprintTestNull2() {
    StatSprint.calculNbTacheParSprint(contexte, null, entreeSprint);
  }


  @Test(expected = IllegalArgumentException.class)
  public void calculNbTacheParSprintTestNull3() {
    StatSprint.calculNbTacheParSprint(contexte, entreProjet, null);
  }


  //NbDevActif/Sprint
  @Test
  public void calculNbDevActifParSprintTest() {
    Assert.assertEquals("le nombre d'utilisateur par Sprint est mal calculé", 2,
        StatSprint.calculNbDevActifParSprint(contexte, entreProjet, entreeSprint));
  }

  @Test(expected = IllegalArgumentException.class)
  public void calculNbDevActifParSprintTestNull() {
    StatSprint.calculNbDevActifParSprint(null, entreProjet, entreeSprint);
  }

  @Test(expected = IllegalArgumentException.class)
  public void calculNbDevActifParSprintTestNull2() {
    StatSprint.calculNbDevActifParSprint(contexte, null, entreeSprint);
  }

  @Test(expected = IllegalArgumentException.class)
  public void calculNbDevActifParSprintTestNull3() {
    StatSprint.calculNbDevActifParSprint(contexte, entreProjet, null);
  }

  @Before
  public void amorcage() {

    //sprint3 à 2 tache, 2 util
    //sprint4 a 1 tache, 1 util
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
}
