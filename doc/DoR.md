# Definition of Ready - DoR

## Sprint 3

### Pipeline GitLab CI/CD (.gitlab-ci.yml)
#### Description
Pipeline complet CI/CD défini dans un fichier `.gitlab-ci.yml`.  
> En tant que développeur, je veux un pipeline GitLab CI/CD pour automatiser build, tests, analyses et publication.  
#### Critères d’acceptation
- Fichier `.gitlab-ci.yml` présent
- Tous les jobs définis
- Parallélisme respecté
- Stages ordonnés selon la logique Maven


### Analyses statiques
#### Description
Checkstyle, PMD et SpotBugs doivent analyser le code automatiquement.  
> En tant que développeur, je veux exécuter des analyses statiques pour assurer la qualité du code.  
#### Critères d’acceptation
- Ajustement dans `pom.xml`
- Trois jobs configurés
- Rapports générés
- Jobs en parallèle


### Tests unitaires
#### Description
Exécuter les tests unitaires avec Surefire.  
> En tant que développeur, je veux lancer automatiquement les tests unitaires pour valider les classes.  
#### Critères d’acceptation
- Ajustement dans `pom.xml`
- Job `unit-test` fonctionnel
- Tests OK
- Rapports présents


### Tests d’intégration
#### Description
Exécuter les tests `IT.java` via Failsafe.  
> En tant que développeur, je veux des tests d’intégration pour valider les interactions réelles.  
#### Critères d’acceptation
- Ajustement dans `pom.xml`
- Job `integration-test` présent
- Tests IT détectés
- Rapport produit


### Tests de mutation
#### Description
Exécuter PITest pour analyser la robustesse des tests.  
> En tant que développeur, je veux des tests de mutation pour vérifier l’efficacité de ma couverture.  
#### Critères d’acceptation
- Ajustement dans `pom.xml`
- Job PITest présent
- Rapport mutation généré


### Couverture (JaCoCo)
#### Description
Générer un rapport de couverture JaCoCo.  
> En tant que développeur, je veux connaître la couverture des tests pour assurer la qualité du projet.  
#### Critères d’acceptation
- Rapport JaCoCo généré
- Objectif 90 % visé


### Construction du JAR
#### Description
Générer le JAR final via Maven.  
> En tant que développeur, je veux produire un artefact exécutable du projet.  
#### Critères d’acceptation
- Job “construction” créé
- JAR dans les artefacts


### JavaDoc + GitLab Pages
#### Description
Générer et publier la JavaDoc automatiquement.  
> En tant que développeur, je veux publier la JavaDoc sur GitLab Pages.  
#### Critères d’acceptation
- JavaDoc générée
- Job Pages créé
- Site GitLab Pages fonctionnel


### Configuration GitLab
#### Description
Configuration des protections et déclencheurs CI.  
> En tant que développeur, je veux sécuriser la branche main et automatiser l’exécution du pipeline.  
#### Critères d’acceptation
- Branch main protégée
- Pas de push direct
- Pipeline sur push hors-main
- Pipeline sur MR vers main



### Documentation CI/CD
#### Description
Création du fichier `README-CI.md` documentant tout le pipeline.  
> En tant que développeur, je veux documenter la configuration CI pour faciliter la maintenance.  
#### Critères d’acceptation
- README-CI.md ajouté
- Lien dépôt + GitLab Pages
- Description pipeline et plugins


### Stratégie de tests
#### Description
Décrire la stratégie de tests dans `tests.md`.  
> En tant que développeur, je veux expliquer la logique et les résultats des tests.  
#### Critères d’acceptation
- `tests.md` présent
- Stratégie décrite
- Résultats synthétisés






## Sprint 2


### Configuration de Maven

#### Description:

Permettre à l’équipe de compiler et de gérer les dépendances du projet de manière uniforme. Structurer ce-dit projet selon l'architecture Maven

> En tant que développeur, je veux configurer Maven pour que le projet soit compilable et gérable avec ses dépendances.

#### Critères d’acceptation

- Le fichier `pom.xml` est créé et valide et les dépendances principales du projet sont déclarées (Junit 4.13.2, JaCoCo 0.8.12, Maven Checkstyle 3.3.0, et autres pulgins nécessaires);
- Les commandes Maven sont définies dans `build.md` et fonctionnent sans erreur;
- La structure standard Maven est respectée.


### Implémentation des tests unitaires

#### Description:

Assurer que les composants clés du projet peuvent être testés automatiquement

> En tant que développeur, je veux des tests unitaires pour garantir la stabilité du code.

#### Critères d’acceptation

- Les 5 classes demandées ont des tests pour les méthodes (`ProjetImpl.java`, `SprintImpl.java`, `TacheImpl.java`,
  `UtilisateurImpl.java`, `StatSprint.java`);
- Tous les tests passent chez tous les développeurs et développeuses.


### Intégration de Checkstyle et correction du style conséquent

#### Description:

Garantir le respect des conventions de style (Google)

> En tant que développeur, je veux intégrer Checkstyle de Google afin de prévenir les conflits de version et la lisibilité du code. Je veux aussi que les corrections conséquentes soient effectuées

#### Critères d’acceptation

- Le plugin Checkstyle est configuré dans `pom.xml`;
- Un fichier de configuration standard `.xml` est présent;
- Les violations de style sont affichées lors de l’exécution de `mvn checkstyle:check`;
- Le build échoue en cas de violation critique, mais tolère les avertissements (exemple : Javadoc manquante);
- Les corrections nécessaires sont effectués (violations majeures et bloquantes).

### Intégration de JaCoCo

#### Description:

Mesurer la couverture des tests unitaires

> En tant que développeur, je veux intégrer JaCoCo afin de voir la couverture des tests sur les classes importantes.

#### Critères d’acceptation

- Le plugin JaCoCo est configuré dans `pom.xml`;
- La commande `mvn test` génère un rapport de couverture.




### Mise en place des fonctionnalités de statistiques (sprints, utilisateurs, tâches, développeurs assignés) et mise à jour du menu interactif

#### Description:

Afficher des statistiques clés du projet et permettre une navigation simple via un menu interactif

> En tant qu’utilisateur, je veux visualiser les le nombre de sprints et d'utilisateurs par projet, ainsi que le nombre de tâches et développeurs assignés par sprint.

#### Critères d’acceptation

- Les statistiques par sprint, utilisateur, tâche et développeur sont calculées correctement;
- Le menu interactif est mis à jour pour l'accès à cette fonctionnalité.







## Sprint 1
### Créer la classe Projet.java

#### Description:

Permettre de créer un nouveau projet afin de démarrer la gestion de sprints et de tâches

> En tant qu'utilisateur, je veux pouvoir créer et renseigner un projet pour démarrer la gestion de sprints et de
> tâches.

#### Critères d’acceptation

Le système demande les champs suivants: id, nom, description.

On peut récupérer tous les attributs de projet et les modifier.

Il permet d’ajouter la liste de Sprint.

### Créer et implémenter ProjetImpl.java

#### Description:

Permettre de créer une liste de projet afin de gérer les projets.

> En tant qu'utilisateur, je veux pouvoir gérer une liste de projets pour les organiser.

#### Critères d’acceptation

Le système demande les champs suivants: une liste de projets.

Un projet peut être ajouté à la liste de projets.

Un projet peut être récupéré via getProjet(id).

Les projets peuvent être récupérés via getProjets().

### Créer et implémenter Sprint.java

#### Description:

Permettre de créer un objet Sprint afin de gérer les tâches

> En tant qu'utilisateur, je veux pouvoir créer un sprint et lui associer une liste de tâches.

#### Critères d’acceptation

Le système demande les champs suivants : id, numero, objectif, LocalDate debut, LocalDate fin

Il récupère tous les attributs au-dessus et modifie les informations de ces champs.

Il permet d’ajouter une liste de tâche.

### Créer et implémenter SprintImpl.java

#### Description:

Permettre d’ajouter une liste de sprint à un projet afin de gérer les sprints,

> En tant qu'utilisateur, je veux pouvoir ajouter et récupérer des sprints pour un projet.

#### Critères d’acceptation

Le système demande les champs suivants: ProjetImpl.

Un sprint peut être ajouté à la liste de sprint via ajouterSprint(projetId, Sprint s)

Un sprint peut être récupéré via getSprint(projetId, sprintId)

Les sprints peuvent être récupéré via getSprintsParProjet(projetId)

### Créer et implémenter Tache.java

#### Description:

Permettre de créer un objet Tâche afin d’assigner à l’utilisateur.

> En tant qu'utilisateur, je veux pouvoir créer une tâche pouvoir et l'assigner à un utilisateur.

#### Critères d’acceptation

Le système demande les champs suivants : id, titre, description, statut, assigneA);

On peut récupérer tous les attributs au-dessus et les modifier;

Il permet d’assigner les tâches aux utilisateurs;

### Créer et implémenter TacheImpl.java

#### Description:

Permettre d’ajouter une liste de tâches à un sprint, afin de gérer les taches.

> En tant qu'utilisateur, je veux pouvoir ajouter, récupérer, lister, assigner, changer le statut et supprimer des
> tâches dans un sprint d'un projet.

#### Critères d’acceptation

Le système demande les champs suivants: SprintImpl

Une tâche peut être ajoutée à la liste de tâche via ajouterTache(projetId, sprintId, Tache t);

Une tâche peut être récupérée via getTache(projetId, sprintId, tacheId);

Les tâches peuvent être récupérée via getTachesParSprint(projetId, sprintId);

Une tâche peut être assignée via void assignerTache(projetId, sprintId, tacheId, utilisateur);

Le statut d’une tâche peut être changé via changerStatut(projetId, sprintId, tacheId, nouveauStatut);

On peut supprimer une tâche via supprimerTache(projetId, sprintId, tacheId);

### Créer et implémenter la classe Utilisateur.java

#### Description:

Permettre de créer un objet Utilisateur afin d’accéder les tâches.

> En tant qu'utilisateur, je veux pouvoir créer et modifier un utilisateur pour lui attribuer des tâches.

#### Critères d’acceptation

Le système demande les champs suivants : (nom, rôle).

On peut récupérer tous les attributs au-dessus et les modifier.

### Créer et implémenter la classe UtilisateurImpl.java

#### Description:

Permettre d’ajouter un utilisateur dans la liste d'utilisateurs, afin de gérer les utilisateurs.

> En tant qu'utilisateur, je veux pouvoir gérer la liste des utilisateurs.

#### Critères d’acceptation

Le système demande les champs suivants: une liste de utilisateurs.

Un utilisateur peut être ajouté à la liste d’utilisateur via void ajouterUtilisateur(Utilisateur u);

Un utilisateur peut être récupéré via Utilisateur getUtilisateur(String nom);

Les utilisateurs peuvent être récupérés via getUtilisateurs();

### Créer le main.java

#### Description:

Afficher tous les noms des fonctionnalités suivantes afin que l’utilisateur puisse choisir et accéder aux fonctions
correspondantes :

Ajouter un projet

Afficher la liste des projets

Ajouter un sprint à un projet

Afficher les sprints dʼun projet

Ajouter une tâche à un sprint

Afficher les tâches dʼun sprint

Assigner une tâche à un utilisateur

Modifier le statut dʼune tâche

Supprimer une tâche

Quitter lʼapplication

> En tant qu'utilisateur, je veux un menu principal listant clairement toutes les fonctionnalités afin de choisir
> et exécuter les actions.

#### Critères d’acceptation

Un utilisateur peut accéder toutes les fonctions correspondant au-dessus via contrôler et afficher les résultats.



**Document mis à jour le 9 nov 2025  
**Version** : 2.0
