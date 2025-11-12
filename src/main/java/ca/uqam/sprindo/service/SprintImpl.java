package ca.uqam.sprindo.service;

import ca.uqam.sprindo.model.Projet;
import ca.uqam.sprindo.model.Sprint;
import java.util.List;
import java.util.NoSuchElementException;

//Implémentation de la classe Sprint
public class SprintImpl {

  private ProjetImpl projet;

  //constructeur
  public SprintImpl(ProjetImpl projet) {
    this.projet = projet;
  }

  //ajoute un sprint dans le array list du projet correspondant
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

  //renvoie le sprint demandé en paramètre se situant dans le projet aussi en paramètre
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

  //retourne une liste de sprint contenant tous le contenu
  public List<Sprint> getSprintsParProjet(String projetId) {
    Projet projetTemps = projet.getProjet(projetId);
    if (projetTemps == null) {
      throw new IllegalArgumentException("Projet introuvable pour l'ID : " + projetId);
    }
    return projetTemps.getSprints();
  }
}
