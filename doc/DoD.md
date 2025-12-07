





Test d'intégration : exemple? Jacoco regarde les test d'intégration?

Test intégration : fonction dans une fonction (que ce soit dans une meme classe ou une classe différente)
Jacoco : je peux exclure IT pour la phase test... meme chose poure le surefire
Il faut nous déterminer quels tests sont un IT et autre Test
--elle est supposée de nous donner des exemple de test d'intégration

Les mock et les test d'intégrations sont difficiles à trouver dans notre projet.
Certain intégration sont fait avec des mock

Jacoco : on eclut les mock...et le 90% c'Est pour TOUS LES TESTS!! en moyenne. :)

selon fred, intergration-test est une phase qui existe dans maven... et tu ne peux pas juste créer des phases random de meme

ignorer les erreurs

=================QUESTION TP==================

Le correcteur va pas regarder les trucs manqué pour le sprint 2

Pour les test d'intégration, qu'est-ce qu'il faut tester exactement pour les test d'intégration? Parce qu'il me semble comprendre qu'avec les tests d'intérgration, on ne teste pas tout... mais seulement certaines parties essentielles. Ce serait quoi, ces classes, quelles interactions?

DOCUMENTATION : JAVADOC

PAGES : pour récupérer les artifacts : qui sont généré dans le stage test
à la fin du stadge il faut utiliser la bonne commande pour les sauvegarder
articfats :
Il faut dire "need"

Il faut faire clean à la fin - ou on sauvegarde au fur et à mesure ===> c'est mieux à la fin, en fait.

-------------------

Construction = JAR

-------------------

Jacoco : on peut faire un seul stage rapport : rapports-tests  -  rapports-couverture
AH! on est pas oubligé d'utiliser Jacoco pour test d'intégration

Intégration : quand on s'arette ? tant que 90% est là, c'est bon... meme si tu en as juste 1 ou deux c'est chill...
Pas besoin des Mock...

Javadoc : pas besoin, on peut garder le Warning... on focus CI-CD

screen shot pour ces confirgurations (point 4) --Réajouter Saida et correcteur

























# Définition de Terminé (Definition of Done - DoD)
### SPRINT 3

# DoD (Definition of Done)

- [x] Pipeline CI/CD exécuté sans erreur
- [x] Tous les jobs du pipeline implémentés et fonctionnels
- [x] Parallélisme conforme
- [x] Plugins Maven configurés et exécutés correctement
- [x] Analyses statiques sans anomalies majeures
- [x] Tests unitaires > 90 % de couverture
- [x] Tests d’intégration exécutés
- [x] Rapport de mutation généré
- [x] JavaDoc générée + publiée sur GitLab Pages
- [x] JAR final produit
- [x] Branch main protégée
- [x] Déclencheurs CI fonctionnels
- [x] README-CI.md complet et conforme
- [x] tests.md présent avec stratégie + résultats
- [x] Accès enseignants vérifié
- [x] Contributions-Sprint3.md complété
- [x] Tous les membres de l’équipe ont validé la livraison







# Définition de Terminé (Definition of Done - DoD)
### SPRINT 2 


- [x] Configuration de Maven
 
- [x] Implémentation des tests unitaires
 
- [x] Intégration de Checkstyle et correction du style conséquent
 
- [x] Intégration de JaCoCo

- [x] Mise en place des fonctionnalités de statistiques (sprints, utilisateurs, tâches, développeurs assignés) et mise à jour du menu interactif

- [x] Toutes les fonctionnalités ont testé manuellement

- [x] Le rapport avec captures d'écran des exemples d'exécution de l’application est écrit

- [x] Le projet doit être déposé le 9 novembre avec tous les documents dans le format de zip


### SPRINT 1
- [x] Les documents DOR, DOD, Équipe et Style ont été créés pour le projet.

- [x] Le code de création d'un nouveau projet, modification d'un projet et affichage d'une liste de projets ont été
  écrits.

- [x] Le code de création d'un nouveau sprint a été écrit et liées à un projet.

- [x] Le code de modification d'un sprint et d'affichage d'une liste de projets ont été écrit.

- [x] Le code de création d'une nouvelle tâche a été écrit et liées à un sprint.

- [x] Le code de modification d'une tâche et affichage d'une liste de tâches ont été écrit.

- [x] L’état d'une tâche peut être chargé selon la situation.

- [x] Une tâche peut être assignée à l’utilisateur et supprimée par l’utilisateur.

- [x] Le code de création d'un nouvel utilisateur, récupérer un utilisateur et affichage d'une liste d'utilisateurs ont
  été écrit.

- [x] L’application est créée avec l’architecture MVC.

- [x] Le code de main avec les options de choix est écrit.

- [x] Toutes les fonctionnalités ont testé manuellement.

- [x] Le report avec captures d'écran des exemples d'exécution de l’application est écrit.

- [x] Le projet doit être déposé le 12 octobre avec tous les documents dans le format de zip.

---
**Document mis à jour le 9 nov 2025
**Version** : 2.0
