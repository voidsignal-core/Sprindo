Build Maven

L’outil de build utiliser:
L'outil de construction est Maven qui permet:
•	Gérer les dépendances via pom.xml.
•	Ajouter les plugins.
•	Structurer le projet.

Exigences aux outils :
JDK 24+
Maven 3.9.11 ou plus
IntelliJ IDEA
Plugin Junit 4.13.2, JaCoCo, Maven Compiler, Checkstyle et maven-site-plugin

Structure du projet:
Sprindo
├── doc				#documentations
└── src
├ main
│   └ java
│       └ ca
│           └ uqam
│               └ sprindo
│                   ├ contexte	#context initialization
│                   ├ controller	#MVC Controller
│                   ├ exceptions	#exceptions
│                   ├ model		#MVC modèle
│                   ├ service	#classes des implémentations
│                   ├ util		#classe d’utilitaire
│                   └ view		#MVC vue
└ test
│   └ java
│       └ ca
│         └ uqam
│              └ sprindo
│                 ├ controller	#tests du controller
│                 ├ model		#tests des classes modèle
│                 ├ service    #tests des classes implémentations
│                 ├ util		#tests utilitaire
│                 └ view		#test de vue
└ pom.xml		#fichier Maven



Instructions de compilation et dʼexécution
mvn clean compile   #Compilation
mvn test            #Execution les tests unitaires
mvn clean package   #Archive JAR
mvn clean compile exec:java     #lancer l'application
mvn checkstyle:check #test statique
mvn jacoco:report   #creer le raport de couverture
mvn clean install   #compilation, fais automatiquement les test unitaire et le Jacoco

Accès au module de statistiques
src/main/java/ca/uqam/sprindo/statistiques/

Pour exécuter le module de statistiques seul:
mvn exec:java -Dexec.mainClass="ca.uqam.sprindo.statistiques.Statistiques"
