Test et couverture de code

Stratégie de test:
Test Statique(checkstyle): identifier les problèmes du logiciel
Tests unitaires: vérifier la fonctionalité de SUT.
Tests violation: Vérifier la gestion des exceptions et entrées invalides


Structure:
src/test/java/ca/uqam/sprindo/
├── controller     # Tests des classes de controller
├── model          # Tests des modèles
├── service        # Tests des classes implimentions
├── util           # Tests des utilitaires
└── view           # Tests des vue


Exigences aux outils :
JUnit 4.13.2
JaCoCo Maven Plugin
Checkstyle (profil Google)
IntelliJ IDEA


Objectifs de couverture:
couverture de code >= 85 % selon l'énoncé

Résultats de couverture de code (rapport + interprétation):
## Résultats de couverture

| Package | Instructions couvertes | Branches couvertes | Lignes couvertes | Méthodes couvertes | Classes couvertes |
|---------|-----------------------|------------------|-----------------|------------------|-----------------|
| **Total** | 804 / 1,719 (53%) | 65 / 216 (69%) | 455 / 683 | 113 / 152 | 12 / 23 |
| ca.uqam.sprindo.controller | 0 / 364 (0%) | 0 / 4 (0%) | 94 / 188 | 12 / 24 | 1 / 2 |
| ca.uqam.sprindo.view | 1 / 173 (1%) | 0 / 12 (0%) | 52 / 105 | 14 / 29 | 7 / 15 |
| ca.uqam.sprindo | 0 / 97 (0%) | 0 / 16 (0%) | 43 / 86 | 3 / 6 | 1 / 2 |
| ca.uqam.sprindo.service | 94,496 / ? (84%) | 13,123 / ? (90%) | 138 / 162 | 26 / 28 | 5 / 5 |
| ca.uqam.sprindo.util | 0 / 64 (0%) | 0 / 4 (0%) | 20 / 40 | 6 / 12 | 2 / 4 |
| ca.uqam.sprindo.model | 6,370 / ? (98%) | 1,628 / ? (63%) | 94 / 110 | 44 / 44 | 4 / 4 |
| ca.uqam.sprindo.contexte | 46 / ? (93%) | n/a | 12 / 18 | 6 / 7 | 1 / 1 |
| ca.uqam.sprindo.exceptions | 0 / ? (0%) | n/a | 1 / 2 | 1 / 2 | 1 / 2 |

## interprétation
Les packages service et model sont largement testés selon l'énoncé.
La couverture des tests JUnit ≥ 4 classes.


Tests dédiés aux statistiques:

Lien vers la documentation JaCoCo:
http://localhost:63342/sprindo/sprindo%20(1)/target/site/jacoco/index.html?_ijt=et07j92pelarmgl561je622gmh&_ij_reload=RELOAD_ON_SAVE