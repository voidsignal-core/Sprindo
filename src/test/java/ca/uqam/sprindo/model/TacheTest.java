package ca.uqam.sprindo.model;

import org.junit.Assert;
import org.junit.Test;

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

    @Test
    public void testConstructeurEtGetters () {
        Tache t = new Tache(ID,TITRE,DESC,STATUS,ASSIGNEA);

        Assert.assertEquals(ID,t.getId());
        Assert.assertEquals(TITRE,t.getTitre());
        Assert.assertEquals(DESC,t.getDescription());
        Assert.assertEquals(STATUS,t.getStatut());
        Assert.assertEquals(ASSIGNEA,t.getAssigneA());
    }

    @Test
    public void testSetters () {
        Tache t = new Tache(ID,TITRE,DESC,STATUS,ASSIGNEA);

        t.setId(SETID);
        t.setTitre(SETTITRE);
        t.setDescription(SETDESC);
        t.setStatut(SETSTATUS);
        t.setAssigneA(SETASSIGNEA);

        Assert.assertEquals(SETID,t.getId());
        Assert.assertEquals(SETTITRE,t.getTitre());
        Assert.assertEquals(SETDESC,t.getDescription());
        Assert.assertEquals(SETSTATUS,t.getStatut());
        Assert.assertEquals(SETASSIGNEA,t.getAssigneA());
    }

    @Test
    public void testToString() {
        Tache t = new Tache(ID,TITRE,DESC,STATUS,ASSIGNEA);

        Assert.assertEquals(STRINGATTENDU,t.toString());
    }

    @Test
    public void testEquals() {
        Tache t1 = new Tache(ID,TITRE,DESC,STATUS,ASSIGNEA);
        Tache t2 = new Tache(ID,TITRE,DESC,STATUS,ASSIGNEA);
        Tache t3 = new Tache(SETID,SETTITRE,SETDESC,SETSTATUS,SETASSIGNEA);

        Assert.assertEquals(t1,t2);
        Assert.assertNotEquals(null,t1);
        Assert.assertNotEquals(t1,t3);
        Assert.assertNotEquals("autre objet",t1);
    }
}
