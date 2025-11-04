/**
 * Classe qui implémente la classe Utilisateur.
 *
 * @author Charles Roy (ROYC08128807)
 * @version 29 sept 2025
 */

package ca.uqam.sprindo.service;

import ca.uqam.sprindo.model.Utilisateur;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class UtilisateurImpl {

    //attribut d'instance
    private ArrayList<Utilisateur> utilisateurs = new ArrayList<>(); //liste des utilisateurs inscrits sur le site

    /**
     * Ajouter un utilisateur
     *
     * @param utilisateur l'utilisateur à ajouter
     */
   public void ajouterUtilisateur(Utilisateur utilisateur) {
        if (utilisateur == null) {
            throw new IllegalArgumentException("L'utilisateur est null.");
        }
        utilisateurs.add(utilisateur);
    }

    /**
     * Rechercher un utilisateur
     * ANT : Si plusieurs utilisateurs portent le même nom, ne retournera qu'un d'entre eux.
     *
     * @param nom Le nom de l'utilisateur à trouver
     * @return l'utilisateur trouvé (null si non trouvé)
     */
   public Utilisateur getUtilisateur(String nom) {
        if (nom == null || nom.isEmpty()) {
            throw new IllegalArgumentException("Le nom est null ou vide.");
        }
        Utilisateur utilisateur = null;

        Iterator<Utilisateur> iterator = utilisateurs.iterator();
        while (iterator.hasNext()) {
            utilisateur = iterator.next();
            if (utilisateur.getNom().equals(nom)) {
                return utilisateur;
            }
        }
        return utilisateur;
    }

    /**
     * Lister tous les utilisateurs dans une classe
     *
     * @return les utilisateurs sous forme de liste
     */
    public List<Utilisateur> getUtilisateurs() {
        return utilisateurs;
    }

}