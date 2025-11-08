# Test et couverture de code

## Stratégie de test
Test statique (checkstyle): identifier les problèmes reliés au style du code
Tests unitaires: vérifier la fonctionnalité de SUT.
Tests violation: Vérifier la gestion des exceptions et entrées invalides

## Structure
src/test/java/ca/uqam/sprindo/
├── controller # Tests des classes de controller
├── model  # Tests des modèles
├── service    # Tests des classes implémentions
├── util   # Tests des utilitaires
└── view   # Tests des vues

#### Exigences pour les outils de test :
- JDK 24+;
- Maven 3.9.11 ou plus;
- IntelliJ IDEA;
- Plugin :
    - Junit 4.13.2;
    - JaCoCo 0.8.12;
    - MojoHaus 3.1.0 ;
    - Maven Checkstyle 3.3.0 (profil Google);
    - `Maven-site-plugin` 3.13.0.

## Objectifs de couverture
Selon l'énoncé, les 5 classes demandées pour les tests sont  `ProjetImpl.java`, `SprintImpl.java`, `TacheImpl.java`,`UtilisateurImpl.java`, `StatSprint.java`
Des tests supplémentaires ont été déployés pour les modèles.
La couverture de code vise 70 % pour les classes ci-nommées.

## Résultats de couverture de code (rapport + interprétation)
#### Résultats de couverture

| Package | Instructions couvertes | Branches couvertes | Lignes couvertes | Méthodes couvertes | Classes couvertes |
|---------|-----------------------|------------------|-----------------|------------------|-----------------|
| Total | 804 / 1,719 (53%) | 65 / 216 (69%) | 455 / 683 | 113 / 152 | 12 / 23 |
| ca.uqam.sprindo.controller | 0 / 364 (0%) | 0 / 4 (0%) | 94 / 188 | 12 / 24 | 1 / 2 |
| ca.uqam.sprindo.view | 1 / 173 (1%) | 0 / 12 (0%) | 52 / 105 | 14 / 29 | 7 / 15 |
| ca.uqam.sprindo | 0 / 97 (0%) | 0 / 16 (0%) | 43 / 86 | 3 / 6 | 1 / 2 |
| ca.uqam.sprindo.service | 94,496 / ? (84%) | 13,123 / ? (90%) | 138 / 162 | 26 / 28 | 5 / 5 |
| ca.uqam.sprindo.util | 0 / 64 (0%) | 0 / 4 (0%) | 20 / 40 | 6 / 12 | 2 / 4 |
| ca.uqam.sprindo.model | 6,370 / ? (98%) | 1,628 / ? (63%) | 94 / 110 | 44 / 44 | 4 / 4 |
| ca.uqam.sprindo.contexte | 46 / ? (93%) | n/a | 12 / 18 | 6 / 7 | 1 / 1 |
| ca.uqam.sprindo.exceptions | 0 / ? (0%) | n/a | 1 / 2 | 1 / 2 | 1 / 2 |

#### interprétation
Les packages service et model sont largement testés, ce qui est conforme à l'énoncé.
La couverture des tests JUnit est ≥ 5 classes.
Les classes ciblées ont été les classes qui manipulent les données (méthodes très importantes pour l'intégrité des données), ce qui rend notre programme plus robuste et constant au fil des itérations. Beaucoup moins de temps sera perdu à la maintenance à long terme. 


## Tests dédiés aux statistiques
Les tests unitaires de la classe `StatSprint` ont été réalisés uniquement sur les méthodes de calcul, car elles contiennent la logique à vérifier.  
La méthode `statParProjetEtParSprint()`, qui gère les interactions avec l’utilisateur (lecture clavier et affichage console), n’a pas été testée. Ce type de méthode dépend directement des entrées/sorties et nécessite des outils comme Mockito ou des tests d’intégration, qui ne sont pas encore abordés dans le cadre du TP.

Les tests portent donc sur les méthodes suivantes :
- `calculNbSprint(…)` : calcule le nombre de sprints par projet.
- `calculNbUtilisateur(…)` : compte les utilisateurs distincts.
- `calculNbTacheParSprint(…)` : détermine le nombre de tâches d’un sprint.
- `calculNbDevActifParSprint(…)` : identifie le nombre de développeurs actifs par sprint.

Comme pour l'exécution de notre application, chaque test a besoin d'un contexte simulé (`ContexteApplication`) dans lequel des projets, sprints, tâches et utilisateurs sont créés manuellement avant chaque test. Des tests vérifient les valeurs attendues et d'autres tests valides les erreurs reliées aux exceptions (`NullPointerException`, `IllegalArgumentException`).


## Lien vers la documentation JaCoCo
http://localhost:63342/sprindo/sprindo%20(1)/target/site/jacoco/index.html?_ijt=et07j92pelarmgl561je622gmh&_ij_reload=RELOAD_ON_SAVE