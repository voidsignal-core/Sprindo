package ca.uqam.sprindo.service;

import ca.uqam.sprindo.model.Utilisateur;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class UtilisateurImplTest {

  private UtilisateurImpl ui;
  private Utilisateur u;
  private Utilisateur v;

  /**
   * Objets utilisés pour les tests
   */
  @Before
  public void amorcage() {
    ui = new UtilisateurImpl();
    u = new Utilisateur("Pathfinder", "rolePat");
    v = new Utilisateur("Kev", "roleKev");
  }

  /**
   * Regarde le cas null du paramètre
   */
  @Test(expected = IllegalArgumentException.class)
  public void ajouterUtilisateurTestNull() {
    ui.ajouterUtilisateur(null);
  }

  /**
   * Teste la fonction.
   */
  @Test
  public void ajouterUtilisateurTestAjout() {
    ui.ajouterUtilisateur(u);
    Assert.assertEquals("ArrayList vide", 1, ui.getUtilisateurs().size());
    Assert.assertTrue("L'utilisateur n'est pas contenu dans la ArrayList",
        ui.getUtilisateurs().contains(u));
  }

  /**
   * Regarde le cas null du paramètre
   */
  @Test(expected = IllegalArgumentException.class)
  public void getUtilisateurTestNull() {
    ui.getUtilisateur(null);
  }

  /**
   * Regarde le cas vide du paramètre
   */
  @Test(expected = IllegalArgumentException.class)
  public void getUtilisateurTestVide() {
    ui.getUtilisateur("");
  }

  /**
   * Teste la fonction - cas trouvé.
   */
  @Test
  public void getUtilisateurTestTrouvable() {
    ui.ajouterUtilisateur(u);

    Assert.assertEquals("l'utilisateur n'a pas été trouvé", u, ui.getUtilisateur("Pathfinder"));
  }

  /**
   * Teste la fonction - cas introuvable.
   */
  @Test
  public void getUtilisateurTestIntrouvable() {
    ui.ajouterUtilisateur(v);

    Assert.assertNotEquals("un utilisateur a été trouvé, mais il n'aurait pas du être trouvé", u,
        ui.getUtilisateur("Pathfinder"));
  }

  /**
   * Teste la fonction.
   */
  @Test
  public void getUtilisateursTest() {
    Assert.assertEquals("La liste des utilisateurs est différente de la liste retournée",
        ui.getUtilisateurs(),
        ui.getUtilisateurs());
  }
}
