# Sprindo

Application console de gestion de projets agiles (Scrum) en Java, selon une architecture MVC.

> Projet universitaire réalisé en équipe dans le cadre du cours INF2050 (Outils et pratiques de développement logiciel), UQAM, automne 2025.

## Fonctionnalités

- Gestion des projets, sprints, tâches et utilisateurs
- Assignation de tâches et changement de statut
- Statistiques de sprint (nombre de tâches, développeurs actifs, etc.)
- Menu interactif en console

## Technologies

| Domaine | Outils |
|---|---|
| Langage / build | Java 21, Maven 3.9.16|
| Tests | JUnit 4, JaCoCo, PITest |
| Analyse statique | Checkstyle (profil Google), PMD, SpotBugs |
| CI/CD | GitLab CI/CD (pipeline exécuté sur GitLab UQAM) |
| Gestion de projet | JIRA, Scrum (DoR / DoD) |

## Lancer le projet

Prérequis : JDK 21, Maven 3.9.16

```bash
# Compiler
mvn clean compile

# Lancer l'application (menu interactif)
mvn clean compile exec:exec

# Tests unitaires
mvn test

# Tests unitaires + tests d'intégration
mvn verify

# Construire l'archive JAR
mvn clean package
```

Les statistiques de sprint sont accessibles via l'option `10` du menu, après avoir saisi des données.

## Structure du projet

```
sprindo/
├── config/checkstyle/        # Configuration Checkstyle (profil Google)
├── doc/                      # Documentation du projet
├── src/
│   ├── main/java/ca/uqam/sprindo/
│   │   ├── model/            # Entités
│   │   ├── service/          # Logique métier (classes Impl, statistiques)
│   │   ├── controller/       # Coordination vue / modèle
│   │   ├── view/             # Affichage console
│   │   ├── contexte/         # Contexte de l'application
│   │   ├── util/             # Utilitaires (dates, saisie)
│   │   ├── exceptions/
│   │   └── Main.java         # Menu interactif
│   └── test/                 # Tests unitaires et d'intégration
├── pom.xml
└── .gitlab-ci.yml
```

## Qualité du code

```bash
mvn checkstyle:check          # Checkstyle (profil Google)
mvn pmd:pmd                   # PMD
mvn compile spotbugs:spotbugs # SpotBugs
mvn jacoco:report             # Rapport de couverture
mvn org.pitest:pitest-maven:mutationCoverage  # Tests de mutation
```

## Qualité et tests

| Indicateur | Résultat |
|---|---|
| Couverture (JaCoCo), logique métier | ~91 % (model 98 %, contexte 93 %, service 84 %) |
| Contrôleurs, vues, exceptions | couverts par les tests d'intégration |
| Tests de mutation (PITest) | force de test 132/133 |
| Analyse statique | sans violation bloquante, avertissements mineurs restants |

## Intégration continue

Le pipeline GitLab CI exécutait : analyses statiques (Checkstyle, PMD, SpotBugs), compilation, tests unitaires et d'intégration, tests de mutation, rapports de couverture, JavaDoc et construction du JAR.
Le fichier `.gitlab-ci.yml` est conservé à titre de référence, car il ne s'exécute pas sur GitHub.

Détails : [doc/Rapport_SPrint3.md](doc/Rapport_SPrint3.md)

## Documentation

- [Intégration continue](doc/Rapport_SPrint3.md)
- [Stratégie de tests](doc/tests.md)
- [Build](doc/build.md)
- [Qualité du code](doc/qualite.md)
- [Style de code](doc/style.md)


## Contexte

Projet réalisé en équipe de 4 personnes. 