package ca.uqam.sprindo.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Classe qui modelise un sprint avec les attributs debut, fin
 * id, numero et objectif qui lie une liste de tâches.
 *
 * @author l'équipe G-PA-DI-D
 * @version 5 déc, 2025
 */
public class Sprint {

    //Attributs d'instance
    LocalDate debut;
    LocalDate fin;
    private String id;
    private int numero;
    private String objectif;
    private final List<Tache> taches;

    /**
     * Constructeur de sprint
     *
     * @param id        ID du sprint
     * @param numero    numéro du sprint
     * @param objectif  objectif du sprint
     * @param debut     date de début du sprint
     * @param fin       date de fin du sprint
     *
     */
    public Sprint(String id, int numero, String objectif, LocalDate debut, LocalDate fin) {
        this.id = id;
        this.numero = numero;
        this.objectif = objectif;
        this.debut = debut;
        this.fin = fin;
        this.taches = new ArrayList<>();
    }

    /**
     * Permet d'obtenir l'ID d'un sprint
     *
     * @return l'ID du sprint
     */
    public String getId() {
        return id;
    }

    /**
     * Permet de modifier l'ID d'un sprint
     *
     * @param id le nouvel ID à mettre
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Permet d'obtenir le numéro d'un sprint
     *
     * @return le numéro du sprint
     */
    public int getNumero() {
        return numero;
    }

    /**
     * Permet de modifier le numéro d'un sprint
     *
     * @param numero le nouveau numéro à mettre
     */
    public void setNumero(int numero) {
        this.numero = numero;
    }

    /**
     * Permet d'obtenir l'objectif d'un sprint
     *
     * @return l'objectif du sprint
     */
    public String getObjectif() {
        return objectif;
    }

    /**
     * Permet de modifier l'objectif d'un sprint
     *
     * @param objectif le nouvel objectif à mettre
     */
    public void setObjectif(String objectif) {
        this.objectif = objectif;
    }

    /**
     * Permet d'obtenir la date de début d'un sprint
     *
     * @return la date de début du sprint
     */
    public LocalDate getDebut() {
        return debut;
    }

    /**
     * Permet de modifier la date de début d'un sprint
     *
     * @param debut la nouvelle date de début à mettre
     */
    public void setDebut(LocalDate debut) {
        this.debut = debut;
    }

    /**
     * Permet d'obtenir la date de fin d'un sprint
     *
     * @return la date de fin du sprint
     */
    public LocalDate getFin() {
        return fin;
    }

    /**
     * Permet de modifier la date de fin d'un sprint
     *
     * @param fin la nouvelle date de fin à mettre
     */
    public void setFin(LocalDate fin) {
        this.fin = fin;
    }

    /**
     * Permet d'obtenir la liste de tâches du sprint
     *
     * @return la liste de tâches du sprint
     */
    public List<Tache> getTaches() {
        return taches;
    }

    /**
     * Permet de formatter un Sprint en toString
     *
     * @return le sprint formatté
     */
    @Override
    public String toString() {
        return "\n🏃 Sprint\n" + "───────────────\n" + "ID           : " + id + "\n" + "Numéro       : "
                + numero + "\n" + "Objectif     : " + objectif + "\n" + "Début        : " + debut + "\n"
                + "Fin          : " + fin + "\n";
    }

    /**
     * Permet de comparer deux sprints
     *
     * @param o l'objet qu'on compare
     * @return un booléen qui indique si les sprints étaient égaux
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Sprint sprint)) {
            return false;
        }
        return numero == sprint.numero && Objects.equals(id, sprint.id) && Objects.equals(objectif,
                sprint.objectif) && Objects.equals(debut, sprint.debut) && Objects.equals(fin, sprint.fin)
                && Objects.equals(taches, sprint.taches);
    }

    /**
     * Permet d'obtenir le hashcode d'un sprint
     *
     * @return le hashcode du sprint
     */
    @Override
    public int hashCode() {
        return Objects.hash(id, numero, objectif, debut, fin, taches);
    }
}