# Build Maven

## Outil de build 
L'outil de construction est Maven, qui permet:
- Gérer les dépendances via pom.xml;
- Ajouter les plugins;
- Structurer le projet.

#### Exigences pour le projet :
- JDK 24+;
- Maven 3.9.11 ou plus;
- IntelliJ IDEA;
- Plugin : 
  - Junit 4.13.2;
  - JaCoCo 0.8.12;
  - MojoHaus 3.1.0 ;
  - Maven Checkstyle 3.3.0 (profil Google);
  - `Maven-site-plugin` 3.13.0.

## Structure du projet
Voici la structure basée sur Maven:
```
.
├── config
│     └── checkstyle
│         └── google_checks.xml
├── doc
│     ├── Build.md
│     ├── DoD.md
│     ├── DoR.md
│     ├── Equipe.md
│     ├── Rapport.md
│     ├── Style.md
│     └── Test.md
├── pom.xml
├── README.md
├── src
     ├── main
     │     └── java
     │         └── ca
     │             └── uqam
     │                 └── sprindo
     │                     ├── contexte
     │                     │     └── ContexteApplication.java
     │                     ├── controller
     │                     │     └── SprindoController.java
     │                     ├── exceptions
     │                     │     └── ProjetExceptions.java
     │                     ├── Main.java
     │                     ├── model
     │                     │     ├── Projet.java
     │                     │     ├── Sprint.java
     │                     │     ├── Tache.java
     │                     │     └── Utilisateur.java
     │                     ├── service
     │                     │     ├── ProjetImpl.java
     │                     │     ├── SprintImpl.java
     │                     │     ├── StatSprint.java
     │                     │     ├── TacheImpl.java
     │                     │     └── UtilisateurImpl.java
     │                     ├── util
     │                     │     ├── DateUtils.java
     │                     │     └── SaisieUtils.java
     │                     └── view
     │                         ├── Message.java
     │                         └── SprindoVue.java
     └── test
         └── java
             └── ca
                 └── uqam
                     └── sprindo
                         ├── controller
                         │     └── SprindoControllerTest.java
                         ├── model
                         │     ├── ProjetTest.java
                         │     ├── SprintTest.java
                         │     ├── TacheTest.java
                         │     └── UtilisateurTest.java
                         ├── service
                         │     ├── ProjetImplTest.java
                         │     ├── SprintImplTest.java
                         │     ├── StatSprintTest.java
                         │     ├── TacheImplTest.java
                         │     └── UtilisateurImplTest.java
                         ├── util
                         │     ├── DateUtilsTest.java
                         │     └── SasiseUtilsTest.java
                         └── view
                             └── SprindoVueTest.java

```


## Instructions 
#### Compilation
1. `mvn clean compile`   #Compilation
2. `mvn test `           #Execution les tests unitaires
3. `mvn clean package`   #Archive JAR
4. `mvn clean compile exec:exec `    #lancer l'application
5. `mvn checkstyle:check` #test statique
6. `mvn jacoco:report`   #creer le raport de couverture
7. `mvn clean install`   #compilation, fais automatiquement les tests unitaires et le Jacoco

#### Accès au module de statistiques
Chemin vers la classe java:
`src/main/java/ca/uqam/sprindo/service/StatSprint.java`

Pour exécuter le module de statistiques, il suffit d'exécuter la classe `Main.java` et de choisir l'option `10`, après l'insertion préalable de données. Voir un exemple d'éxécution dans les captures d'écran (rapport PDF).
