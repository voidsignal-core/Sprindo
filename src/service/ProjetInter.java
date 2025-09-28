package service;

import model.Projet;
import java.util.ArrayList;

/**
 * Interface de ProjetImpl
 * @author l'équipe G-PA-DI-D
 * @version Sept,2025
 */

public interface ProjetInt {
    void ajouterProjet(Projet p);
    Projet getProjet(String id);
    ArrayList<Projet> getProjets();
}
