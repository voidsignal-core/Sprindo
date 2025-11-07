package ca.uqam.sprindo.model;

import org.junit.Assert;
import org.junit.Test;

public class UtilisateurTest {

    private static final String NOM = "John Helldiver";
    private static final String ROLE = "PO";

    private static final String SETNOM = "John battlefield";
    private static final String SETROLE = "Scrum";

    private static final String STRINGATTENDU = "\nUtilisateur\n" +
            "───────────────\n" +
            "Nom          : " + NOM + "\n" +
            "Rôle         : " + ROLE + "\n";

    @Test
    public void testConstructeurEtGetters () {
        Utilisateur u = new Utilisateur(NOM,ROLE);

        Assert.assertEquals(NOM,u.getNom());
        Assert.assertEquals(ROLE,u.getRole());
    }

    @Test
    public void testSetters () {
        Utilisateur u = new Utilisateur(NOM,ROLE);

        u.setNom(SETNOM);
        u.setRole(SETROLE);

        Assert.assertEquals(SETNOM,u.getNom());
        Assert.assertEquals(SETROLE,u.getRole());
    }

    @Test
    public void testToString () {
        Utilisateur u = new Utilisateur(NOM,ROLE);

        Assert.assertEquals(STRINGATTENDU,u.toString());
    }

    @Test
    public void testEquals () {
        Utilisateur u1 = new Utilisateur(NOM,ROLE);
        Utilisateur u2 = new Utilisateur(NOM,ROLE);
        Utilisateur u3 = new Utilisateur(SETNOM,SETROLE);

        Assert.assertEquals(u1,u2);
        Assert.assertNotEquals(null,u1);
        Assert.assertNotEquals(u1,u3);
        Assert.assertNotEquals("autre objet",u1);
    }
}
