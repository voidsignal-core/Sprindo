/**
 * Une javadoc
 */

package service;

public class TacheImpl {

    /**
     * Une javadoc
     */
    void ajouterTache(String projetId, String sprintId, Tache t){}

    /**
     * Une javadoc
     */
    Tache getTache(String projetId, String sprintId, String tacheId){}

    /**
     * Une javadoc
     */
    List<Tache> getTachesParSprint(String projetId, String sprintId){}

    /**
     * Une javadoc
     */
    void assignerTache(String projetId, String sprintId, String tacheId, String utilisateur){}

    /**
     * Une javadoc
     */
    void changerStatut(String projetId, String sprintId, String tacheId, String nouveauStatut){}

    /**
     * Une javadoc
     */
    void supprimerTache(String projetId, String sprintId, String tacheId){}








}