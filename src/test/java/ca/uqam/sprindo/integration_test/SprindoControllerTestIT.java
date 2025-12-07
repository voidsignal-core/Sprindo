package ca.uqam.sprindo.integration_test;

import static org.mockito.Mockito.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import ca.uqam.sprindo.contexte.ContexteApplication;
import ca.uqam.sprindo.controller.SprindoController;
import ca.uqam.sprindo.model.Projet;
import ca.uqam.sprindo.model.Tache;
import ca.uqam.sprindo.service.ProjetImpl;
import ca.uqam.sprindo.service.TacheImpl;
import ca.uqam.sprindo.view.Message;
import ca.uqam.sprindo.view.SprindoVue;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class SprindoControllerTestIT {

  @Mock
  private SprindoVue vue;

  @Mock
  private ProjetImpl projetService;

  @Mock
  private TacheImpl tacheService;

  @Mock
  private ContexteApplication contexte;

  @InjectMocks
  private SprindoController sprindoController;

  @Before
  public void setUp() {
    MockitoAnnotations.initMocks(this);

    when(contexte.getProjetService()).thenReturn(projetService);
    when(contexte.getTacheService()).thenReturn(tacheService);
    when(vue.saisirID(anyString())).thenReturn("projet1", "sprint2");
  }

  @Test
  public void testAfficherProjetExistant() {
    List<Projet> projets = Arrays.asList(
        new Projet("p1", "Projet1", "ProjetDes1"),
        new Projet("p2", "Projet2", "ProjetDes2")
    );

    when(projetService.getProjets()).thenReturn(projets);

    sprindoController.afficherProjets();
    verify(projetService).getProjets();
    verify(vue).afficherListe(projets, Message.Projet.MSG_AFF_PROJET,
        Message.Projet.MSG_AUNCUN_PROJET);
    verify(vue, never()).afficherMessage(anyString());
  }

  @Test
  public void testAfficherProjets_AucunProjet() {
    when(projetService.getProjets()).thenReturn(Collections.emptyList());

    sprindoController.afficherProjets();

    verify(projetService).getProjets();
    verify(vue).afficherListe(Collections.emptyList(), Message.Projet.MSG_AFF_PROJET,
        Message.Projet.MSG_AUNCUN_PROJET);
    verify(vue, never()).afficherMessage(anyString());
  }

  @Test
  public void testAfficherTache_TachesExistantes() {
    List<Tache> taches = Arrays.asList(
        new Tache("1", "Tâche 1", "Desc 1", "EN_COURS", "Alice"),
        new Tache("2", "Tâche 2", "Desc 2", "FAIT", "Bob")
    );
    when(tacheService.getTachesParSprint("projet1", "sprint2")).thenReturn(taches);

    sprindoController.afficherTache();

    verify(tacheService).getTachesParSprint("projet1", "sprint2");
    verify(vue).afficherListe(taches, Message.Tache.MSG_AFF_TACHE, Message.Tache.MSG_AUNCUN_TACHE);
    verify(vue, never()).afficherMessage(anyString());
  }

  @Test
  public void testAfficherTache_AucuneTache() {
    when(tacheService.getTachesParSprint("projet1", "sprint2")).thenReturn(Collections.emptyList());

    sprindoController.afficherTache();

    verify(tacheService).getTachesParSprint("projet1", "sprint2");
    verify(vue).afficherListe(Collections.emptyList(), Message.Tache.MSG_AFF_TACHE,
        Message.Tache.MSG_AUNCUN_TACHE);
    verify(vue, never()).afficherMessage(anyString());
  }

  @Test
  public void testAfficherTache_IllegalArgumentException() {
    when(tacheService.getTachesParSprint("projet1", "sprint2"))
        .thenThrow(new IllegalArgumentException("ID invalide"));

    sprindoController.afficherTache();

    verify(vue).afficherMessage(Message.ERREUR + "ID invalide");
  }

  @Test
  public void testAfficherTache_NoSuchElementException() {
    when(tacheService.getTachesParSprint("projet1", "sprint2"))
        .thenThrow(new NoSuchElementException("Sprint non trouvé"));

    sprindoController.afficherTache();

    verify(vue).afficherMessage(Message.ERREUR + "Sprint non trouvé");
  }
}
