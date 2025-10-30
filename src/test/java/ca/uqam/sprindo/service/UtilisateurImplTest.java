package ca.uqam.sprindo.service;

import ca.uqam.sprindo.model.Utilisateur;
import org.junit.Assert;
import org.junit.Test;

public class UtilisateurImplTest {

    //ajouterUtilisateur
    //TODO : creer des objets en Before
    //TODO : checkstyle : en local et/ou Maven
    @Test(expected = IllegalArgumentException.class)
    public void ajouterUtilisateurTestNull() {
        UtilisateurImpl utilisateurImpl = new UtilisateurImpl();
        utilisateurImpl.ajouterUtilisateur(null);
    }

    @Test
    public void ajouterUtilisateurTestAjout() {
        Utilisateur u = new Utilisateur("Pathfinder", "jeu de");
        UtilisateurImpl ui = new UtilisateurImpl();

        ui.ajouterUtilisateur(u);

        //TODO : comment faire pour aller récupérer utilisateur sans utiliser getUtilsateur...
        Assert.assertEquals("ArrayList vide", 1, ui.getUtilisateurs().size());
        Assert.assertTrue("L'utilisateur n'est pas contenu dans la ArrayList", ui.getUtilisateurs().contains(u));
    }

    //getUtilisateur
    @Test(expected = IllegalArgumentException.class)
    public void getUtilisateurTestNull() {
        UtilisateurImpl utilisateurImpl = new UtilisateurImpl();
        utilisateurImpl.getUtilisateur(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void getUtilisateurTestVide() {
        UtilisateurImpl utilisateurImpl = new UtilisateurImpl();
        utilisateurImpl.getUtilisateur("");
    }

    //TODO : comment faire pour tester sans la methode ajouter?...
    @Test
    public void getUtilisateurTestTrouvable() {
        Utilisateur u = new Utilisateur("Pathfinder", "jeu de");
        UtilisateurImpl ui = new UtilisateurImpl();

        ui.ajouterUtilisateur(u);

        Assert.assertEquals("l'utilisateur n'a pas été trouvé", u, ui.getUtilisateur("Pathfinder"));
    }

    @Test
    public void getUtilisateurTestIntrouvable() {
        Utilisateur u = new Utilisateur("Pathfinder", "jeu de");
        Utilisateur v = new Utilisateur("Kev", "DM");
        UtilisateurImpl ui = new UtilisateurImpl();

        ui.ajouterUtilisateur(v);

        Assert.assertNotEquals("un utilisateur a été trouvé, mais il n'aurait pas du être trouvé", u,
                ui.getUtilisateur("Pathfinder"));
    }

    //TODO autre exemple simple : creer un contenu à l'objet pour le comparer
    @Test
    public void getUtilisateursTest() {
        UtilisateurImpl ui = new UtilisateurImpl();
        Assert.assertEquals("La liste des utilisateurs est différente de la liste retournée", ui.getUtilisateurs(),
                ui.getUtilisateurs());
    }
}
