package ca.uqam.sprindo.model;

import org.junit.Assert;
import org.junit.Test;

/**
 * Classe de test JUnit pour la classe {@link Tache}.
 * Cette classe vérifie les fonctionnalités principales d'une tâche,
 * notamment :
 * la bonne initialisation via le constructeur ;
 * le fonctionnement des getters ;
 * la mise à jour correcte des valeurs via les setters ;
 * le format retourné par la méthode {@code toString()} ;
 * le comportement attendu de la méthode {@code equals(Object)} dans
 *       différents cas (objets identiques, null, différents, autre type).
 *
 * @see Tache
 */
public class TacheTest {

  private static final String ID = "ID";
  private static final String TITRE = "Absolution du néant";
  private static final String DESC = "Détruire le néant par l'oblivion";
  private static final String STATUS = "En cours";
  private static final String ASSIGNEA = null;

  private static final String SETID = "DI";
  private static final String SETTITRE = "Apceptance de l'antropie";
  private static final String SETDESC = "Purifier le vide";
  private static final String SETSTATUS = "Terminé";
  private static final String SETASSIGNEA = "Jenova";

  private static final String STRINGATTENDU = "\nTâche\n" +
      "───────────────\n" +
      "ID           : " + ID + "\n" +
      "Titre        : " + TITRE + "\n" +
      "Description  : " + DESC + "\n" +
      "Statut       : " + STATUS + "\n" +
      "Assignée à   : " + ASSIGNEA + "\n";

  /**
   * Vérifie que le constructeur initialise correctement tous les attributs
   * d’une {@link Tache}, et que les getters renvoient bien les valeurs
   * transmises lors de la création.
   */
  @Test
  public void testConstructeurEtGetters() {
    Tache t = new Tache(ID, TITRE, DESC, STATUS, ASSIGNEA);

    Assert.assertEquals(ID, t.getId());
    Assert.assertEquals(TITRE, t.getTitre());
    Assert.assertEquals(DESC, t.getDescription());
    Assert.assertEquals(STATUS, t.getStatut());
    Assert.assertEquals(ASSIGNEA, t.getAssigneA());
  }

  /**
   * Vérifie que les setters modifient correctement tous les attributs
   * ({@code id}, {@code titre}, {@code description}, {@code statut},
   * {@code assigneA}) d’une instance de {@link Tache}.
   */
  @Test
  public void testSetters() {
    Tache t = new Tache(ID, TITRE, DESC, STATUS, ASSIGNEA);

    t.setId(SETID);
    t.setTitre(SETTITRE);
    t.setDescription(SETDESC);
    t.setStatut(SETSTATUS);
    t.setAssigneA(SETASSIGNEA);

    Assert.assertEquals(SETID, t.getId());
    Assert.assertEquals(SETTITRE, t.getTitre());
    Assert.assertEquals(SETDESC, t.getDescription());
    Assert.assertEquals(SETSTATUS, t.getStatut());
    Assert.assertEquals(SETASSIGNEA, t.getAssigneA());
  }

  /**
   * Vérifie que la méthode {@code toString()} retourne exactement la chaîne
   * de caractères attendue, conformément au format défini pour l’affichage
   * d’une tâche.
   */
  @Test
  public void testToString() {
    Tache t = new Tache(ID, TITRE, DESC, STATUS, ASSIGNEA);

    Assert.assertEquals(STRINGATTENDU, t.toString());
  }

  /**
   * Vérifie le comportement de la méthode {@code equals(Object)} :
   *deux tâches identiques doivent être considérées comme égales ;
   *une tâche comparée à {@code null} doit retourner {@code false} ;
   *deux tâches différentes doivent retourner {@code false} ;
   *la comparaison avec un objet d’un autre type doit également retourner {@code false}.
   */
  @Test
  public void testEquals() {
    Tache t1 = new Tache(ID, TITRE, DESC, STATUS, ASSIGNEA);
    Tache t2 = new Tache(ID, TITRE, DESC, STATUS, ASSIGNEA);
    Tache t3 = new Tache(SETID, SETTITRE, SETDESC, SETSTATUS, SETASSIGNEA);

    Assert.assertEquals(t1, t2);
    Assert.assertNotEquals(null, t1);
    Assert.assertNotEquals(t1, t3);
    Assert.assertNotEquals("autre objet", t1);
  }
}
