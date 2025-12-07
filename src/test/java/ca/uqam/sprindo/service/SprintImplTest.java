package ca.uqam.sprindo.service;

import ca.uqam.sprindo.model.Projet;
import ca.uqam.sprindo.model.Sprint;
import java.time.LocalDate;
import java.util.NoSuchElementException;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

/**
 * Classe de test JUnit pour la classe {@link SprintImpl}, responsable de la gestion
 * des sprints associés aux projets.
 * Cette classe vérifie :
 * l’ajout correct d’un sprint à un projet existant ;
 * la levée d’exceptions en cas de paramètres invalides (ID null, sprint null, etc.) ;
 * la récupération correcte d’un sprint d’un projet donné ;
 * la gestion des erreurs lorsque le sprint ou le projet est introuvable ;
 * la récupération de la liste de sprints d’un projet spécifique.
 *
 * @see SprintImpl
 * @see ProjetImpl
 * @see Sprint
 */
public class SprintImplTest {

  private Projet projet1;
  private Sprint sprint1;
  private Sprint sprint2;
  private Sprint sprint3;
  private Sprint sprint4;
  private ProjetImpl projetListe;
  private SprintImpl sprintListe;

  /**
   * Initialise les objets nécessaires avant chaque test :
   * un projet avec deux sprints existants ;
   * une liste de projets ({@link ProjetImpl}) ;
   * une instance de {@link SprintImpl}
   */
  @Before
  public void setUp() {
    projet1 = new Projet("1", "test01", "C'est un test");
    sprint1 = new Sprint("1", 1, "tester", LocalDate.of(2050, 10, 10), LocalDate.of(2050, 11, 11));
    sprint2 =
        new Sprint("2", 2, "tester plus", LocalDate.of(2060, 10, 10), LocalDate.of(2060, 11, 11));
    sprint3 = new Sprint("3", 3, "tester encore plus", LocalDate.of(2070, 10, 10),
        LocalDate.of(2070, 11, 11));
    projetListe = new ProjetImpl();
    sprintListe = new SprintImpl(projetListe);
    projetListe.ajouterProjet(projet1);
    projet1.getSprints().add(sprint1);
    projet1.getSprints().add(sprint2);

  }

  /**
   * Vérifie qu’un sprint valide peut être ajouté à un projet existant,
   * et que la liste de sprints est correctement mise à jour.
   */
  @Test
  public void ajouterSprintTest() {
    Assert.assertNotNull("La liste de sprint et null", projet1.getSprints());
    sprintListe.ajouterSprint("1", sprint3);
    Assert.assertEquals(3, projet1.getSprints().size());
    Assert.assertTrue("sprint1 n'est pas dans la liste de sprint de projet1",
        projet1.getSprints().contains(sprint1));
    Assert.assertTrue("sprint2 n'est pas dans la liste de sprint de projet1",
        projet1.getSprints().contains(sprint2));

  }

  /**
   * Vérifie que l’ajout d’un sprint avec un identifiant de projet {@code null}
   * lève une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void ajouterSprintNullTest1() {
    sprintListe.ajouterSprint(null, sprint3);
  }

  /**
   * Vérifie que l’ajout d’un sprint {@code null} lève une exception.
   * Une exception générique est acceptée car la méthode peut lancer
   * plusieurs types d’erreurs selon l’implémentation.
   */
  @Test(expected = Exception.class)
  public void ajouterSprintNullTest2() {
    sprintListe.ajouterSprint("1", null);
  }

  /**
   * Vérifie que l’ajout d’un sprint à un projet inexistant entraîne
   * une exception {@link NoSuchElementException}.
   */
  @Test(expected = NoSuchElementException.class)
  public void ajouterSprintIntrouvableTest() {
    sprintListe.ajouterSprint("N'existe pas", sprint3);
  }

  /**
   * Vérifie que la récupération d’un sprint par projet et identifiant de sprint
   * fonctionne correctement.
   */
  @Test
  public void getSprintTest() {
    Assert.assertNotNull("La liste de sprint null", projet1.getSprints());
    sprint4 = sprintListe.getSprint("1", "2");
    Assert.assertTrue(projet1.getSprints().contains(sprint4));
  }

  /**
   * Vérifie que la récupération d’un sprint avec un ID de projet {@code null}
   * lève une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void getSprintNullTest1() {
    sprintListe.getSprint(null, "1");
  }

  /**
   * Vérifie que la récupération d’un sprint avec un ID de sprint {@code null}
   * lève une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void getSprintNullTest2() {
    sprintListe.getSprint("1", null);
  }

  /**
   * Vérifie que la récupération d’un sprint dans un projet inexistant
   * lève une exception {@link NoSuchElementException}.
   */
  @Test(expected = NoSuchElementException.class)
  public void getSprintIntrouvableTest1() {
    sprintListe.getSprint("N'existe pas", "1");
  }

  /**
   * Vérifie que la récupération d’un sprint dont l’identifiant n’existe pas
   * dans le projet ciblé lève une exception {@link NoSuchElementException}.
   */
  @Test(expected = NoSuchElementException.class)
  public void getSprintIntrouvableTest2() {
    sprintListe.getSprint("1", "N'existe pas");
  }

  /**
   * Vérifie que la récupération de tous les sprints d’un projet existant
   * ne génère pas d’erreur.
   */
  @Test
  public void getSprintParProjetTest() {
    Assert.assertNotNull("La liste de sprint null", projet1.getSprints());
    sprintListe.getSprintsParProjet("1");
  }

  /**
   * Vérifie que la récupération des sprints avec un identifiant de projet {@code null}
   * lève une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void getSprintParProjetNullTest() {
    sprintListe.getSprintsParProjet(null);
  }

  /**
   * Vérifie qu’une exception {@link NoSuchElementException} est levée
   * lorsqu’on tente de récupérer les sprints d’un projet inexistant.
   */
  @Test(expected = NoSuchElementException.class)
  public void getSprintParProjetIntrouvableTest() {
    Assert.assertNotNull("La liste de sprint null", projet1.getSprints());
    sprintListe.getSprintsParProjet("N'existe pas");
  }

}
