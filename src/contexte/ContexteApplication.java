package contexte;

import service.SprintImpl;
import service.ProjetImpl;
import service.UtilisateurImpl;
import service.TacheImpl;
import view.SprindoVue;


public class ContexteApplication {

    private final ProjetImpl projetService;
    private final SprintImpl sprintService;
    private final UtilisateurImpl utilisateurService;
    private final TacheImpl tacheService;
    private final SprindoVue sprindoVue;

    public ContexteApplication() {
        this.projetService = new ProjetImpl();
        this.utilisateurService = new UtilisateurImpl();
        this.sprintService = new SprintImpl(projetService);
        this.tacheService = new TacheImpl(projetService, sprintService);
        this.sprindoVue = new SprindoVue();
    }

    public ProjetImpl getProjetService() {
        return projetService;
    }

    public SprintImpl getSprintService() {
        return sprintService;
    }

    public UtilisateurImpl getUtilisateurService() {
        return utilisateurService;
    }

    public TacheImpl getTacheService() {
        return tacheService;
    }

    public SprindoVue getSprindoVue() {
        return sprindoVue;
    }
}
