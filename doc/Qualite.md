# Qualité du code 

## outils dʼanalyse statique
Plugin: Maven Checkstyle
Checkstyle(profil Google)
IntelliJ IDEA

## Configuration de Checkstyle
1) Chemin de fichier de configuration dans le projet:
   config/checkstyle/google_checks.xml
2) Intégration Maven
   Dans le fichier pom.xml, ajoute le plugin:
   <plugin>
   <groupId>org.apache.maven.plugins</groupId>
   <artifactId>maven-checkstyle-plugin</artifactId>
   <version>3.3.0</version>
   <executions>
   <execution>
   <id>validate</id>
   <phase>validate</phase>
   <goals>
   <goal>check</goal>
   </goals>
   </execution>
   </executions>
   <configuration>
   <configLocation>config/checkstyle/google_checks.xml</configLocation>
   <encoding>UTF-8</encoding>
   <consoleOutput>true</consoleOutput>
   <failsOnError>true</failsOnError>
   </configuration>
   </plugin>
3) Configuration IDE
   - setting-Tool-checkstyle, ajoute le fichier configuration
   - setting-Editor-code Style-Java-checkstyle configuration

## Détail de lʼintégration de Checkstyle
1) Commandes:
   mvn checkstyle:check         #varification
   mvn checkstyle:checkstyle    #Génerer le rapport html
   chemin de rapport HTML(target/site/checkstyle.html)
2) rapport généré:
   ![rapport généré](Image/Rapport_généré.png)
3) résolution des violations:
   Javadoc manquante:selon l'énoncé, cela n'est pas obligatoire pour ce projet.
   Noms de variables (AbbreviationAsWordInName): selon l'énoncé, il autorise cette violation.

## Captures dʼécran avant/après
violation de formatage
   ![Message_Avant](Image/Message_Avant.png)
   ![Message_Apres](Image/Message_Apres.png)
violation d'intentation
   ![ProjetImpl_Avant](Image/ProjetImpl_Avant.png)
   ![ProjetImpl_Apres](Image/ProjetImpl_Apres.png)
violation de nomer des variable
   ![SprindoController_Avant](Image/SprindoController_Avant.png)
   ![SprindoController_Apres](Image/SprindoController_Avant.png)

## Exemples de règles appliquées et corrections
1. utilise la combinaison de touches pour formater le code pour la violation de formatage et la violation d'intentation
2. utilise refactor pour renomer la violation de nomer des variable

## Lien vers la documentation Checkstyle(profil Google)
config/checkstyle/google_checks.xml

    
   