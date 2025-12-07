package ca.uqam.sprindo.service;

import ca.uqam.sprindo.model.Projet;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Classe qui permet d'Ajouter un projet, récupérer un projet par identifiant et lister tous les
 * projets.
 *
 * @author l'équipe G-PA-DI-D
 * @version 1, Oct, 2025
 */

public class ProjetImpl {

  //ATTRIBUTS D'INSTANCE
  private final List<Projet> projets;

  /**
   * Construteur
   */
  public ProjetImpl() {
    this.projets = new ArrayList<>();
  }

  /**
   * Cette methode permet d'ajouter un projet dans la liste de projet
   *
   * @param p nouveau projet qu'il faut ajouter
   */
  public void ajouterProjet(Projet p) {
    //ajoute un projet null
    if (p == null) {
      throw new IllegalArgumentException("Le projet ne peut pas être null.");
    }
    //ajoute un projojet avec un Id null ou vide.
    if (p.getId() == null || p.getId().trim().isEmpty()) {
      throw new IllegalArgumentException("L'ID du projet ne peut pas être vide ou null.");
    }
    //ajoute un projojet avec un nom null ou vide.
    if (p.getNom() == null || p.getNom().trim().isEmpty()) {
      throw new IllegalArgumentException("Le nom du projet ne peut pas être vide ou null.");
    }

    for (Projet projetExiste : projets) {
      //Empêche ajouter en double
      if (projetExiste.getId().equals(p.getId())) {
        throw new IllegalArgumentException("Un projet avec cet ID existe déjà : " + p.getId());
      }
    }

    projets.add(p);
  }

  /**
   * Cette methode permet de récupérer un projet par un id
   *
   * @param id le Id d'un projet qu'il faut récupérer
   * @return le projet correspondant, ou null si aucun projet ne correspond
   */
  public Projet getProjet(String id) {
    //eviter le Id null ou vide
    if (id == null || id.isEmpty()) {
      throw new IllegalArgumentException("Projet introuvable pour l'ID : " + id);
    }
    for (Projet p : projets) {
      if (id.equals(p.getId())) {
        return p;
      }
    }
    throw new NoSuchElementException("Projet introuvable pour l'ID : " + id);
  }

  /**
   * Cette methode permet de lister tous les projets dans la liste de projet
   *
   * @return projets tous les projets
   */
  public List<Projet> getProjets() {
    return projets;
  }

}
