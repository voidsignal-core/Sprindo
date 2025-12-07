package ca.uqam.sprindo.service;

import ca.uqam.sprindo.model.Projet;
import ca.uqam.sprindo.model.Sprint;
import ca.uqam.sprindo.model.Tache;
import ca.uqam.sprindo.model.Utilisateur;
import java.time.LocalDate;
import java.util.Arrays;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

/**
 * Classe de test JUnit pour la classe TacheImpl.
 *
 * <p>Cette classe teste toutes les fonctionnalités principales de {@code TacheImpl} :
 * ajout d’une tâche à un sprint (ajouterTacheTest) ;
 * récupération d’une tâche par projet, sprint et identifiant (getTacheTest) ;
 * récupération de la liste des tâches d’un sprint (getTachesParSprintTest) ;
 * assignation d’une tâche à un utilisateur (assignerTacheTest) ;
 * changement du statut d’une tâche (changerStatutTest) ;
 * suppression d’une tâche d’un sprint (supprimerTacheTest) ;
 * vérification des exceptions pour les paramètres null ou vides.
 * Le jeu de test met en place :
 * un projet;
 * un sprint associé au projet ;
 * une tâche associée au sprint ;
 * un utilisateur pour tester l’assignation.
 */
public class TacheImplTest {

  private ProjetImpl pi;
  private SprintImpl si;
  private TacheImpl ti;
  private LocalDate debut;
  private LocalDate fin;
  private Tache t;
  private Sprint s;
  private Projet p;
  private Utilisateur u;

  @Before
  public void amorcage() {
    pi = new ProjetImpl();
    si = new SprintImpl(pi);
    ti = new TacheImpl(pi, si);
    debut = LocalDate.of(2025, 1, 1);
    fin = LocalDate.of(2025, 12, 31);
    t = new Tache("idtache", "titre", "description", "statut", "assigneA");
    s = new Sprint("idsprint", 99, "objectif", debut, fin);
    p = new Projet("idprojet", "nom", "description");
    u = new Utilisateur("nom", "role");
    pi.ajouterProjet(p);
    si.ajouterSprint("idprojet", s);
    ti.ajouterTache("idprojet", "idsprint", t);
    ti.assignerTache("idprojet", "idsprint", "idtache", "changementUtilisateur");
  }

  // =============================
  // ajouterTache
  // =============================

  /**
   * Initialise un contexte de test complet :
   * projet ajouté à ProjetListe ;
   * un sprint ajouté au projet via SprintImpl(SprintListe) ;
   * une tâche ajoutée au sprint via TacheImpl ;
   * assignation de la tâche à un utilisateur fictif.
   */
  public void ajouterTacheTest() {

    Assert.assertEquals("La liste de tache n'est pas initialement vide", 0, s.getTaches().size());

    ti.ajouterTache("idprojet", "idsprint", t);

    Assert.assertEquals("L'ajout de la tâche n'a pas été effectué", 1, s.getTaches().size());
  }

  /**
   * Vérifie que l'ajout une tache à un projet null lève une exception.
   */
  @Test(expected = IllegalArgumentException.class)
  public void ajouterTacheTest_Null1() {
    ti.ajouterTache(null, "test", t);
  }

  /**
   * Vérifie que l'ajout une tache à un sprint null lève une exception.
   */
  @Test(expected = IllegalArgumentException.class)
  public void ajouterTacheTest_Null2() {
    ti.ajouterTache("test", null, t);
  }

  /**
   * Vérifie que l'ajout une tache null lève une exception.
   */
  @Test(expected = IllegalArgumentException.class)
  public void ajouterTacheTest_Null3() {
    ti.ajouterTache("test", "test", null);
  }

  /**
   * Vérifie que l'ajout une tache à un projet vide lève une exception.
   */
  @Test(expected = IllegalArgumentException.class)
  public void ajouterTacheTest_Vide1() {
    ti.ajouterTache("", "test", t);
  }

  /**
   * Vérifie que l'ajout une tache à un sprint vide lève une exception.
   */
  @Test(expected = IllegalArgumentException.class)
  public void ajouterTacheTest_Vide2() {
    ti.ajouterTache("test", "", t);
  }

  // =============================
  // getTache
  // =============================

  /**
   * Vérifie que {@link TacheImpl#getTache(String, String, String)} retourne
   * correctement la tâche ajoutée.
   */
  @Test
  public void getTacheTest() {

    Assert.assertEquals("getTache n'a pas retourné la tâche ajoutée", t,
        ti.getTache("idprojet", "idsprint",
            "idtache"));
  }

  /**
   * Vérifie que la récupération d’une tache avec un ID de projet {@code null}
   * lève une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void getTacheTest_Null1() {
    ti.getTache(null, "test", "test");
  }

  /**
   * Vérifie que la récupération d’une tache avec un ID de sprint {@code null}
   * lève une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void getTacheTest_Null2() {
    ti.getTache("test", null, "test");
  }

  /**
   * Vérifie que la récupération d’une tache avec un Id de tache {@code null}
   * lève une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void getTacheTest_Null3() {
    ti.getTache("test", "test", null);
  }

  /**
   * Vérifie que la récupération d’une tache avec un ID de projet inexistant
   * lève une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void getTacheTest_Vide1() {
    ti.getTache("", "test", "test");
  }

  /**
   * Vérifie que la récupération d’une tache avec un ID de sprint inexistant
   * lève une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void getTacheTest_Vide2() {
    ti.getTache("test", "", "test");
  }

  /**
   * Vérifie que la récupération d’une tache avec un ID de tache inexistant
   * lève une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void getTacheTest_Vide3() {
    ti.getTache("test", "test", "");
  }

  // =============================
  // getTachesParSprint
  // =============================

  /**
   * Vérifie que {@link TacheImpl#getTachesParSprint(String, String)} retourne la liste des tâches
   * associées au sprint.
   */
  @Test
  public void getTachesParSprintTest() {

    Assert.assertEquals("La liste de tâches retournée n'est pas celle qui a été appelée",
        Arrays.asList(t),
        ti.getTachesParSprint("idprojet", "idsprint"));
  }

  /**
   * Vérifie que la récupération des taches avec un identifiant de projet {@code null}
   * lève une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void getTachesParSprintTest_Null1() {
    ti.getTachesParSprint(null, "test");
  }

  /**
   * Vérifie que la récupération des taches avec un identifiant de sprint {@code null}
   * lève une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void getTachesParSprintTest_Null2() {
    ti.getTachesParSprint("test", null);
  }

  /**
   * Vérifie que la récupération des taches avec un identifiant de projet inexitant
   * lève une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void getTachesParSprintTest_Vide1() {
    ti.getTachesParSprint("", "test");
  }

  /**
   * Vérifie que la récupération des taches avec un identifiant de sprint inexitant
   * lève une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void getTachesParSprintTest_Vide2() {
    ti.getTachesParSprint("test", "");
  }

  // =============================
  // assignerTache
  // =============================

  /**
   * Vérifie que l’assignation d’une tâche à un utilisateur modifie correctement
   * le champ {@code assigneA} de la tâche.
   */
  @Test
  public void assignerTacheTest() {

    Assert.assertNotEquals("L'assignation n'a pas été changée", "assigneA", t.getAssigneA());
  }

  /**
   * Vérifie que {@link TacheImpl#assignerTache(String, String, String, String)}
   * lève une IllegalArgumentException si le projet est null.
   */
  @Test(expected = IllegalArgumentException.class)
  public void assignerTacheTest_Null1() {
    ti.assignerTache(null, "test", "test", "test");
  }

  /**
   * Vérifie que {@link TacheImpl#assignerTache(String, String, String, String)}
   * lève une IllegalArgumentException si le sprint est null.
   */
  @Test(expected = IllegalArgumentException.class)
  public void assignerTacheTest_Null2() {
    ti.assignerTache("test", null, "test", "test");
  }

  /**
   * Vérifie que {@link TacheImpl#assignerTache(String, String, String, String)}
   * lève une IllegalArgumentException si l'identifiant de la tâche est null.
   */
  @Test(expected = IllegalArgumentException.class)
  public void assignerTacheTest_Null3() {
    ti.assignerTache("test", "test", null, "test");
  }

  /**
   * Vérifie que {@link TacheImpl#assignerTache(String, String, String, String)}
   * lève une IllegalArgumentException si le nom de l'utilisateur est null.
   */
  @Test(expected = IllegalArgumentException.class)
  public void assignerTacheTest_Null4() {
    ti.assignerTache("test", "test", "test", null);
  }

  /**
   * Vérifie que {@link TacheImpl#assignerTache(String, String, String, String)}
   * lève une IllegalArgumentException si le projet est vide.
   */
  @Test(expected = IllegalArgumentException.class)
  public void assignerTacheTest_Vide1() {
    ti.assignerTache("", "test", "test", "test");
  }

  /**
   * Vérifie que {@link TacheImpl#assignerTache(String, String, String, String)}
   * lève une IllegalArgumentException si le sprint est vide.
   */
  @Test(expected = IllegalArgumentException.class)
  public void assignerTacheTest_Vide2() {
    ti.assignerTache("test", "", "test", "test");
  }

  /**
   * Vérifie que {@link TacheImpl#assignerTache(String, String, String, String)}
   * lève une IllegalArgumentException si l'identifiant de la tâche est vide.
   */
  @Test(expected = IllegalArgumentException.class)
  public void assignerTacheTest_Vide3() {
    ti.assignerTache("test", "test", "", "test");
  }

  /**
   * Vérifie que {@link TacheImpl#assignerTache(String, String, String, String)}
   * lève une IllegalArgumentException si le nom de l'utilisateur est vide.
   */
  @Test(expected = IllegalArgumentException.class)
  public void assignerTacheTest_Vide4() {
    ti.assignerTache("test", "test", "test", "");
  }

  // =============================
  // changerStatut
  // =============================

  /**
   * Vérifie que {@link TacheImpl#changerStatut(String, String, String, String)}
   * modifie correctement le statut de la tâche.
   */
  @Test
  public void changerStatutTest() {

    ti.changerStatut("idprojet", "idsprint", "idtache", "changementUtilisateur");

    Assert.assertNotEquals("Le statut n'a pas été changé", "statut", t.getStatut());
  }

  /**
   * Vérifie qu'une IllegalArgumentException est levée si le projet est null.
   */
  @Test(expected = IllegalArgumentException.class)
  public void changerStatutTest_Null1() {
    ti.changerStatut(null, "test", "test", "test");
  }

  /**
   * Vérifie qu'une IllegalArgumentException est levée si le sprint est null.
   */
  @Test(expected = IllegalArgumentException.class)
  public void changerStatutTest_Null2() {
    ti.changerStatut("test", null, "test", "test");
  }

  /**
   * Vérifie qu'une IllegalArgumentException est levée si l'identifiant de la tâche est null.
   */
  @Test(expected = IllegalArgumentException.class)
  public void changerStatutTest_Null3() {
    ti.changerStatut("test", "test", null, "test");
  }

  /**
   * Vérifie qu'une IllegalArgumentException est levée si le nouveau statut est null.
   */
  @Test(expected = IllegalArgumentException.class)
  public void changerStatutTest_Null4() {
    ti.changerStatut("test", "test", "test", null);
  }

  /**
   * Vérifie qu'une IllegalArgumentException est levée si le projet est vide.
   */
  @Test(expected = IllegalArgumentException.class)
  public void changerStatutTest_Vide1() {
    ti.changerStatut("", "test", "test", "test");
  }

  /**
   * Vérifie qu'une IllegalArgumentException est levée si le sprint est vide.
   */
  @Test(expected = IllegalArgumentException.class)
  public void changerStatutTest_Vide2() {
    ti.changerStatut("test", "", "test", "test");
  }

  /**
   * Vérifie qu'une IllegalArgumentException est levée si l'identifiant de la tâche est vide.
   */
  @Test(expected = IllegalArgumentException.class)
  public void changerStatutTest_Vide3() {
    ti.changerStatut("test", "test", "", "test");
  }

  /**
   * Vérifie qu'une IllegalArgumentException est levée si le nouveau statut est vide.
   */
  @Test(expected = IllegalArgumentException.class)
  public void changerStatutTest_Vide4() {
    ti.changerStatut("test", "test", "test", "");
  }

  // =============================
  // supprimerTache
  // =============================

  /**
   * Vérifie que {@link TacheImpl#supprimerTache(String, String, String)} supprime correctement
   * une tâche du sprint.
   */
  @Test
  public void supprimerTacheTest() {

    Assert.assertEquals("La liste de tache non initialée correctement", 1, s.getTaches().size());

    ti.supprimerTache("idprojet", "idsprint", "idtache");

    Assert.assertEquals("La suppression de la tâche n'a pas été effectuée", 0,
        s.getTaches().size());
  }

  /**
   * Vérifie qu'une IllegalArgumentException est levée si le projet est null.
   */
  @Test(expected = IllegalArgumentException.class)
  public void supprimerTacheTest_Null1() {
    ti.supprimerTache(null, "test", "test");
  }

  /**
   * Vérifie qu'une IllegalArgumentException est levée si le sprint est null.
   */
  @Test(expected = IllegalArgumentException.class)
  public void supprimerTacheTest_Null2() {
    ti.supprimerTache("test", null, "test");
  }

  /**
   * Vérifie qu'une IllegalArgumentException est levée si l'identifiant de la tâche est null.
   */
  @Test(expected = IllegalArgumentException.class)
  public void supprimerTacheTest_Null3() {
    ti.supprimerTache("test", "test", null);
  }

  /**
   * Vérifie qu'une IllegalArgumentException est levée si le projet est vide.
   */
  @Test(expected = IllegalArgumentException.class)
  public void supprimerTacheTest_Vide1() {
    ti.supprimerTache("", "test", "test");
  }

  /**
   * Vérifie qu'une IllegalArgumentException est levée si le sprint est vide.
   */
  @Test(expected = IllegalArgumentException.class)
  public void supprimerTacheTest_Vide2() {
    ti.supprimerTache("test", "", "test");
  }

  /**
   * Vérifie qu'une IllegalArgumentException est levée si l'identifiant de la tâche est vide.
   */
  @Test(expected = IllegalArgumentException.class)
  public void supprimerTacheTest_Vide3() {
    ti.supprimerTache("test", "test", "");
  }
}
