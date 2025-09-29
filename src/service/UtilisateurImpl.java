/**
 * Classe qui implémente la classe Utilisateur.
 *
 * @author Charles Roy (ROYC08128807)
 * @version 29 sept 2025
 */

package service;
import model.Utilisateur;
import java.util.ArrayList;

public class UtilisateurImpl {


    //À COMPLETER
    //attribut d'instance
    private ArrayList<Utilisateur> utilisateurs = new ArrayList<>(); //liste des utilisateurs inscrits sur le site


    /**
     * Ajouter un utilisateur
     */
    void ajouterUtilisateur(Utilisateur utilisateur) {
///valider la fonctionnalité (new est-ce suffisant?)
    new Utilisateur(utilisateur);
    }

    /**
     * Rechercher un utilisateur
     */
    Utilisateur getUtilisateur(String nom){
    return getUtilisateur(nom);
    }

    //À COMPLETER
    /**
     * Lister tous les utilisateurs dans une classe
     */
    List<Utilisateur> getUtilisateurs(){

    }

}