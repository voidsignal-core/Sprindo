package ca.uqam.sprindo.service;

import ca.uqam.sprindo.model.Projet;
import java.util.NoSuchElementException;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class ProjetImplTest {

  private Projet projet1;
  private Projet projet2;
  private Projet projet3;
  private ProjetImpl projetListe;

  @Before
  public void setUp() {
    projet1 = new Projet("p1", "sprindo1", "Description1");
    projet2 = new Projet("p2", "sprindo2", null);
    projetListe = new ProjetImpl();
    projetListe.ajouterProjet(projet1);
    projetListe.ajouterProjet(projet2);
  }

  @Test
  public void ajouteProjetValideTest() {
    Assert.assertNotNull("La liste de projet est null", projetListe);
    Assert.assertEquals(2, projetListe.getProjets().size());
    Assert.assertTrue("projet1 n'est pas dans la liste de projet",
        projetListe.getProjets().contains(projet1));
    Assert.assertTrue("projet2 n'est pas dans la liste de projet",
        projetListe.getProjets().contains(projet2));
  }

  @Test(expected = IllegalArgumentException.class)
  public void ajouterProjetInvalideProjetTest() {
    projetListe.ajouterProjet(null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void ajouteProjetNullIdTest() {
    projet3 = new Projet(null, "sprindo3", "Description3");
    projetListe.ajouterProjet(projet3);
  }

  @Test(expected = IllegalArgumentException.class)
  public void ajouteProjetIdVideTest() {
    projet3 = new Projet("", "sprindo3", "Description3");
    projetListe.ajouterProjet(projet3);
  }

  @Test(expected = IllegalArgumentException.class)
  public void ajouteProjetNomNullTest() {
    projet3 = new Projet("p3", null, "Description4");
    projetListe.ajouterProjet(projet3);
  }

  @Test(expected = IllegalArgumentException.class)
  public void ajouteProjetNomVideTest() {
    projet3 = new Projet("p3", "", "Description4");
    projetListe.ajouterProjet(projet3);
  }

  @Test(expected = IllegalArgumentException.class)
  public void ajouteProjetInvalideExitprojetTest() {
    projet3 = new Projet("p1", null, "Description4");
    projetListe.ajouterProjet(projet3);
  }

  @Test
  public void getProjetsValideTest() {
    Assert.assertEquals("Ne trouve pas le projet'", projet1, projetListe.getProjet("p1"));
    Assert.assertEquals("Ne trouve pas le projet'", projet2, projetListe.getProjet("p2"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void getProjetAvecIdVideTest() {
    projetListe.getProjet("");
  }

  @Test(expected = IllegalArgumentException.class)
  public void getProjetAvecIdNullTest() {
    projetListe.getProjet(null);
  }

  @Test(expected = NoSuchElementException.class)
  public void getProjetAvecIdIntrouvableTest() {
    projetListe.getProjet("p6");
  }

  @Test
  public void getProjetListeVideTest() {
    ProjetImpl emptyList = new ProjetImpl();
    Assert.assertTrue("Une nouvelle instance doit avoir une liste vide",
        emptyList.getProjets().isEmpty());
  }
}
