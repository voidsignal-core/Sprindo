Test et couverture de code

Stratégie de test:
Test Statique(checkstyle): identifier les problèmes du logiciel
Tests unitaires: vérifier la fonctionalité de SUT.
Vérifier la gestion des exceptions et entrées invalides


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


Tests dédiés aux statistiques:


Résultats de couverture de code (rapport + interprétation):


Lien vers la documentation JaCoCo