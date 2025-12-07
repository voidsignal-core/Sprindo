package ca.uqam.sprindo.model;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

/**
 * Classe de test JUnit pour la classe {@link Projet}.
 * Elle vérifie :
 * la construction d'un projet et l'accès à ses attributs ;
 * le fonctionnement des setters ;
 * le format de la méthode {@code toString() } ;
 * la bonne implémentation de la méthode {@code equals(Object)} dans différents cas.
 */
public class ProjetTest {

  private static final String ID = "1";
  private static final String NOM = "Hyperion Project";
  private static final String DESC = "Projet de domination du monde TM!";

  private static final String SETID = "2";
  private static final String SETNOM = "Jénova Exection";
  private static final String SETDESC = "Projet de décomination du monde TM";

  private static final String STRINGATTENDU = "\nProjet\n" +
      "───────────────\n" +
      "ID           : " + ID + "\n" +
      "Nom          : " + NOM + "\n" +
      "Description  : " + DESC + "\n";

  private Projet p1;
  private Projet p2;
  private Projet p3;

  /**
   * Initialise 3 objets {@link Projet} avant chaque test.
   * p1 et p2 ont les mêmes valeurs afin de tester l'égalité,
   * tandis que p3 possède des valeurs différentes.
   */
  @Before
  public void setUp() {
    p1 = new Projet(ID, NOM, DESC);
    p2 = new Projet(ID, NOM, DESC);
    p3 = new Projet(SETID, SETNOM, SETDESC);
  }

  /**
   * Vérifie que le constructeur initialise correctement les attributs
   * et que les getters retournent les valeurs attendues.
   */
  @Test
  public void testConstructeurEtGetters() {
    Projet p = new Projet(ID, NOM, DESC);

    Assert.assertEquals(ID, p.getId());
    Assert.assertEquals(NOM, p.getNom());
    Assert.assertEquals(DESC, p.getDescription());
  }

  /**
   * Vérifie que la liste des sprints est correctement initialisée
   * et qu'elle est vide lors de la création d'un nouveau projet.
   */
  @Test
  public void testListeSprintInitiale() {
    Projet p = new Projet(ID, NOM, DESC);

    Assert.assertNotNull(p.getSprints());
    Assert.assertTrue(p.getSprints().isEmpty());
  }

  /**
   * Vérifie que les setters modifient correctement les attributs
   * {@code id}, {@code nom} et {@code description}.
   */
  @Test
  public void testSetters() {
    Projet p = new Projet(ID, NOM, DESC);

    p.setId(SETID);
    p.setNom(SETNOM);
    p.setDescription(SETDESC);

    Assert.assertEquals(SETID, p.getId());
    Assert.assertEquals(SETNOM, p.getNom());
    Assert.assertEquals(SETDESC, p.getDescription());
  }

  /**
   * Vérifie que la méthode {@code toString()} retourne une chaîne
   * correspondant exactement au format attendu.
   */
  @Test
  public void testToString() {
    Projet p = new Projet(ID, NOM, DESC);

    Assert.assertEquals(STRINGATTENDU, p.toString());
  }

  /**
   * Vérifie que deux objets {@link Projet} ayant les mêmes valeurs
   * sont considérés comme égaux par la méthode {@code equals(Object)}.
   */
  @Test
  public void testEqualsAvecObjetIdentique() {
    Assert.assertEquals(p1, p2);
  }

  /**
   * Vérifie que deux projets aux valeurs différentes ne sont
   * pas considérés comme égaux.
   */
  @Test
  public void testEqualsAvecObjetDifferent() {
    Assert.assertNotEquals(p1, p3);
  }

  /**
   * Vérifie que la méthode {@code equals(Object)} retourne {@code false}
   * lorsque l'objet comparé est {@code null}.
   */
  @Test
  public void testEqualsAvecNull() {
    Assert.assertNotEquals(null, p1);
  }

  /**
   * Vérifie que la méthode {@code equals(Object)} retourne {@code false}
   * lorsqu'on compare un projet avec un objet d'un autre type.
   */
  @Test
  public void testEqualsAvecAutreType() {
    Assert.assertNotEquals("autre objet", p1);
  }
}
