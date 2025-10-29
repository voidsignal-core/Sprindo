package ca.uqam.sprindo.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Sprint {

    //Attributs d'instance
    private String id;
    private int numero;
    private String objectif;
    LocalDate debut;
    LocalDate fin;
    private List<Tache> taches;

    //Constructeur
    public Sprint(String id, int numero, String objectif,
                  LocalDate debut, LocalDate fin) {
        this.id = id;
        this.numero = numero;
        this.objectif = objectif;
        this.debut = debut;
        this.fin = fin;
        this.taches = new ArrayList<>();
    }

    //Getters
    public String getId() {
        return id;
    }

    public int getNumero() {
        return numero;
    }

    public String getObjectif() {
        return objectif;
    }

    public LocalDate getDebut() {
        return debut;
    }

    public LocalDate getFin() {
        return fin;
    }

    public List<Tache> getTaches() {
        return taches;
    }


    //Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setObjectif(String objectif) {
        this.objectif = objectif;
    }

    public void setDebut(LocalDate debut) {
        this.debut = debut;
    }

    public void setFin(LocalDate fin) {
        this.fin = fin;
    }

    @Override
    public String toString() {
        return "\n🏃 Sprint\n" +
                "───────────────\n" +
                "ID           : " + id + "\n" +
                "Numéro       : " + numero + "\n" +
                "Objectif     : " + objectif + "\n" +
                "Début        : " + debut + "\n" +
                "Fin          : " + fin + "\n";
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Sprint sprint)) return false;
        return numero == sprint.numero && Objects.equals(id, sprint.id) && Objects.equals(objectif, sprint.objectif) && Objects.equals(debut, sprint.debut) && Objects.equals(fin, sprint.fin) && Objects.equals(taches, sprint.taches);
    }

}

