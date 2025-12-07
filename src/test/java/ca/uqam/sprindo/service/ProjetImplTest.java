package ca.uqam.sprindo.service;

import ca.uqam.sprindo.model.Projet;
import java.util.NoSuchElementException;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

/**
 * Classe de test JUnit pour la classe {@link ProjetImpl}, qui représente une
 * collection de projets et fournit des opérations d'ajout et de recherche.
 * Cette classe vérifie :
 * l’ajout d’un projet valide à la liste ;
 * la gestion correcte des erreurs lors de l’ajout de projets invalides ;
 * la récupération correcte d’un projet par son identifiant ;
 * la levée d’exceptions appropriées lorsque l’identifiant est invalide ou introuvable ;
 * l’état initial d’une nouvelle instance de {@code ProjetImpl}.
 *
 * @see ProjetImpl
 * @see Projet
 */
public class ProjetImplTest {

  private Projet projet1;
  private Projet projet2;
  private Projet projet3;
  private ProjetImpl projetListe;

  /**
   * Initialise des objets {@link Projet} ainsi qu'une instance
   * de {@link ProjetImpl} avant chaque test.
   * Deux projets valides sont ajoutés à la liste afin de permettre
   * des tests de récupération et de vérification.
   */
  @Before
  public void setUp() {
    projet1 = new Projet("p1", "sprindo1", "Description1");
    projet2 = new Projet("p2", "sprindo2", null);
    projetListe = new ProjetImpl();
    projetListe.ajouterProjet(projet1);
    projetListe.ajouterProjet(projet2);
  }

  /**
   * Vérifie que des projets valides sont correctement ajoutés à la liste,
   * que la liste n’est pas vide et que les projets ajoutés sont bien présents.
   */
  @Test
  public void ajouteProjetValideTest() {
    Assert.assertNotNull("La liste de projet est null", projetListe);
    Assert.assertEquals(2, projetListe.getProjets().size());
    Assert.assertTrue("projet1 n'est pas dans la liste de projet",
        projetListe.getProjets().contains(projet1));
    Assert.assertTrue("projet2 n'est pas dans la liste de projet",
        projetListe.getProjets().contains(projet2));
  }

  /**
   * Vérifie que l’ajout d’un projet {@code null} provoque
   * une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void ajouterProjetInvalideProjetTest() {
    projetListe.ajouterProjet(null);
  }

  /**
   * Vérifie que l’ajout d’un projet avec un identifiant {@code null}
   * lève une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void ajouteProjetNullIdTest() {
    projet3 = new Projet(null, "sprindo3", "Description3");
    projetListe.ajouterProjet(projet3);
  }

  /**
   * Vérifie que l’ajout d’un projet avec un identifiant vide
   * lève une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void ajouteProjetIdVideTest() {
    projet3 = new Projet("", "sprindo3", "Description3");
    projetListe.ajouterProjet(projet3);
  }

  /**
   * Vérifie que l’ajout d’un projet dont le nom est {@code null}
   * entraîne une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void ajouteProjetNomNullTest() {
    projet3 = new Projet("p3", null, "Description4");
    projetListe.ajouterProjet(projet3);
  }

  /**
   * Vérifie que l’ajout d’un projet dont le nom est vide
   * entraîne une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void ajouteProjetNomVideTest() {
    projet3 = new Projet("p3", "", "Description4");
    projetListe.ajouterProjet(projet3);
  }

  /**
   * Vérifie que l’ajout d’un projet dont l'identifiant existe déjà
   * dans la liste des projets entraîne une exception
   * {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void ajouteProjetInvalideExitprojetTest() {
    projet3 = new Projet("p1", null, "Description4");
    projetListe.ajouterProjet(projet3);
  }

  /**
   * Vérifie que la méthode {@code getProjet(String)} retourne bien le projet
   * correspondant à l'identifiant fourni.
   */
  @Test
  public void getProjetsValideTest() {
    Assert.assertEquals("Ne trouve pas le projet'", projet1, projetListe.getProjet("p1"));
    Assert.assertEquals("Ne trouve pas le projet'", projet2, projetListe.getProjet("p2"));
  }

  /**
   * Vérifie qu’un identifiant vide passé à {@code getProjet} lève
   * une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void getProjetAvecIdVideTest() {
    projetListe.getProjet("");
  }

  /**
   * Vérifie qu’un identifiant {@code null} passé à {@code getProjet}
   * déclenche une exception {@link IllegalArgumentException}.
   */
  @Test(expected = IllegalArgumentException.class)
  public void getProjetAvecIdNullTest() {
    projetListe.getProjet(null);
  }

  /**
   * Vérifie que la recherche d’un identifiant inexistant dans la liste
   * déclenche une exception {@link NoSuchElementException}.
   */
  @Test(expected = NoSuchElementException.class)
  public void getProjetAvecIdIntrouvableTest() {
    projetListe.getProjet("p6");
  }

  /**
   * Vérifie qu’une nouvelle instance de {@link ProjetImpl} contient
   * bien une liste vide de projets.
   */
  @Test
  public void getProjetListeVideTest() {
    ProjetImpl emptyList = new ProjetImpl();
    Assert.assertTrue("Une nouvelle instance doit avoir une liste vide",
        emptyList.getProjets().isEmpty());
  }
}
