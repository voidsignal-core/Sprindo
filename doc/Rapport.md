# Rapport - Sprint 2 pour G-PA-DI-D

## Courte introduction expliquant le contexte et les objectifs du sprint ;
La section suivante contient le rapport sur le sprint 2 du projet Sprindo. Dans ce sprint, nous avons intégré
plusieurs éléments importants pour un code en santé, mais n'avons pas beaucoup développé la fonctionnalité. Cependant,
tout ce qui sera ajouté à l'avenir sera de meilleure qualité à cause des ajouts que nous avons faits lors de ce sprint.
Notre objectif principal pour le sprint 2 a été d'améliorer la qualité du code présent et futur avec l'intégration
d'un outil de construction automatisée Maven, d'un outil de style Google Checkstyle et de tests unitaires JUnit venant de paire
avec l'outil de mesure du Code Coverage JaCoCo. Nous avons aussi utilisé GitLab plus rigoureusement, que ce soit par les
noms de commits suivant une norme de style ou l'utilisation de branches pour aider à la fluidité du partage de code.
Une dernière petite chose que nous avons ajoutée dans ce sprint est la fonctionnalité Statistiques, qui donne certaines
statistiques par projet donné et sprint donné.

## Captures d'écran des tests JUnit
Voici 4 captures d'écran couvrant la classe ProjetImplTest. Chacune des classes tests a été rédigée
de la même façon. C'est donc un résumé de ce dont les tests unitaires intégré ont l'air.
![TU_ProjetImpl1](Image/TU_ProjetImpl1.png)
![TU_ProjetImpl2](Image/TU_ProjetImpl2.png)
![TU_ProjetImpl3](Image/TU_ProjetImpl3.png)
![TU_ProjetImpl4](Image/TU_ProjetImpl4.png)

Voici les résultats des tests unitaires de cette classe, encore une fois, tous les résultats produits
par chaque classe test se ressemblent.
![ResultatsTestsProjetImpl](Image/ResultatsTestsProjetImpl.png)

Finalement, pour montrer le bon fonctionnement du programme, voici le résulat de la commande mvn test, qui effectue les
tests de toutes les classes Test d'un seul coup! Cette commande est aussi utile pour le Checkstyle, cela sera couvert 
dans une autres section.
![ResultatsCommandeMvnTest](Image/ResultatsCommandeMvnTest.png)

## Rapport de couverture de code
Voici le rapport de couverture ce code.
![RapportCouverture](Image/RapportCouverture.png)
On a couvert tout ce qui a été possible pour nous dans les délais de ce sprint, c'est-à-dire, principalement tout des 
classes model et service. Ce sont ces groupes de classes qui assurent que la fonctionnalité ne comporte pas d'erreur qui
pourrait affecter les utilisateurs, c'était donc notre priorité de commencer par ceux-ci. Nous n'avons qu'un code coverage
de 69%, car le reste des tests à effectuer est plus technique et nécessitent pour la plupart les mocks, concept pour 
lequel plusieurs membres de l'équipe ne sont pas du tout à l'aise actuellement. Il est très probable, voire certain, qu'on
augmente la couverture lors du sprint final du projet.

## Rapport Checkstyle
Voici un résumé de ce qui a été traité dans le document qualite.md.

### Résultats : 
Après les corrections, il nous reste 73 avertissements et 0 erreur.
La majorité de violations de ce projet sont qu'il manque la Javadoc.
Il y a aussi 1 violation de codage et 5 abréviations de nommage. Selon les restrictions
de ce sprint, ces sections ne sont pas à corriger.
![Rapport_genere](Rapport_genere.png

### Détails des corrections :
La majorité de violations pour le code de ce projet étaient le problème de formatage, notre équipe les ont corrigé avec 
la combinaison de touches pour formater le code afin de respecter le Checkstyle.
Il y a aussi une variable qui a violé la convention de nommage d’une variable, on a donc utilisé le fonction ‘refactor’ 
pour le changer son nom efficacement.

## Synthèse et preuves du module de statistiques
Voici un parcourt d'un utilisateur dans le main qui démontre que la fonctionnalité statistique fonctionne.
En bref, elle affiche le nombre de sprints et d'utilisateurs du projet choisi, puis l'utilisateur peut spécifier 
un sprint pour savoir combien d'utilisateurs et de tâches ce sprint contient.
![TestStat1](Image/TestStat1.png)
![TestStat2](Image/TestStat2.png)
![TestStat3](Image/TestStat3.png)
![TestStat4](Image/TestStat4.png)
![TestStat5](Image/TestStat5.png)
![TestStat6](Image/TestStat6.png)
![TestStat7](Image/TestStat7.png)
![TestStat8](Image/TestStat8.png)
![TestStat9](Image/TestStat9.png)
![TestStat10](Image/TestStat10.png)
Un point important qu'on peut remarquer dans cette dernière image est qu'un sprint ne peut n'avoir qu'un seul
utilisateur associé. Plus haut, on ajoute Jieying et Charles à la tâche 1 du sprint 1. Comme Charles est ajouté en deuxième, il écrase
Jieying et c'est pour cela que le programme indique que le sprint 1 n'a qu'un seul utilisateur associé. Si c'est la volonté
du client, nous changerons le programme de sorte qu'une tâche puisse être associée à plusieurs utilisateurs.

## Explication de l'intégration de Checkstyle, des tests unitaires, des statistiques de sprint et de la contribution de chaque membre
//TODO
## Procédure d'exécution de notre construction logicielle Maven

Cette section décrit les étapes nécessaires permettant la compilation, les tests, l'analyse et l'éxécution du projet
`Sprindo` à l'aide de `Maven`, conforme aux exigences demandé pour le sprint 2.

### 1. Compilation du projet

Le projet suis l'arborescence standard Maven :

```txt
sprindo/
├── pom.xml
├── src/
│   ├── main/java/ca/uqam/sprindo/...
│   └── test/java/ca/uqam/sprindo/...
└── doc/
```

Pour comiplier le projet :

```bash
mvn clean compile
```

### 2. Exécution des tests unitaires

Les tests sont écrits avec `JUnit` et placé dans `src/test/java`.

Pour les exécuter :

```bash
mvn test
```

Les résultats des tests seront affichés dans la console.

### 3. Analyse avec Checkstyle

Le plugin `Checkstyle` est intégré dans `pom.xml` avec le profil Google.

Pour lancer l'analyse, faite la commande suivante :

```bash
mvn checkstyle:checkstyle
```

Le rapport est généré dans `target/site/checkstyle.html`

### 4. Couverture de code avec JaCoCo

Le plugin jacoco-maven-plugin est configuré dans `pom.xml`.

Pour générer le rapport de couverture :

```bash
mvn jacoco:report
```

Le rapport HTML est disponible dans `target/site/jacoco/index.html`.

Il permet de visualiser les classes testées et les lignes couvertes.

### 5. Création du fichier JAR

Pour créer le fichier exécutable :
```bash
mvn package
```
Le fichier `.jar` est généré dans `target/`.

### 6. Exécution du menu interactif

Le point d'entré du programme st `Main.java`, qui propose un menu intéractif contentant les statistiques du sprint.

Pour exécuter le programme, faite la commande suivante :

```bash
mvn exec:exec
```

Si la commande ne fonctionne pas, il y a toujours l'option de configurer IntelliJ pour utiliser Maven à l'exécution selon les étapes suivantes :

1) Aller dans le dossier suivant des paramettre : `File → Settings → Build, Execution, Deployment → Build Tools → Maven → Runner`
2) Cocher le  bouton `Delegate IDE build/run actions to Maven`

#### Note au sujet du module statistique
Le menu permet d’accéder aux statistiques : nombre de sprints, utilisateurs, tâches, développeurs actifs, etc.

Les statistiques sont dynamiques et mises à jour après chaque modification.


## Répartition des tâches et gestion dans JIRA
Répartition des tâches et gestion dans JIRA

Il est à noter que pour la plupart des tâches, toutes les personnes de l'équipe ont mis l'épaule la roue. Les personnes
nommées ici et dans le Jira sont en fait les responsables de la tâche. Il n'est pas possible dans Jira d'assigner
plusieurs personnes pour la version gratuite. Les responsables des tâches ont réquisitionné la plupart du temps
l'attention de l'équipe pour résoudre les problèmes. Notons aussi qu'au début du projet, pour des raisons inexpliquées,
Jeiying (PO) et Renaud (SM) ont perdu accès à Jira, rendant impossible pour eux la gestion de leur tâche et la ventilation
de leur propre tâche en sous-tâche. Comme le Jira était à remettre, nous avons continué de l'utiliser, mais avec deux
personnes en moins, ce qui fait que le travail était un peu moins organisé. Mais tout compte fait, nous estimons que la
répartition des tâches effectuée était équitable.

La répartition des tâches dans JIRA s'est faite selon les forces de chacun.

#### Sébastien :
Implémentation et configuration de Maven, JUnit, CheckStyle et Jacoco, tests sur les modèles
#### Jieying :
Terminer l'implémentation des exceptions, responsable des tests unitaires et particulièrement tests de ProjetImpl, les markdowns
#### Renaud :
La plus grande partie du rapport, tests de SprintImpl, correction des CheckStyle
#### Charles :
Maintien du Jira +DoR/DoD, fonction statistique, test statistique et test TacheImpl et UtilisateurImpl

# Rapport - Sprint 1 pour G-PA-DI-D

## Courte introduction expliquant le contexte et les objectifs du sprint ;

Ce que vous vous apprêtez à lire est un rapport sur le sprint 1 du projet Sprindo. Ce que nous créons est une
application de gestion de projets agile développée en Java, fondée sur la méthodologie Scrum. Le développement de cette
application utilise lʼarchitecture MVC, qui sera présentée en détail plus bas, et se déroulera en trois sprints. Notre
objectif principal pour le sprint 1 a été de construire la structure de base de lʼapplication. On a mis en place les
classes principales, lʼarchitecture du projet selon le modèle MVC, et lʼaffichage des données via une
interface en ligne de commande, depuis la console.

## Section sur la gestion de projet (répartition des tâches, outils utilisés, organisation de l’équipe, défis rencontrés) ;

Pour ce qui est de la gestion de projet, nous avons réparti les tâches selon les forces de chacun. Charles et Sébastien
ont fait le cours de Programmation II, et se sont donc occupés des parties plus spécifiques à ce qui est appris pendant
ce cours. Renaud et Jieying ne l'ont pas encore complété, et ont donc fait un peu moins de code, mais d'autres tâches
importantes comme la rédaction des documents et l'organisation du Jira. S'ils ne connaissaient certains concepts,
comme les Arrays, ils demandaient de l'aide à Charles et Sébastien et parvenaient à suivre. Nous avons utilisé Jira
pour la répartition claire des tâches et la visibilité dans la répartition de celles-ci. Nous utilisions Gitlab pour
pouvoir se partager facilement le code et voir tout son historique. Au niveau de la communication, nous avons utilisé
un groupe Teams pour se contacter, ainsi que Discord en cas de besoin. Et finalement, nous avons utilisé Java dans l'IDE
IntelliJ (la version gratuite fournie par notre établissement) pour coder le programme qui donne vie à Sprindo. Nous
n'avons utilisé Maven durant le sprint 1, mais nous planifions probablement l'utiliser pendant un futur sprint. Pour ce
sprint, Charles a pris le rôle de SCRUM Master et Sébastien de Product Owner et Renaud et Jieying sont de simples
développeurs. Malgré leurs autres rôles, Charles et Sébastien ont tout de même codé avec le reste de l'équipe. Nous
avons fait 1 à 3 rencontres par semaine, les lundis, mercredis et/ou vendredis. Parfois, elles étaient par l'entremise
de
Teams, à cause de la grève, par exemple. Et d'autres, elles étaient en présentiel. Nous avons rencontré 2 principaux
défis, le premier a été de tout connecter ensemble, comme trois membres de l'équipe n'avaient jamais utilisé d'outils
comme Jira ou GitLab. Le deuxième défi est venu en codant, on a eu de la difficulté à comprendre comment lier les
tâches, sprints et projets en respectant les signatures convenues et en l'architecture MVC. Finalement l'un comme
l'autre a été réglé pour le mieux.

## Présentation technique (architecture MVC, classes, structures de données) ;

Pour les fichiers sources, nous nous sommes reposés sur une architecture MVC. Et puisque nous avons au moins 2 autres
sprints devant nous, nous avons ajouté à cette architecture quelques particularités
supplémentaires pour faciliter l'entretien et le développement du code.
Voici un bref aperçu du contenu du répertoire ./src, répertoire par répertoire :

### contexte/

Contient la classe ContexteApplication qui se charge de construire les objets nécessaires à l'exécution (objet
manipulé par le contrôleur).

### controller/

SprindoController (le contrôleur) gère les permissions de modification et d'accès aux classes du modèle.

### exceptions/

ProjetExceptions définit une exception à l'exécution. N.B. Son implémentation est très sommaire ne fait pas partie
des objectifs du sprint 1.

### model/

Contient les classes qui définissent les attributs des instances, ainsi que leurs méthodes minimales.

#### -> Projet.java

Définit le projet et contient, entre autres, une liste de Sprint.

#### -> Sprint.java

Définit un sprint et contient, entre autres, une liste de Tache.

#### -> Tache.java

Définit une tache et contient, entre autres, une seule personne assignée.

#### -> Utilisateur.java

Définit un utilisateur de Sprindo.

### service/

Contient les classes qui définissent les attributs des instances qui implémentent les modèles, ainsi que leurs
méthodes minimales.

### util/

SaisieUtils est une classe utilitaire contenant des méthodes statiques de saisie.

### view/

Contient les classes qui vont interagir avec l'utilisateur. La classe SprindoVue va transmettre les requêtes de
modification au contrôleur.

## Résumé des fonctionnalités implémentées ;

Notre programme permet à l'utilisateur de faire dix actions. Il peut :

#### Ajouter un projet:

Permet d'ajouter un nouveau projet, on peut lui donner un ID, un nom, une
description et il peut contenir des sprints.

#### Afficher la liste des projets:

Affiche la liste des projets et leurs informations.

#### Ajouter un sprint à un projet:

Ajoute un sprint dans un projet, il faut donner les informations du sprint
et l'ID du projet dans lequel on veut l'ajouter.

#### Afficher les sprints dʼun projet:

Affiche tous les sprints qu'un certain projet contient, utilise encore
l'ID du projet.

#### Ajouter une tâche à un sprint:

Ajoute une tâche dans un sprint lui-même dans un projet, il faut
connaître l'ID du projet et du sprint où il se situe.

#### Afficher les tâches dʼun sprint:

Affiche les tâches associées à un certain sprint.

#### Assigner une tâche à un utilisateur:

Associe une tâche un un utilisateur, il faut l'ID de la tâche, du sprint et
du projet pour pouvoir accéder à la tâche.

#### Modifier le statut dʼune tâche:

Modifie les caractéristiques d'une tâche, il faut l'ID de la tâche, du sprint et
du projet pour pouvoir accéder à la tâche.

#### Supprimer une tâche:

Supprime une tâche, il faut l'ID de la tâche, du sprint et
du projet pour pouvoir accéder à la tâche.

#### Quitter lʼapplication:

Permet sans surprise de quitter l'application, dans ce premier jet de notre projet,
quitter l'application fait tout perdre ce qui y a été fait. Ceci n'est absolument pas
fonctionnel pour être lancé maintenant, mais on va améliorer ce qu'on a fait lors du
prochain sprint. Le but de la manoeuvre est de vous montrer rapidement ce qu'on fait
pour avoir un retour de votre part et pouvoir adapter notre projet selon l'évolution
de vos besoins.

## Captures d’écran représentatives du bon fonctionnement de l’application

Voici le résultat des fonctionnalités en capture d'écran (visible sur la version PDF du rapport uniquement)




