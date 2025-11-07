package ca.uqam.sprindo.service;

import ca.uqam.sprindo.model.Projet;
import ca.uqam.sprindo.model.Sprint;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import java.time.LocalDate;
import java.util.NoSuchElementException;


public class SprintImplTest {
    private Projet projet1;
    private Sprint sprint1;
    private Sprint sprint2;
    private Sprint sprint3;
    private Sprint sprint4;
    private ProjetImpl projetListe;
    private SprintImpl sprintListe;

    @Before
    public void setUp() {
        projet1 = new Projet("1", "test01", "C'est un test");
        sprint1 = new Sprint("1", 1, "tester", LocalDate.of(2050, 10, 10), LocalDate.of(2050, 11, 11));
        sprint2 = new Sprint("2", 2, "tester plus", LocalDate.of(2060, 10, 10), LocalDate.of(2060, 11, 11));
        sprint3 = new Sprint("3", 3, "tester encore plus", LocalDate.of(2070, 10, 10), LocalDate.of(2070, 11, 11));
        projetListe = new ProjetImpl();
        sprintListe = new SprintImpl(projetListe);
        projetListe.ajouterProjet(projet1);
        projet1.getSprints().add(sprint1);
        projet1.getSprints().add(sprint2);

    }


    @Test
    public void ajouterSprintTest(){
        Assert.assertNotNull("La liste de sprint et null", projet1.getSprints());
        sprintListe.ajouterSprint("1", sprint3);
        Assert.assertEquals(3, projet1.getSprints().size());
        Assert.assertTrue("sprint1 n'est pas dans la liste de sprint de projet1", projet1.getSprints().contains(sprint1));
        Assert.assertTrue("sprint2 n'est pas dans la liste de sprint de projet1", projet1.getSprints().contains(sprint2));

    }

    @Test (expected = IllegalArgumentException.class)
    public void ajouterSprintNullTest1(){
        sprintListe.ajouterSprint(null, sprint3);
    }

    @Test (expected = Exception.class)
    public void ajouterSprintNullTest2(){
        sprintListe.ajouterSprint("1",  null);
    }

    @Test (expected = NoSuchElementException.class)
    public void ajouterSprintIntrouvableTest(){
        sprintListe.ajouterSprint("N'existe pas",  sprint3);
    }

    @Test
    public void getSprintTest(){
        Assert.assertNotNull("La liste de sprint null", projet1.getSprints());
        sprint4 = sprintListe.getSprint("1", "2");
        Assert.assertTrue(projet1.getSprints().contains(sprint4));
    }

    @Test (expected = IllegalArgumentException.class)
    public void getSprintNullTest1(){
        sprintListe.getSprint(null, "1");
    }

    @Test (expected = IllegalArgumentException.class)
    public void getSprintNullTest2(){
        sprintListe.getSprint("1", null);
    }

    @Test (expected = NoSuchElementException.class)
    public void getSprintIntrouvableTest1(){
        sprintListe.getSprint("N'existe pas", "1");
    }

    @Test (expected = NoSuchElementException.class)
    public void getSprintIntrouvableTest2(){
        sprintListe.getSprint("1", "N'existe pas");
    }

    @Test
    public void getSprintParProjetTest(){
        Assert.assertNotNull("La liste de sprint null", projet1.getSprints());
        sprintListe.getSprintsParProjet( "1");
    }

    @Test (expected = IllegalArgumentException.class)
    public void getSprintParProjetNullTest(){
        sprintListe.getSprintsParProjet(null);
    }

    @Test (expected = NoSuchElementException.class)
    public void getSprintParProjetIntrouvableTest(){
        Assert.assertNotNull("La liste de sprint null", projet1.getSprints());
        sprintListe.getSprintsParProjet("N'existe pas");
    }

}
