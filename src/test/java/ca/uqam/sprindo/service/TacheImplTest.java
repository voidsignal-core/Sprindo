package ca.uqam.sprindo.service;

import ca.uqam.sprindo.model.Projet;
import ca.uqam.sprindo.model.Sprint;
import ca.uqam.sprindo.model.Tache;
import ca.uqam.sprindo.model.Utilisateur;
import org.junit.Assert;

import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.Array;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Iterator;

public class TacheImplTest {

    //TODO, inutile?
    @Before
    public void setUp() {
    }

    @Test(expected = IllegalArgumentException.class)
    public void ajouterTacheTestNullVide() {
        ProjetImpl pi = new ProjetImpl();
        SprintImpl si = new SprintImpl(pi);
        TacheImpl ti = new TacheImpl(pi, si);
        Tache t = new Tache("id", "titre", "description", "statut", "assigneA");

        //Null
        ti.ajouterTache(null, "test", t);

        ti = new TacheImpl(pi, si);
        ti.ajouterTache("test", null, t);

        ti = new TacheImpl(pi, si);
        ti.ajouterTache("test", "test", null);

        //Vide
        ti = new TacheImpl(pi, si);
        ti.ajouterTache("", "test", t);

        ti = new TacheImpl(pi, si);
        ti.ajouterTache("test", "", t);
    }

    @Test
    public void ajouterTacheTest() {
        ProjetImpl pi = new ProjetImpl();
        SprintImpl si = new SprintImpl(pi);
        TacheImpl ti = new TacheImpl(pi, si);
        LocalDate debut = LocalDate.of(2025, 01, 01);
        LocalDate fin = LocalDate.of(2025, 12, 31);

        Tache t = new Tache("idtache", "titre", "description", "statut", "assigneA");
        Sprint s = new Sprint("idsprint", 99, "objectif", debut, fin);
        Projet p = new Projet("idprojet", "nom", "description");

        pi.ajouterProjet(p);
        si.ajouterSprint("idprojet", s);

        Assert.assertEquals("La liste de tache n'est pas initialement vide", 0, s.getTaches().size());

        ti.ajouterTache("idprojet", "idsprint", t);

        Assert.assertEquals("L'ajout de la tâche n'a pas été effectué", 1, s.getTaches().size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void getTacheTestNullVide() {
        ProjetImpl pi = new ProjetImpl();
        SprintImpl si = new SprintImpl(pi);
        TacheImpl ti = new TacheImpl(pi, si);

        //Null
        ti.getTache(null, "test", "test");

        ti = new TacheImpl(pi, si);
        ti.getTache("test", null, "test");

        ti = new TacheImpl(pi, si);
        ti.getTache("test", "test", null);

        //Vide
        ti = new TacheImpl(pi, si);
        ti.getTache("", "test", "test");

        ti = new TacheImpl(pi, si);
        ti.getTache("test", "", "test");

        ti = new TacheImpl(pi, si);
        ti.getTache("test", "test", "");
    }

    @Test
    public void getTacheTest() {
        ProjetImpl pi = new ProjetImpl();
        SprintImpl si = new SprintImpl(pi);
        TacheImpl ti = new TacheImpl(pi, si);
        LocalDate debut = LocalDate.of(2025, 01, 01);
        LocalDate fin = LocalDate.of(2025, 12, 31);

        Tache t = new Tache("idtache", "titre", "description", "statut", "assigneA");
        Sprint s = new Sprint("idsprint", 99, "objectif", debut, fin);
        Projet p = new Projet("idprojet", "nom", "description");

        pi.ajouterProjet(p);
        si.ajouterSprint("idprojet", s);
        ti.ajouterTache("idprojet", "idsprint", t);

        Assert.assertEquals("getTache n'a pas retourné la tâche ajoutée", t, ti.getTache("idprojet", "idsprint",
                "idtache"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void getTachesParSprintTestNullVide() {
        ProjetImpl pi = new ProjetImpl();
        SprintImpl si = new SprintImpl(pi);
        TacheImpl ti = new TacheImpl(pi, si);

        //Null
        ti.getTachesParSprint(null, "test");

        ti = new TacheImpl(pi, si);
        ti.getTachesParSprint("test", null);

        //Vide
        ti = new TacheImpl(pi, si);
        ti.getTachesParSprint("", "test");

        ti = new TacheImpl(pi, si);
        ti.getTachesParSprint("test", "");
    }

    @Test
    public void getTachesParSprintTest() {
        ProjetImpl pi = new ProjetImpl();
        SprintImpl si = new SprintImpl(pi);
        TacheImpl ti = new TacheImpl(pi, si);
        LocalDate debut = LocalDate.of(2025, 01, 01);
        LocalDate fin = LocalDate.of(2025, 12, 31);

        Tache t = new Tache("idtache", "titre", "description", "statut", "assigneA");
        Sprint s = new Sprint("idsprint", 99, "objectif", debut, fin);
        Projet p = new Projet("idprojet", "nom", "description");


        pi.ajouterProjet(p);
        si.ajouterSprint("idprojet", s);
        ti.ajouterTache("idprojet", "idsprint", t);

        Assert.assertEquals("La liste de tâches retournée n'est pas celle qui a été appelée", Arrays.asList(t),
                ti.getTachesParSprint("idprojet", "idsprint"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void assignerTacheTestNullVide() {
        ProjetImpl pi = new ProjetImpl();
        SprintImpl si = new SprintImpl(pi);
        TacheImpl ti = new TacheImpl(pi, si);

        //Null
        ti.assignerTache(null, "test", "test", "test");

        ti = new TacheImpl(pi, si);
        ti.assignerTache("test", null, "test", "test");

        ti = new TacheImpl(pi, si);
        ti.assignerTache("test", "test", null, "test");

        ti = new TacheImpl(pi, si);
        ti.assignerTache("test", "test", "test", null);

        //Vide
        ti = new TacheImpl(pi, si);
        ti.assignerTache("", "test", "test", "test");

        ti = new TacheImpl(pi, si);
        ti.assignerTache("test", "", "test", "test");

        ti = new TacheImpl(pi, si);
        ti.assignerTache("test", "test", "", "test");

        ti = new TacheImpl(pi, si);
        ti.assignerTache("test", "test", "test", "");
    }

    @Test
    public void assignerTacheTest() {
        ProjetImpl pi = new ProjetImpl();
        SprintImpl si = new SprintImpl(pi);
        TacheImpl ti = new TacheImpl(pi, si);
        UtilisateurImpl ui = new UtilisateurImpl();
        LocalDate debut = LocalDate.of(2025, 01, 01);
        LocalDate fin = LocalDate.of(2025, 12, 31);

        Tache t = new Tache("idtache", "titre", "description", "statut", "assigneA");
        Sprint s = new Sprint("idsprint", 99, "objectif", debut, fin);
        Projet p = new Projet("idprojet", "nom", "description");
        Utilisateur u = new Utilisateur("nom", "role");

        pi.ajouterProjet(p);
        si.ajouterSprint("idprojet", s);
        ti.ajouterTache("idprojet", "idsprint", t);

        ti.assignerTache("idprojet", "idsprint", "idtache", "changementUtilisateur");

        Assert.assertNotEquals("L'assignation n'a pas été changée", "assigneA", t.getAssigneA());
    }

    @Test(expected = IllegalArgumentException.class)
    public void changerStatutTestNullVide() {
        ProjetImpl pi = new ProjetImpl();
        SprintImpl si = new SprintImpl(pi);
        TacheImpl ti = new TacheImpl(pi, si);

        //Null
        ti.changerStatut(null, "test", "test", "test");

        ti = new TacheImpl(pi, si);
        ti.changerStatut("test", null, "test", "test");

        ti = new TacheImpl(pi, si);
        ti.changerStatut("test", "test", null, "test");

        ti = new TacheImpl(pi, si);
        ti.changerStatut("test", "test", "test", null);

        //Vide
        ti = new TacheImpl(pi, si);
        ti.changerStatut("", "test", "test", "test");

        ti = new TacheImpl(pi, si);
        ti.changerStatut("test", "", "test", "test");

        ti = new TacheImpl(pi, si);
        ti.changerStatut("test", "test", "", "test");

        ti = new TacheImpl(pi, si);
        ti.changerStatut("test", "test", "test", "");
    }

    @Test
    public void changerStatutTest() {
        ProjetImpl pi = new ProjetImpl();
        SprintImpl si = new SprintImpl(pi);
        TacheImpl ti = new TacheImpl(pi, si);
        UtilisateurImpl ui = new UtilisateurImpl();
        LocalDate debut = LocalDate.of(2025, 01, 01);
        LocalDate fin = LocalDate.of(2025, 12, 31);

        Tache t = new Tache("idtache", "titre", "description", "statut", "assigneA");
        Sprint s = new Sprint("idsprint", 99, "objectif", debut, fin);
        Projet p = new Projet("idprojet", "nom", "description");
        Utilisateur u = new Utilisateur("nom", "role");

        pi.ajouterProjet(p);
        si.ajouterSprint("idprojet", s);
        ti.ajouterTache("idprojet", "idsprint", t);

        ti.changerStatut("idprojet", "idsprint", "idtache", "changementUtilisateur");

        Assert.assertNotEquals("Le statut n'a pas été changé", "statut", t.getStatut());
    }

    @Test(expected = IllegalArgumentException.class)
    public void supprimerTacheTestNullVide() {
        ProjetImpl pi = new ProjetImpl();
        SprintImpl si = new SprintImpl(pi);
        TacheImpl ti = new TacheImpl(pi, si);

        //Null
        ti.supprimerTache(null, "test", "test");

        ti = new TacheImpl(pi, si);
        ti.supprimerTache("test", null, "test");

        ti = new TacheImpl(pi, si);
        ti.supprimerTache("test", "test", null);

        //Vide
        ti = new TacheImpl(pi, si);
        ti.supprimerTache("", "test", "test");

        ti = new TacheImpl(pi, si);
        ti.supprimerTache("test", "", "test");

        ti = new TacheImpl(pi, si);
        ti.supprimerTache("test", "test", "");
    }

    @Test
    public void supprimerTacheTest() {
        ProjetImpl pi = new ProjetImpl();
        SprintImpl si = new SprintImpl(pi);
        TacheImpl ti = new TacheImpl(pi, si);
        UtilisateurImpl ui = new UtilisateurImpl();
        LocalDate debut = LocalDate.of(2025, 01, 01);
        LocalDate fin = LocalDate.of(2025, 12, 31);

        Tache t = new Tache("idtache", "titre", "description", "statut", "assigneA");
        Sprint s = new Sprint("idsprint", 99, "objectif", debut, fin);
        Projet p = new Projet("idprojet", "nom", "description");
        Utilisateur u = new Utilisateur("nom", "role");

        pi.ajouterProjet(p);
        si.ajouterSprint("idprojet", s);
        ti.ajouterTache("idprojet", "idsprint", t);

        Assert.assertEquals("La liste de tache non initialée correctement", 1, s.getTaches().size());

        ti.supprimerTache("idprojet", "idsprint", "idtache");

        Assert.assertEquals("La suppression de la tâche n'a pas été effectuée", 0, s.getTaches().size());
    }
}
