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

  //NbSprint
  @Test
  public void calculNbSprintTest() {
    Assert.assertEquals("le nombre de Sprint est mal calculé", 2,
        StatSprint.calculNbSprint(contexte, entreProjet));
  }

  @Test(expected = NullPointerException.class)
  public void calculNbSprintTestNull() {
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

  @Test(expected = NullPointerException.class)
  public void calculNbUtilisateurTestNull() {
    StatSprint.calculNbUtilisateur(null);
  }

  //NbTache/Sprint
  @Test
  public void calculNbTacheParSprintTest() {
    Assert.assertEquals("le nombre de tache par sprint est mal calculé", 2,
        StatSprint.calculNbTacheParSprint(contexte, entreProjet, entreeSprint));
  }

  @Test(expected = NullPointerException.class)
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

  @Test(expected = NullPointerException.class)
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


}
