package ca.uqam.sprindo.model;

import org.junit.Assert;
import org.junit.Test;

import java.time.LocalDate;

public class SprintTest {

    private static final String ID = "SPM";
    private static final int NUM = 1;
    private static final String OBJ = "E.X.E";
    private static final LocalDate DATE_DEBUT = LocalDate.of(2020, 1, 1);
    private static final LocalDate DATE_FIN = LocalDate.of(2020, 12, 31);

    private static final String SETID = "MPS";
    private static final int SETNUM = 2;
    private static final String SETOBJ = "M.A.M.A";
    private static final LocalDate SETDATE_DEBUT = LocalDate.of(2022, 2, 2);
    private static final LocalDate SETDATE_FIN = LocalDate.of(2022, 12, 31);

    private static final String STRINGATTENDU = "\n🏃 Sprint\n" +
            "───────────────\n" +
            "ID           : " + ID + "\n" +
            "Numéro       : " + NUM + "\n" +
            "Objectif     : " + OBJ + "\n" +
            "Début        : " + DATE_DEBUT + "\n" +
            "Fin          : " + DATE_FIN + "\n";

    @Test
    public void testConstructeurEtGetters () {
        Sprint s = new Sprint(ID, NUM, OBJ, DATE_DEBUT, DATE_FIN);

        Assert.assertEquals(ID, s.getId());
        Assert.assertEquals(NUM, s.getNumero());
        Assert.assertEquals(OBJ, s.getObjectif());
        Assert.assertEquals(DATE_DEBUT, s.getDebut());
        Assert.assertEquals(DATE_FIN, s.getFin());
    }

    @Test
    public void testSetters() {
        Sprint s = new Sprint(ID, NUM, OBJ, DATE_DEBUT, DATE_FIN);

        s.setId(SETID);
        s.setNumero(SETNUM);
        s.setObjectif(SETOBJ);
        s.setDebut(SETDATE_DEBUT);
        s.setFin(SETDATE_FIN);

        Assert.assertEquals(SETID, s.getId());
        Assert.assertEquals(SETNUM, s.getNumero());
        Assert.assertEquals(SETOBJ, s.getObjectif());
        Assert.assertEquals(SETDATE_DEBUT, s.getDebut());
        Assert.assertEquals(SETDATE_FIN, s.getFin());
    }

    @Test
    public void testListeTacheInitiale() {
        Sprint s = new Sprint(ID, NUM, OBJ, DATE_DEBUT, DATE_FIN);

        Assert.assertNotNull(s.getTaches());
        Assert.assertTrue(s.getTaches().isEmpty());
    }

    @Test
    public void testToString() {
        Sprint s = new Sprint(ID, NUM, OBJ, DATE_DEBUT, DATE_FIN);

        Assert.assertEquals(STRINGATTENDU, s.toString());
    }

    @Test
    public void testEquals() {
        Sprint s1 = new Sprint(ID, NUM, OBJ, DATE_DEBUT, DATE_FIN);
        Sprint s2 = new Sprint(ID, NUM, OBJ, DATE_DEBUT, DATE_FIN);
        Sprint s3 = new Sprint(SETID, SETNUM, SETOBJ, SETDATE_DEBUT, SETDATE_FIN);

        Assert.assertEquals(s1, s2);
        Assert.assertNotEquals(null, s1);
        Assert.assertNotEquals(s1, s3);
        Assert.assertNotEquals("autre objet", s1);
    }
}
