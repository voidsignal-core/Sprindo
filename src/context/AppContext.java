package context;
import service.SprintImpl;
import service.ProjetImpl;
import service.UtilisateurImpl;
import service.TacheImpl;


public class AppContext {

    public ProjetImpl projet;
    public UtilisateurImpl utilisateur;
    public SprintImpl sprint;
    public TacheImpl tache;

    public AppContext() {
        this.projet = new ProjetImpl();
        this.utilisateur = new UtilisateurImpl();
        this.sprint = new SprintImpl();
        this.tache = new TacheImpl();
    }
}
