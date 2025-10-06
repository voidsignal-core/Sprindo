import model.Projet;
import model.Sprint;
import model.Tache;
import model.Utilisateur;
import service.ProjetImpl;
import service.SprintImpl;
import service.TacheImpl;
import service.UtilisateurImpl;

import java.time.LocalDate;

public class Test {

    public static void main(String[] args) {


        /**
         * LES MÉTHODES DEVRONT ÊTRE EN MODE PUBLIC POUR CES TESTS
         * IL FAUT AUSSI DES ToString POUR PERMETTRE L'AFFICHAGE DES MODELES
         */


        //test des constructeurs, setters et getters
        Projet p1 = new Projet("id1", "nom1", "description1");
        Projet p2 = new Projet("id2", "nom2", "description2");
        Projet p3 = new Projet("id3", "nom3", "description3");
        Projet p4 = new Projet("id4", "nom4", "description4");
        Projet p5 = new Projet("id5", "nom5", "description5");
        Projet p6 = new Projet("id6", "nom6", "description6");

        Sprint s1 = new Sprint(1, "Objectif1", LocalDate.now(), LocalDate.now().plusDays(7));
        Sprint s2 = new Sprint(2, "Objectif2", LocalDate.now().plusDays(7), LocalDate.now().plusDays(14));
        Sprint s3 = new Sprint(3, "Objectif3", LocalDate.now().plusDays(14), LocalDate.now().plusDays(21));
        Sprint s4 = new Sprint(4, "Objectif4", LocalDate.now().plusDays(21), LocalDate.now().plusDays(28));
        Sprint s5 = new Sprint(5, "Objectif5", LocalDate.now().plusDays(28), LocalDate.now().plusDays(35));
        Sprint s6 = new Sprint(6, "Objectif6", LocalDate.now().plusDays(35), LocalDate.now().plusDays(42));

        Tache t1 = new Tache("t1", "Titre1", "Description1", "A faire", "u1");
        Tache t2 = new Tache("t2", "Titre2", "Description2", "En cours", "u2");
        Tache t3 = new Tache("t3", "Titre3", "Description3", "En cours", "u3");
        Tache t4 = new Tache("t4", "Titre4", "Description4", "Terminée", "u4");
        Tache t5 = new Tache("t5", "Titre5", "Description5", "A faire", "u5");
        Tache t6 = new Tache("t6", "Titre6", "Description6", "Terminée", "u6");

        Utilisateur u1 = new Utilisateur("Alice", "Développeur");
        Utilisateur u2 = new Utilisateur("Bob", "Scrum Master");
        Utilisateur u3 = new Utilisateur("Charlie", "Product Owner");
        Utilisateur u4 = new Utilisateur("Diane", "Testeur");
        Utilisateur u5 = new Utilisateur("Eve", "Développeur");
        Utilisateur u6 = new Utilisateur("Frank", "Architecte");

        System.out.println("=== Projets créés ===");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);


        System.out.println("\n=== Sprints créés ===");
        System.out.println(s1);
        System.out.println(s2);

        System.out.println("\n=== Tâches créées ===");
        System.out.println(t1);
        System.out.println(t2);

        // Test des setters
        p1.setId("idTest");
        p1.setNom("nomTest");
        p1.setDescription("descriptionTest");
        s1.setNumero(2);
        s1.setObjectif("ObjectifModifié");
        s1.setDebut(LocalDate.now());
        s1.setFin(LocalDate.now());
        t1.setId("t2");
        t1.setTitre("TitreModifié");
        t1.setDescription("DescriptionModifiée");
        t1.setStatut("En cours");
        t1.setAssigneA("User2");
        u1.setNom("Bob");
        u1.setRole("Testeur");

        System.out.println("=== setters ===");
        System.out.println(p1);
        System.out.println(s1);
        System.out.println(t1);
        System.out.println(u1);

        // Test des getters
        System.out.println("=== getters ===");
        System.out.println("Projet ID: " + p1.getId());
        System.out.println("Projet Nom: " + p1.getNom());
        System.out.println("Projet Description: " + p1.getDescription());

        System.out.println("Sprint Numéro: " + s1.getNumero());
        System.out.println("Sprint Objectif: " + s1.getObjectif());
        System.out.println("Sprint Début: " + s1.getDebut());
        System.out.println("Sprint Fin: " + s1.getFin());

        System.out.println("Tâche ID: " + t1.getId());
        System.out.println("Tâche Titre: " + t1.getTitre());
        System.out.println("Tâche Description: " + t1.getDescription());
        System.out.println("Tâche Statut: " + t1.getStatut());
        System.out.println("Tâche Assignée à: " + t1.getAssigneA());

        System.out.println("Utilisateur Nom: " + u1.getNom());
        System.out.println("Utilisateur Rôle: " + u1.getRole());






        //voir s'il ne manque rien
        System.out.println("=== TEST DES IMPLÉMENTATIONS ===");

        System.out.println("-----P-----");
        ProjetImpl projetImpl = new ProjetImpl();
        Projet p1 = new Projet("p1", "Projet1", "Description1");
        Projet p2 = new Projet("p2", "Projet2", "Description2");

        projetImpl.ajouterProjet(p1);
        projetImpl.ajouterProjet(p2);

        System.out.println("Projets : " + projetImpl.getProjets());
        System.out.println("Projet p1 : " + projetImpl.getProjet("p1"));
        System.out.println();

        System.out.println("----S------");
        SprintImpl sprintImpl = new SprintImpl();
        Sprint s1 = new Sprint(1, "Objectif1", LocalDate.now(), LocalDate.now().plusDays(7));
        Sprint s2 = new Sprint(2, "Objectif2", LocalDate.now().plusDays(7), LocalDate.now().plusDays(14));

        sprintImpl.ajouterSprint("p1", s1);
        sprintImpl.ajouterSprint("p1", s2);

        System.out.println("Sprints du projet p1 : " + sprintImpl.getSprintsParProjet("p1"));
        System.out.println("Sprint 1 du projet p1 : " + sprintImpl.getSprint("p1", "1"));

        System.out.println("-----T-----");
        TacheImpl tacheImpl = new TacheImpl();
        Tache t1 = new Tache("t1", "Titre1", "Description1", "A faire", "User1");
        Tache t2 = new Tache("t2", "Titre2", "Description2", "En cours", "User2");

        tacheImpl.ajouterTache("p1", "1", t1);
        tacheImpl.ajouterTache("p1", "1", t2);

        System.out.println("Tâches du sprint 1 : " + tacheImpl.getTachesParSprint("p1", "1"));
        System.out.println("Tâche t1 : " + tacheImpl.getTache("p1", "1", "t1"));

        tacheImpl.assignerTache("p1", "1", "t1", "User3");
        tacheImpl.changerStatut("p1", "1", "t1", "Terminée");
        tacheImpl.supprimerTache("p1", "1", "t2");

        System.out.println("Tâches après modifications : " + tacheImpl.getTachesParSprint("p1", "1"));

        System.out.println("-----U-----");
        UtilisateurImpl utilisateurImpl = new UtilisateurImpl();
        Utilisateur u1 = new Utilisateur("Alice", "Développeur");
        Utilisateur u2 = new Utilisateur("Bob", "Testeur");

        utilisateurImpl.ajouterUtilisateur(u1);
        utilisateurImpl.ajouterUtilisateur(u2);

        System.out.println("Utilisateurs : " + utilisateurImpl.getUtilisateurs());
        System.out.println("Utilisateur Alice : " + utilisateurImpl.getUtilisateur("Alice"));

        System.out.println("\n ATTENTION, REMETTRE LES METHODES EN PRIVATE!!!!");
    }
}