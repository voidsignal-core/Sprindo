package ca.uqam.sprindo.service;

import ca.uqam.sprindo.model.Projet;
import ca.uqam.sprindo.model.Sprint;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Classe qui implémente le sprint modélisé
 *
 * @author l'équipe G-PA-DI-D
 * @version 5 déc, 2025
 */
public class SprintImpl {


  private ProjetImpl projet;

  /**
   * Constructeur de sprintImpl
   *
   * @param projet  ProjetImpl lié à ce sprintImpl
   *
   */
  public SprintImpl(ProjetImpl projet) {
    this.projet = projet;
  }

  /**
   * Ajoute un sprint dans le arrayList du projet correspondant
   *
   * @param projetId  ID du projet où le sprint va être ajouté
   * @param s         sprint à ajouter à ce projet
   *
   */
  public void ajouterSprint(String projetId, Sprint s) {
    Projet projetTemps = projet.getProjet(projetId);
    if (projetTemps == null) {
      throw new IllegalArgumentException("Projet introuvable pour l'ID : " + projetId);
    }
    if (s == null) {
      throw new IllegalArgumentException("Le sprint ne peut pas être null.");
    }
    if (s.getId() == null || s.getId().trim().isEmpty()) {
      throw new IllegalArgumentException("L'ID du sprint ne peut pas être vide ou null.");
    }
    projetTemps.getSprints().add(s);
  }

  /**
   * renvoie le sprint demandé en paramètre se situant dans
   * le projet spécifié en paramètre
   *
   * @param projetId  ID du projet
   * @param sprintId  ID du sprint
   * @return le sprint trouvé
   *
   */
  public Sprint getSprint(String projetId, String sprintId) {
    Projet projetTemps = projet.getProjet(projetId);
    if (projetTemps == null) {
      throw new IllegalArgumentException("Projet introuvable pour l'ID : " + projetId);
    }
    if (sprintId == null) {
      throw new IllegalArgumentException("ID de sprint invalide");
    }
    for (Sprint s : projetTemps.getSprints()) {
      if (sprintId.equals(s.getId())) {
        return s;
      }
    }
    throw new NoSuchElementException("Sprint introuvable pour l'ID : " + sprintId);
  }

  /**
   * retourne une liste de sprint contenus dans un certain projet
   *
   * @param projetId  ID du projet
   * @return la liste de sprints du projet
   *
   */
  public List<Sprint> getSprintsParProjet(String projetId) {
    Projet projetTemps = projet.getProjet(projetId);
    if (projetTemps == null) {
      throw new IllegalArgumentException("Projet introuvable pour l'ID : " + projetId);
    }
    return projetTemps.getSprints();
  }
}