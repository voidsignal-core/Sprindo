# Definition of Ready - DoR

## Créer la classe Projet.java

### Description:

Permettre de créer un nouveau projet afin de démarrer la gestion de sprints et de tâches

>En tant qu'utilisateur, je veux pouvoir créer et renseigner un projet pour démarrer la gestion de sprints et de tâches.

### Critères d’acceptation :

Le système demande les champs suivants: id, nom, description.

On peut récupérer tous les attributs de projet et les modifier.

Il permet d’ajouter la liste de Sprint.



## Créer et implémenter ProjetImpl.java

### Description:

Permettre de créer une liste de projet afin de gérer les projets.

>En tant qu'utilisateur, je veux pouvoir gérer une liste de projets pour les organiser.

### Critères d’acceptation :

Le système demande les champs suivants: une liste de projets.

Un projet peut être ajouté à la liste de projets.

Un projet peut être récupéré via getProjet(id).

Les projets peuvent être récupérés via getProjets().



##  Créer et implémenter Sprint.java 


### Description:

Permettre de créer un objet Sprint afin de gérer les tâches

>En tant qu'utilisateur, je veux pouvoir créer un sprint et lui associer une liste de tâches.

### Critères d’acceptation :

Le système demande les champs suivants : id, numero, objectif, LocalDate debut, LocalDate fin

Il récupère tous les attributs au-dessus et modifie les informations de ces champs.

Il permet d’ajouter une liste de tâche.


## Créer et implémenter SprintImpl.java

### Description:

Permettre d’ajouter une liste de sprint à un projet afin de gérer les sprints,

>En tant qu'utilisateur, je veux pouvoir ajouter et récupérer des sprints pour un projet.

### Critères d’acceptation :

Le système demande les champs suivants: ProjetImpl.

Un sprint peut être ajouté à la liste de sprint via ajouterSprint(projetId, Sprint s)

Un sprint peut être récupéré via getSprint(projetId, sprintId)

Les sprints peuvent être récupéré via getSprintsParProjet(projetId)



##  Créer et implémenter Tache.java 

### Description:

Permettre de créer un objet Tâche afin d’assigner à l’utilisateur.

>En tant qu'utilisateur, je veux pouvoir créer une tâche pouvoir et l'assigner à un utilisateur.

### Critères d’acceptation :

Le système demande les champs suivants : id, titre, description, statut, assigneA);

On peut récupérer tous les attributs au-dessus et les modifier;

Il permet d’assigner les tâches aux utilisateurs;


##  Créer et implémenter TacheImpl.java

### Description:

Permettre d’ajouter une liste de tâches à un sprint, afin de gérer les taches.

>En tant qu'utilisateur, je veux pouvoir ajouter, récupérer, lister, assigner, changer le statut et supprimer des 
tâches dans un sprint d'un projet.

### Critères d’acceptation :

Le système demande les champs suivants: SprintImpl

Une tâche peut être ajoutée à la liste de tâche via ajouterTache(projetId, sprintId, Tache t);

Une tâche peut être récupérée via getTache(projetId, sprintId, tacheId);

Les tâches peuvent être récupérée via getTachesParSprint(projetId, sprintId);

Une tâche peut être assignée via void assignerTache(projetId, sprintId, tacheId, utilisateur);

Le statut d’une tâche peut être changé via changerStatut(projetId, sprintId, tacheId, nouveauStatut);

On peut supprimer une tâche via supprimerTache(projetId, sprintId, tacheId);



##  Créer et implémenter la classe Utilisateur.java



### Description:

Permettre de créer un objet Utilisateur afin d’accéder les tâches.

>En tant qu'utilisateur, je veux pouvoir créer et modifier un utilisateur pour lui attribuer des tâches.

### Critères d’acceptation :

Le système demande les champs suivants : (nom, rôle).

On peut récupérer tous les attributs au-dessus et les modifier.


## Créer et implémenter la classe UtilisateurImpl.java

### Description:

Permettre d’ajouter un utilisateur dans la liste d'utilisateurs, afin de gérer les utilisateurs.

>En tant qu'utilisateur, je veux pouvoir gérer la liste des utilisateurs.

### Critères d’acceptation :

Le système demande les champs suivants: une liste de utilisateurs.

Un utilisateur peut être ajouté à la liste d’utilisateur via void ajouterUtilisateur(Utilisateur u);

Un utilisateur peut être récupéré via Utilisateur getUtilisateur(String nom);

Les utilisateurs peuvent être récupérés via getUtilisateurs();



##  Implémenter la classe SprindoController.java 

### Description:

Créer un contrôler associe avec tous les fonctionnalités de ProjetImpl, SprintImpl, TacheImpl et UtilisateurImpl 

afin d’ajouter les projets, les sprints, les tâches et les utilisateurs dans les listes correspondantes 

et protéger les données être changé illégalement. Tous les affichages via Vue.
 
>En tant qu'utilisateur, je veux un contrôleur qui paramètre les permissions des opérations sur 
les projets, sprints, tâches et utilisateurs (ajout, modification, affichage, assignation, suppression).

### Critères d’acceptation :

Le système demande les champs suivants: (contexte, vue);

Un utilisateur peut accéder toutes les fonctions suivantes :

Les projets sont ajoutés, modifiés et affichés via contrôler.

Les sprints sont ajoutés, modifiés et affichés via contrôler.

Les tâches sont ajoutées, modifiées, affichées, assignées et supprimées via contrôler.

Les utilisateurs sont ajoutés, modifiés et affichés via contrôler.



##  Implémenter la classe SprindoVue.java 

### Description:

Créer une vue pour afficher les sollicitations afin de recevoir les paramètres nécessaires et modifier les données via contrôleur 

Afficher toutes les informations associent avec tous les fonctionnalités.
 
>En tant qu'utilisateur, je veux une vue interactive qui sollicite l'utilisateur, affiche les résultats et les 
erreurs, le cas échéant.

### Critères d’acceptation :

Il affiche les sollicitations correspondantes.

Il affiche les résultats (si les données sont bien ajoutées ou modifiées, les données sont ajoutées et modifiées via contrôleur).

Il affiche la liste d’informations si l’utilisateur en demandait.



##  Créer le main.java 

### Description:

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
et exécuter les actions.

### Critères d’acceptation :

Un utilisateur peut accéder toutes les fonctions correspondant au-dessus via contrôler et afficher les résultats.



---
**Document mis à jour le 11 October, 2025  
**Version** : 1.0
