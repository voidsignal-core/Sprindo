# Définition de Prêt (Definition of Ready - DoR)

*********** Créer la classe Projet.java ***********

Description:

Permettre de créer un nouveau projet afin de démarrer la gestion de sprints et de tâches

Critères d’acceptation :

Le système demande les champs suivants: id, nom, description.

On peut récupérer tous les attributs de projet et les modifier.

Il permet d’ajouter la liste de Sprint.



*********** Crée et implémenter ProjetImpl.java ***********

Description:

Permettre de créer une liste de projet afin de gérer les projets.

Critères d’acceptation :

Le système demande les champs suivants: une liste de projets.

Un projet peut être ajouter à la liste de projets.

Un projet peut être récupéré via getProjet(id).

Les projets peuvent être récupéré via getProjets().



*********** Créer et implémenter Sprint.java ***********

Sprint

Description:

Permettre de créer un objet Sprint afin de gérer les tâches

Critères d’acceptation

Le système demande les champs suivants : id, numero, objectif, LocalDate debut, LocalDate fin

Il récupère tous les attributs au-dessus et modifie les informations de ces champs.

Il permet d’ajouter une liste de tâche.


SprintImpl 

Description:

Permettre d’ajouter une liste de sprint à un projet afin de gérer les sprints,

Critères d’acceptation

Le système demande les champs suivants: ProjetImpl.

Un sprint peut être ajouter à la liste de sprint via ajouterSprint(projetId, Sprint s)

Un sprint peut être récupéré via getSprint(projetId, sprintId)

Les sprints peuvent être récupéré via getSprintsParProjet(projetId)



*********** Crée et implémenter TacheImpl.java ***********

Tâche

Description:

Permettre de créer un objet Tâche afin d’assigner à l’utilisateur.

Critères d’acceptation:

Le système demande les champs suivants : id, titre, description, statut, assigneA);

On peut récupérer tous les attributs au-dessus et les modifier;

Il permet d’assigner les tâches aux utilisateurs;
 

TâcheImpl 

Description:

Permettre d’ajouter une liste de tâches à un sprint, afin de gérer les taches. 

Critères d’acceptation:

Le système demande les champs suivants: SprintImpl

Une tâche peut être ajouter à la liste de tâche via ajouterTache(projetId, sprintId, Tache t);

Un tâche peut être récupéré via getTache(projetId, sprintId, tacheId);

Les tâches peuvent être récupéré via getTachesParSprint(projetId, sprintId);

Une tâche peut être assigner via void assignerTache(projetId, sprintId, tacheId, utilisateur);

Le statu d’une tâche peut être changer via changerStatut(projetId, sprintId, tacheId, nouveauStatut);

On peut supprimer une tâche via supprimerTache(projetId, sprintId, tacheId);



*********** Crée et implémenter la classe UtilisateurImpl.Java ***********

Utilisateur

Description:

Permettre de créer un objet Utilisateur afin d’accéder les tâches.

Critères d’acceptation:

Le système demande les champs suivants : (nom, role).

On peut récupérer tous les attributs au-dessus et les modifier.
 

UtilisateurImpl 

Description:

Permettre d’ajouter un l’utilisateur dans la list de utilisateurs, afin de gérer les utilisateurs.

Critères d’acceptation:

Le système demande les champs suivants: une liste de utilisateurs.

Un utilisateur peut être ajouter à la liste d’utilisateur via void ajouterUtilisateur(Utilisateur u);

Un utilisateur peut être récupéré via Utilisateur getUtilisateur(String nom);

Les utilisateurs peuvent être récupéré via getUtilisateurs();



*********** Implémenter la classe SprindoController.java ***********

Description:

Créer un contrôler associe avec tous les fonctionnalités de ProjetImpl, SprintImpl, TacheImpl et UtilisateurImpl 

afin d’ajouter les projets, les sprints, les tâches et les utilisateurs dans les listes correspondantes 

et protéger les données être changé illégalement. Tous les affichages via Vue.
 
Critères d’acceptation:

Le système demande les champs suivants: (contexte, vue);

Un utilisateur peut accéder toutes les fonctions suivantes :

Les projets sont ajoutés, modifiés et affichés via contrôler.

Les sprints sont ajoutés, modifiés et affichés via contrôler.

Les tâches sont ajoutées, modifiées, affichées, assignées et supprimées via contrôler.

Les utilisateurs sont ajoutés, modifiés et affichés via contrôler.



*********** Implémenter la classe SprindoVue.Java ***********

Description:

Créer une vue pour afficher les sollicitations afin de recevoir les paramètres nécessaires et modifier les données via contrôleur 

finalement afficher toutes les informations associent avec tous les fonctionnalités.
 
Critères d’acceptation :

Il affiche les sollicitations correspondantes.

Il affiche les résultats (si les données sont bien ajoutées ou modifiées, les données sont ajoutées et modifiées via contrôleur).

Il affiche la liste d’informations si l’utilisateur en demanderait.



*********** Créer le main.java ***********

Description:

Afficher tous les noms des fonctionnalités suivantes afin que l’utilisateurs puis choisir et accéder les fonctions correspondantes :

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
 
Critères d’acceptation :

Un utilisateur peut accéder toutes les fonctions correspondant au-dessus via contrôler et afficher les résultats.


## Vue d'ensemble

---
**Document mis à jour le 10 October, 2025  
**Version** : 1.0
