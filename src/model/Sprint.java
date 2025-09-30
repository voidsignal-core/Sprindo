package model;

import java.time.LocalDate;

public class Sprint {
    //Attributs de classe
    private static int prochainID = 1;

    //Attributs d'instance
    private String id;
    private int numero;
    private String objectif;
    LocalDate debut;
    LocalDate fin;

    //Constructeur
    public Sprint(int numero, String objectif,
                  LocalDate debut, LocalDate fin) {
        this.id = String.valueOf(prochainID++);
        this.numero = numero;
        this.objectif = objectif;
        this.debut = debut;
        this.fin = fin;
    }

    //Getters
    public String getId() { return id; }

    public int getNumero() { return numero; }

    public String getObjectif() { return objectif; }

    public LocalDate getDebut() { return debut; }

    public LocalDate getFin() { return fin; }


    //Setters
    public void setNumero(int numero) { this.numero = numero; }

    public void setObjectif(String objectif) { this.objectif = objectif; }

    public void setDebut(LocalDate debut) { this.debut = debut; }

    public void setFin(LocalDate fin) { this.fin = fin; }
}

