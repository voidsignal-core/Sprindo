package ca.uqam.sprindo.model;

import org.junit.Assert;
import org.junit.Test;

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

    @Test
    public void testConstructeurEtGetters () {
        Projet p = new Projet (ID,NOM,DESC);

        Assert.assertEquals(ID, p.getId());
        Assert.assertEquals(NOM, p.getNom());
        Assert.assertEquals(DESC,p.getDescription());
    }

    @Test
    public void testListeSprintInitiale() {
        Projet p = new Projet(ID, NOM, DESC);

        Assert.assertNotNull(p.getSprints());
        Assert.assertTrue(p.getSprints().isEmpty());
    }

    @Test
    public void testSetters () {
        Projet p = new Projet (ID,NOM,DESC);

        p.setId(SETID);
        p.setNom(SETNOM);
        p.setDescription(SETDESC);

        Assert.assertEquals(SETID,p.getId());
        Assert.assertEquals(SETNOM,p.getNom());
        Assert.assertEquals(SETDESC,p.getDescription());
    }

    @Test
    public void testToString () {
        Projet p = new Projet (ID,NOM,DESC);

        Assert.assertEquals(STRINGATTENDU,p.toString());
    }

    @Test
    public void testEquals () {
        Projet p1 = new Projet (ID,NOM,DESC);
        Projet p2 = new Projet (ID,NOM,DESC);
        Projet p3 = new Projet (SETID,SETNOM,SETDESC);

        Assert.assertEquals(p1, p2);
        Assert.assertNotEquals(null, p1);
        Assert.assertNotEquals(p1, p3);
        Assert.assertNotEquals("autre objet", p1);
    }
}
