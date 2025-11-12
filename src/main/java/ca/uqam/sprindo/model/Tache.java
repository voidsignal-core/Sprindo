/**
 * Classe qui modèlise une Tâche.
 *
 * @author Charles Roy (ROYC08128807)
 * @version 29 sept 2025
 */

package ca.uqam.sprindo.model;

import java.util.Objects;

public class Tache {

  //ATTRIBUTS D'INSTANCE
  private String id;
  private String titre;
  private String description;
  private String statut;
  private String assigneA;

  //Constructeur


  public Tache(String id, String titre, String description, String statut, String assigneA) {
    this.id = id;
    this.titre = titre;
    this.description = description;
    this.statut = statut;
    this.assigneA = assigneA;
  }

  //Getters

  public String getId() {
    return id;
  }


  public void setId(String id) {
    this.id = id;
  }


  public String getTitre() {
    return titre;
  }


  public void setTitre(String titre) {
    this.titre = titre;
  }


  public String getDescription() {
    return description;
  }

  //Setters


  public void setDescription(String description) {
    this.description = description;
  }


  public String getStatut() {
    return statut;
  }


  public void setStatut(String statut) {
    this.statut = statut;
  }


  public String getAssigneA() {
    return assigneA;
  }


  public void setAssigneA(String assigneA) {
    this.assigneA = assigneA;
  }

  @Override
  public String toString() {
    return "\nTâche\n" + "───────────────\n" + "ID           : " + id + "\n" + "Titre        : "
        + titre + "\n" + "Description  : " + description + "\n" + "Statut       : " + statut + "\n"
        + "Assignée à   : " + assigneA + "\n";
  }

  @Override
  public boolean equals(Object o) {
    if (!(o instanceof Tache tache)) {
      return false;
    }
    return Objects.equals(id, tache.id) && Objects.equals(titre, tache.titre) && Objects.equals(
        description, tache.description) && Objects.equals(statut, tache.statut) && Objects.equals(
        assigneA, tache.assigneA);
  }


}
