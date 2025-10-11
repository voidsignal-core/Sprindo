# Rapport - Sprint 1 pour G-PA-DI-D

## Courte introduction expliquant le contexte et les objectifs du sprint ;
    //TODO
    //TODO
    //TODO

## Section sur la gestion de projet (répartition des tâches, outils utilisés, organisation de l’équipe, défis rencontrés, etc.) ;
    //TODO
    //TODO
    //TODO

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
Contient les classes qui vont interagir avec l'utilisateur. La classe SprindoVue va transmettre les requêtes de modification au contrôleur.

## Résumé des fonctionnalités implémentées ;
    //TODO
    //TODO
    //TODO

## Captures d’écran représentatives du bon fonctionnement de l’application
Voici le résultat des fonctionnalités en capture d'écran (visible sur la version PDF du rapport uniquement)


