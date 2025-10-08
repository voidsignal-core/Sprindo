package view;

import model.*;
import util.SaisieUtils;

import java.util.List;

public class SprindoVue {


    public void afficherMessage(String message){
        System.out.println(message);
    }

    public Projet saisirProjet() {
        String id = SaisieUtils.saisirTexteOuAnnuler(Message.Projet.MSG_ID);
        if (id.isEmpty()) return null;
        String nom = SaisieUtils.saisirTexteOuAnnuler(Message.Projet.MSG_NOM);
        if (nom.isEmpty()) return null;
        String desc = SaisieUtils.saisirTexteOuAnnuler(Message.Projet.MSF_DESC);
        if (desc.isEmpty()) return null;

        return new Projet(id,nom,desc);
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
}
