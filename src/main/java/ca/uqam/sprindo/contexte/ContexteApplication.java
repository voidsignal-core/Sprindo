package ca.uqam.sprindo.contexte;

import ca.uqam.sprindo.service.ProjetImpl;
import ca.uqam.sprindo.service.SprintImpl;
import ca.uqam.sprindo.service.TacheImpl;
import ca.uqam.sprindo.service.UtilisateurImpl;
import ca.uqam.sprindo.view.SprindoVue;

/**
 * ContexteApplication initialise et centralise les différents services et la vue
 * de l'application Sprindo.
 *
 * <p>Cette classe agit comme un conteneur d'injection simple :
 * elle instancie les services (Projet, Sprint, Tâche, Utilisateur)
 * ainsi que la vue, et fournit des méthodes d'accès.</p>
 *
 * <p>Elle permet de garantir la cohérence des dépendances
 * entre les différentes couches de l'application (MVC).</p>
 */
public class ContexteApplication {
    /** Service de gestion des projets. */
    private final ProjetImpl projetService;

    /** Service de gestion des sprints. */
    private final SprintImpl sprintService;

    /** Service de gestion des utilisateurs. */
    private final UtilisateurImpl utilisateurService;

    /** Service de gestion des tâches. */
    private final TacheImpl tacheService;

    /** Vue console de l'application Sprindo. */
    private final SprindoVue sprindoVue;

  /**
   * Constructeur par défaut.
   * <p>Instancie tous les services et la vue en respectant leurs dépendances.</p>
   */
  public ContexteApplication() {
    this.projetService = new ProjetImpl();
    this.utilisateurService = new UtilisateurImpl();
    this.sprintService = new SprintImpl(projetService);
    this.tacheService = new TacheImpl(projetService, sprintService);
    this.sprindoVue = new SprindoVue();
  }

  /**
   * Retourne le service de gestion des projets.
   * @return instance de {@link ProjetImpl}
   */
  public ProjetImpl getProjetService() {
    return projetService;
  }

  /**
   * Retourne le service de gestion des sprints.
   * @return instance de {@link SprintImpl}
   */
  public SprintImpl getSprintService() {
    return sprintService;
  }

  /**
   * Retourne le service de gestion des utilisateurs.
   * @return instance de {@link UtilisateurImpl}
   */
  public UtilisateurImpl getUtilisateurService() {
    return utilisateurService;
  }

  /**
   * Retourne le service de gestion des tâches.
   * @return instance de {@link TacheImpl}
   */
  public TacheImpl getTacheService() {
    return tacheService;
  }

  /**
   * Retourne la vue console de l'application.
   * @return instance de {@link SprindoVue}
   */
  public SprindoVue getSprindoVue() {
    return sprindoVue;
  }
}
