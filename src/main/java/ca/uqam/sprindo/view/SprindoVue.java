package ca.uqam.sprindo.view;

import ca.uqam.sprindo.model.Projet;
import ca.uqam.sprindo.model.Sprint;
import ca.uqam.sprindo.model.Tache;
import ca.uqam.sprindo.util.SaisieUtils;
import ca.uqam.sprindo.util.DateUtils;

import java.time.format.DateTimeParseException;
import java.util.List;
import java.time.LocalDate;

public class SprindoVue {


    public void afficherMessage(String message) {
        System.out.println(message);
    }

    public Projet saisirProjet() {
        String id = SaisieUtils.saisirTexteOuAnnuler(Message.Projet.MSG_ID);
        if (id.isEmpty()) return null;
        String nom = SaisieUtils.saisirTexteOuAnnuler(Message.Projet.MSG_NOM);
        if (nom.isEmpty()) return null;
        String desc = SaisieUtils.saisirTexteOuAnnuler(Message.Projet.MSF_DESC);
        if (desc.isEmpty()) return null;

        return new Projet(id, nom, desc);
    }

    public <T> void afficherListe(
            List<T> elements,
            String messageIntro,
            String messageVide
    ) {
        if (!elements.isEmpty()) {
            System.out.println(messageIntro);
            for (T element : elements) {
                System.out.println(element.toString());
            }
            System.out.println(Message.Menu.MSG_RETOUR_MENU);
        } else {
            System.out.println(messageVide);
        }
    }

    public void afficherProjet(List<Projet> projets) {
        if (!projets.isEmpty()) {
            System.out.println(Message.Projet.MSG_AFF_PROJET);
            for (Projet projet : projets) {
                System.out.println("- " + projet);
            }
            System.out.println(Message.Menu.MSG_RETOUR_MENU);
        } else {
            System.out.println(Message.Projet.MSG_AUNCUN_PROJET);
        }
    }

    public String saisirID(String message) {
        return SaisieUtils.saisirTexteOuAnnuler(message);
    }

    public Sprint saisirSprint() {
        String sprintID = SaisieUtils.saisirTexteOuAnnuler(Message.Sprint.MSG_ENTREE_ID_SPRINT);

        String sprintNoStr = SaisieUtils.saisirTexteOuAnnuler(Message.Sprint.MSG_ENTREE_NO_SPRINT);
        int sprintNo;
        try {
            sprintNo = Integer.parseInt(sprintNoStr);
        } catch (NumberFormatException e) {
            afficherMessage("Numéro de sprint invalide.");
            return null;
        }
        String sprintObj = SaisieUtils.saisirTexteOuAnnuler(Message.Sprint.MSG_ENTREE_OBJ_SPRINT);
        LocalDate dateDebut;
        LocalDate dateFin;
        try {
            dateDebut = DateUtils.parseDate(
                    SaisieUtils.saisirTexteOuAnnuler(Message.Sprint.MSG_ENTREE_DATE_DEBUT)
            );
            dateFin = DateUtils.parseDate(
                    SaisieUtils.saisirTexteOuAnnuler(Message.Sprint.MSG_ENTREE_DATE_FIN)
            );
        } catch (DateTimeParseException e) {
            afficherMessage(Message.Sprint.MSG_ERR_FORMAT_DATE);
            return null;
        }
        if (dateFin.isBefore(dateDebut)) {
            throw new IllegalArgumentException(Message.Sprint.MSG_ERR_FIN_AVANT_DEBUT);
        }
        return new Sprint(sprintID, sprintNo, sprintObj, dateDebut, dateFin);
    }


    public void afficherSprint(List<Sprint> sprints) {
        if (!sprints.isEmpty()) {
            System.out.println(Message.Sprint.MSG_AFF_SPRINT);
            for (Sprint sprint : sprints) {
                System.out.println("- " + sprint);
            }
            System.out.println(Message.Menu.MSG_RETOUR_MENU);

        } else {
            System.out.println(Message.Sprint.MSG_AUNCUN_SPRINT);
        }
    }

    public Tache saisirTache() {
        String tacheID = SaisieUtils.saisirTexteOuAnnuler(Message.Tache.MSG_ENTREE_ID_TACHE);
        String titre = SaisieUtils.saisirTexteOuAnnuler(Message.Tache.MSG_ENTREE_TITRE_TACHE);
        String desc = SaisieUtils.saisirTexteOuAnnuler(Message.Tache.MSG_ENTREE_DESC_TACHE);

        return new Tache(tacheID, titre, desc, Message.STATUT_FAIRE, null);
    }

}
