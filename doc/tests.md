# Sprint 3 - Test et couverture de code

## Stratégie de test
Pour assurer la qualité de notre code. On a mis en place une stratégie de tests complets incluant :
- Test unitaire
- Test d'intégration
- Test de mutation (PITest)
- Analyse statique du code : Checkstyle, PMD, SpotBug
- Rapport de couverture
  Pour le moindre échec à l'une ou l'autre de ces étapes, la construction échouera.

À chaque test et étape de vérification, un rapport est généré pour un suivi de la qualité.

## Résultat des tests

### Résultats statiques : objectif atteint
La qualité de notre code est suffisante, selon les rapports.
Les tests statiques nous montrent parfois des avertissements, mais ils tolérés par notre client (professeure). Nous avons éliminé les cas les plus problématiques.

### Couverture : objectif atteint
Après analyse du rapport JaCoCo et en appliquant les critères définis pour le Sprint 3, nous avons trouvé que l’objectif de 90 % de couverture des tests unitaires était déjà atteint au sprint 2. En ne considérant que les modules pertinents (model, contexte, service), la moyenne dépasse déjà 91 % de couverture, ce qui va au-delà de l’objectif fixé.
- model  98 %
- contexte  93 %
- service  84 %

À cela, nous avons ajouté 3 tests unitaires pour la classe `DateUtilsTest`
Pour les autres classes, conformément à la méthode retenue, seules les classes réellement testables en unitaire (logique métier) sont prises en compte dans le calcul de la couverture. Certaines catégories de classes ne peuvent pas être testées efficacement en tests unitaires classiques (Controllers, Views, Exception). Ceux-ci demandent des tests d'intégration.

### Résultats de mutation : objectif atteint
Le rapport de mutation montre une très grande assurance que les tests en place font leur travail.

## Plugin associés aux tests

### JaCoCo
#### Configuration pour la couverture de code
- Plugin Maven : `jacoco-maven-plugin`
- Commande CI : `mvn test`

#### Description
Ce plugin permet de savoir à quel point nos tests couvrent le code.

### Test unitaire
#### Configuration pour test unitaire
- Plugin Maven: `maven-surefire-plugin`
- Pattern des tests: `*Test.java`
- Exclusions: `*IT.java`
- Commande CI: `mvn test`

### Test d'intégration
#### Configuration pour test d'intégration
- Plugin Maven: `maven-failsafe-plugin`
- Pattern des tests: `*IT.java`
- Commande CI: `mvn verify` ou `mvn failsafe:integration-test failsafe:verify`

#### Description
L'objectif est de vérifier les fonctionnalités entre les fonctions ou les classes. Il faut s'assurer que le job `test ` se termine avec le plugin `failsafe`. Si les tests d'intégrations échouent, la construction s'arrête, et c'est une mesure de sécurité souhaitée. Selon l'exigence de la prof, le pourcentage combiné de test unitaire et de test d'intégration devrait atteindre au moins 80 %.

### Test de mutation (PITest)
#### Configuration pour test de mutation
- Plugin Maven: `org.pitest:pitest-maven`
- Commande CI: `mvn org.pitest:pitest-maven:mutationCoverage`

#### Description
L'objectif est de vérifier la qualité des tests et éviter les tests zombies. Le chemin vers le rapport sauvegardé est défini dans le `.yml`. Le rapport nous indique une force de test de 132/133, ce qui est très satisfaisant.


### Checkstyle
#### Configuration pour le checkstyle
- Plugin Maven: `maven-checkstyle-plugin`
- Commande CI :   `mvn checkstyle:check`
- Configuration: `config/checkstyle/google_checks.xml`

#### Description
Checkstyle garantit le respect des conventions de codage et un formatage uniforme, conformément aux exigences du sprint 2.

### PMD
#### Configuration pour le linting
- Plugin Maven: `maven-pmd-plugin`
- Commande CI : `mvn pmd:pmd`

#### Description
PMD permet l'analyse statique du code, assurer la précision de la syntaxe et les bonnes pratiques.

### SpotBug
#### Configuration pour la prévention d'erreur
- Plugin Maven: `spotbugs-maven-plugin`
<<<<<<< HEAD
- Commande CI : `mvn com.github.spotbugs:spotbugs-maven-plugin:spotbugs`
=======
- Commande CI : `mvn compile spotbugs:spotbugs`
>>>>>>> 49a4e59 (chore(docs): mise à jour des commandes)

#### Description
Ce plugin permet de trouver des violations ou des bogues potentiels dans le code.

