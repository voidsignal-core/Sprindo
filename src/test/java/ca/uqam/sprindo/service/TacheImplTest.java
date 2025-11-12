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

  public void ajouterTacheTest() {

    Assert.assertEquals("La liste de tache n'est pas initialement vide", 0, s.getTaches().size());

    ti.ajouterTache("idprojet", "idsprint", t);

    Assert.assertEquals("L'ajout de la tâche n'a pas été effectué", 1, s.getTaches().size());
  }

  @Test(expected = IllegalArgumentException.class)
  public void ajouterTacheTest_Null1() {
    ti.ajouterTache(null, "test", t);
  }

  @Test(expected = IllegalArgumentException.class)
  public void ajouterTacheTest_Null2() {
    ti.ajouterTache("test", null, t);
  }

  @Test(expected = IllegalArgumentException.class)
  public void ajouterTacheTest_Null3() {
    ti.ajouterTache("test", "test", null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void ajouterTacheTest_Vide1() {
    ti.ajouterTache("", "test", t);
  }

  @Test(expected = IllegalArgumentException.class)
  public void ajouterTacheTest_Vide2() {
    ti.ajouterTache("test", "", t);
  }

  // =============================
  // getTache
  // =============================

  @Test
  public void getTacheTest() {

    Assert.assertEquals("getTache n'a pas retourné la tâche ajoutée", t,
        ti.getTache("idprojet", "idsprint",
            "idtache"));
  }

  @Test(expected = IllegalArgumentException.class)
  public void getTacheTest_Null1() {
    ti.getTache(null, "test", "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void getTacheTest_Null2() {
    ti.getTache("test", null, "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void getTacheTest_Null3() {
    ti.getTache("test", "test", null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void getTacheTest_Vide1() {
    ti.getTache("", "test", "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void getTacheTest_Vide2() {
    ti.getTache("test", "", "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void getTacheTest_Vide3() {
    ti.getTache("test", "test", "");
  }

  // =============================
  // getTachesParSprint
  // =============================

  @Test
  public void getTachesParSprintTest() {

    Assert.assertEquals("La liste de tâches retournée n'est pas celle qui a été appelée",
        Arrays.asList(t),
        ti.getTachesParSprint("idprojet", "idsprint"));
  }


  @Test(expected = IllegalArgumentException.class)
  public void getTachesParSprintTest_Null1() {
    ti.getTachesParSprint(null, "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void getTachesParSprintTest_Null2() {
    ti.getTachesParSprint("test", null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void getTachesParSprintTest_Vide1() {
    ti.getTachesParSprint("", "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void getTachesParSprintTest_Vide2() {
    ti.getTachesParSprint("test", "");
  }

  // =============================
  // assignerTache
  // =============================

  @Test
  public void assignerTacheTest() {

    Assert.assertNotEquals("L'assignation n'a pas été changée", "assigneA", t.getAssigneA());
  }

  @Test(expected = IllegalArgumentException.class)
  public void assignerTacheTest_Null1() {
    ti.assignerTache(null, "test", "test", "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void assignerTacheTest_Null2() {
    ti.assignerTache("test", null, "test", "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void assignerTacheTest_Null3() {
    ti.assignerTache("test", "test", null, "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void assignerTacheTest_Null4() {
    ti.assignerTache("test", "test", "test", null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void assignerTacheTest_Vide1() {
    ti.assignerTache("", "test", "test", "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void assignerTacheTest_Vide2() {
    ti.assignerTache("test", "", "test", "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void assignerTacheTest_Vide3() {
    ti.assignerTache("test", "test", "", "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void assignerTacheTest_Vide4() {
    ti.assignerTache("test", "test", "test", "");
  }

  // =============================
  // changerStatut
  // =============================

  @Test
  public void changerStatutTest() {

    ti.changerStatut("idprojet", "idsprint", "idtache", "changementUtilisateur");

    Assert.assertNotEquals("Le statut n'a pas été changé", "statut", t.getStatut());
  }

  @Test(expected = IllegalArgumentException.class)
  public void changerStatutTest_Null1() {
    ti.changerStatut(null, "test", "test", "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void changerStatutTest_Null2() {
    ti.changerStatut("test", null, "test", "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void changerStatutTest_Null3() {
    ti.changerStatut("test", "test", null, "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void changerStatutTest_Null4() {
    ti.changerStatut("test", "test", "test", null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void changerStatutTest_Vide1() {
    ti.changerStatut("", "test", "test", "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void changerStatutTest_Vide2() {
    ti.changerStatut("test", "", "test", "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void changerStatutTest_Vide3() {
    ti.changerStatut("test", "test", "", "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void changerStatutTest_Vide4() {
    ti.changerStatut("test", "test", "test", "");
  }

  // =============================
  // supprimerTache
  // =============================

  @Test
  public void supprimerTacheTest() {

    Assert.assertEquals("La liste de tache non initialée correctement", 1, s.getTaches().size());

    ti.supprimerTache("idprojet", "idsprint", "idtache");

    Assert.assertEquals("La suppression de la tâche n'a pas été effectuée", 0,
        s.getTaches().size());
  }

  @Test(expected = IllegalArgumentException.class)
  public void supprimerTacheTest_Null1() {
    ti.supprimerTache(null, "test", "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void supprimerTacheTest_Null2() {
    ti.supprimerTache("test", null, "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void supprimerTacheTest_Null3() {
    ti.supprimerTache("test", "test", null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void supprimerTacheTest_Vide1() {
    ti.supprimerTache("", "test", "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void supprimerTacheTest_Vide2() {
    ti.supprimerTache("test", "", "test");
  }

  @Test(expected = IllegalArgumentException.class)
  public void supprimerTacheTest_Vide3() {
    ti.supprimerTache("test", "test", "");
  }
}
