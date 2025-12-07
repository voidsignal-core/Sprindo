# SPRINT 3

Note : dans l'énoncé il y a contradiction. Ce fichier devrait se trouver à la racine du projet, mais selon l'arborescence il devrait être ailleurs. Nous l'avons laissé à la racine du projet.

## Lien GitLab de notre dépôt Sprindo

https://gitlab.info.uqam.ca/merilan.sebastien_kenny/sprindo/-/tree/master

## Lien du Trello
Puisque Jira n'est pas fonctionnel pour tous les membres (toléré dans l'énoncé)
https://trello.com/b/7OIspY63/sprindo
Voir `doc/capture_ecran_trello` au besoin

## Configuration GitLab CI/CD

#### Protection de la branche main

Aucun git push sur main n'est accepté. Il faudra procéder par requête de fusion.

#### Déclenchement automatique des pipelines

Il y a un déclenchement automatique du pipeline lors de deux événements :
- sur push (hors main);
- sur une requête de fusion sur main.

#### Variables CI/CD
Aucune variable n'a été attribuée au `.yml`. Nous avons opté pour plus de clarté lors du débogage, qui fut fort éprouvant.

## Le fonctionnement de notre pipeline `.gitlab-ci.yml`

### Rôle, jobs des stages et gestion des artefacts

#### analyse-statique
- Rôle : analyse de qualité du code avant compilation
- Jobs (parallèles) :
    - `analyse-statique-checkstyle` → création d'artefacts : rapports Checkstyle
    - `analyse-statique-pmd` → création d'artefacts : règles PMD
    - `analyse-statique-spotbugs` → création d'artefacts : rapports SpotBugs

#### compilation
- Rôle : Compile le code source du projet
- Jobs :
    - `compilation` → création d'artefacts : `target/classes/`

#### tests
- Rôle : Exécute les tests unitaires et d’intégration
- Jobs (parallèles) :
    - `unit-test` → création d'artefacts : Surefire + JaCoCo
    - `integration-test` (dépend de `compilation`) → création d'artefacts : rapport Failsafe

#### mutation
- Rôle : Réalise les tests de mutation
- Jobs :
    - `mutation-test` (dépend de `compilation`) → création d'artefacts : rapport PIT

#### construction
- Rôle : Assemble le projet et construit le JAR
- Jobs :
    - `construction` → construction du JAR + création du dossier `public/`

#### rapports
- Rôle : génération et copie des rapports vers `public/` :
    - rapports unitaires
    - rapports d'intégration
    - couverture JaCoCo
    - mutation PIT
    - Checkstyle
    - SpotBugs
    - PMD
- Jobs :
    - `rapports-tests-unitaires`   → déplacement de l'artefact vers `public/`
    - `rapports-couverture` → déplacement de l'artefact vers `public/`
    - `rapports-tests-mutation` → déplacement de l'artefact vers `public/`
    - `rapports-integration-test` → déplacement de l'artefact vers `public/`
    - `rapports-checkstyle` → déplacement de l'artefact vers `public/`
    - `rapports-spotbug` → déplacement de l'artefact vers `public/`
    - `rapports-pmd` → déplacement de l'artefact vers `public/`
    - `documentation` → création d'artefacts : JavaDoc, vers `public/`


#### deploy
- Rôle : Publie la documentation générée et envoie le contenu via GitLab Pages
- Jobs :
    - `pages` → publication GitLab Pages à partir de `public/`


### Parallélisme

- Les jobs d’un même stage s’exécutent en parallèle :
    - Tous les jobs `analyse-statique`
    - Tous les jobs `rapports`


## Les plugins Maven utilisés dans notre fichier `pom.xml`

### Note importante

**Conformément à notre enseignante, nous avons toléré les avertissements**
`<failOnWarnings>false</failOnWarnings>` et `<failOnViolation>false</failOnViolation>`.
L'objectif et les récits utilisateur étant d'établir un CI/CD fonctionnel, il n'est pas nécessaire pour le moment d'avoir des performances pour tous les plugins qui ont été mis en place.


#### PITEST

Ce plugin est utile pour concevoir des tests de mutations et les rapports expliquant quels sont
les tests couvrent mal le code.

--> Cycle de vie Maven: test

--> Stage CI/CD GitLab: mutation

#### SUREFIRE

Ce plugin est utile pour exécuter les tests unitaires.
Comme demandé dans l'énoncé, nous excluons les classes de test `*IT.java` pour que les tests
d'intégration (Voir FAILSAFE) ne s'exécutent distinctement.

--> Cycle de vie Maven: test

--> Stage CI/CD GitLab: tests

#### SHADE

Ce plugin est utile pour créer un fichier JAR avec toutes les dépendances incluses.

--> Cycle de vie Maven: package

--> Stage CI/CD GitLab: construction

#### JAVADOC

Ce plugin est utile pour générer automatiquement une documentation à partir des commentaires du
code.


--> Cycle de vie Maven: package

--> Stage CI/CD GitLab: rapports

#### PMD

Ce plugin est utile pour analyser le code et signaler les mauvaises pratiques ou erreurs
potentielles.

--> Cycle de vie Maven: verify

--> Stage CI/CD GitLab: analyse-statique

#### SPOTBUG

Ce plugin est utile pour inspecter le code compilé pour détecter des bogues potentiels cachés.

--> Cycle de vie Maven: verify

--> Stage CI/CD GitLab: analyse-statique

#### FAILSAFE

Ce plugin est utile pour exécuter les tests d'intégration et créer le rapport qui s'en suit.
N.B. Dans la configuration, Failsafe utilise deux goals parce qu’il a besoin de deux étapes : lancer
les tests d’intégration, puis vérifier le résultat pour faire échouer ou non la construction.

--> Cycle de vie Maven: test et verify

--> Stage CI/CD GitLab: tests

#### JACOCO

Ce plugin est utile pour mesurer le rapport de couverture

--> Cycle de vie Maven: verify

--> Stage CI/CD GitLab: tests

#### CHECKSTYLE

Ce plugin est utile pour vérifier que le code respecte un style propre et uniforme.

--> Cycle de vie Maven: verify

--> Stage CI/CD GitLab: analyse-statique

#### Plugin Maven Compiler

Ce plugin est utile pour compiler le code Java (et force l'utilisation de Java 24).

--> Cycle de vie Maven: compile

--> Stage CI/CD GitLab: compilation

#### Plugin Exec Maven

Ce plugin est utile pour lancer des programmes Java ou des scripts directement depuis Maven.

## Le lien GitLab Pages vers la JavaDoc générée de notre projet

https://sprindo-ea84dc.pages.info.uqam.ca/