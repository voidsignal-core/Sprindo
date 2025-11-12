# Qualité du code 

## Outils dʼanalyse statique
- Maven 3.9.11 ou plus;
- IntelliJ IDEA;
- Maven Checkstyle 3.3.0 (profil Google);
- `Maven-site-plugin` 3.13.0.


## Configuration de Checkstyle
1) Chemin de fichier de configuration dans le projet:
   config/checkstyle/google_checks.xml
2) Intégration Maven
   Dans le fichier pom.xml, ajoute le plugin:
```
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
   ```

3) Configuration IDE
   - Settings>Tool>Checkstyle, ajouter le fichier configuration
   - Settings>Editor>Code Style>Java>Scheme's configuration>Import Scheme>Checkstyle configuration, ajouter le fichier configuration

## Détail de lʼintégration de Checkstyle
#### Commandes
   - `mvn checkstyle:check`         #varification
   - `mvn checkstyle:checkstyle`    #Génerer le rapport html
   - Chemin de rapport HTML : `target/site/checkstyle.html`
#### Rapport généré
   ![rapport généré](Image/Rapport_genere.png)
#### Résolution des violations
Les violations ont été traitées, excepté sur ces points :
   - Javadoc manquante: selon l'énoncé, cela n'est pas obligatoire pour ce projet.
   - Noms de variables (AbbreviationAsWordInName): l'énoncé autorise cette violation.

## Captures dʼécran avant/après
### Violation de formatage
#### Avant:
   ![Message_Avant](Image/Message_Avant.png)
#### Après:
   ![Message_Apres](Image/Message_Apres.png)
### Violation d'intentation
#### Avant:
   ![ProjetImpl_Avant](Image/ProjetImpl_Avant.png)
#### Après:
   ![ProjetImpl_Apres](Image/ProjetImpl_Apres.png)
### Violation sur le nommage des variables
#### Avant:
   ![SprindoController_Avant](Image/SprindoController_Avant.png)
#### Après:
   ![SprindoController_Apres](Image/SprindoController_Apres.png)

## Exemples de règles appliquées et corrections
1. Utilisation de la combinaison de touches pour formater le code (combinaison variable selon l'OS) pour la violation de formatage et la violation d'intentation applique en effet le Checkstyle de Google (voir capture d'écran). Par exemple, l'indentation et les retours à la ligne ont été effectivement ajustés.
2. Utilisation de la fonction `Refactor` pour renommer les variables. Certains noms ont été corrigés. Par exemple, nous avons remplacé la première lettre de noms de variables qui étaient majuscules. Nous avons remplacé cela par l'équivalent en minuscule. Sinon, la plupart des avertissements ont été ignoré.
3. Pour le suivi de la qualité, nous avons consigné ailleurs que dans le `target` les rapports CheckStyle et JaCoco pour garder une trace dans le temps, `target` étant nettoyé à chaque `mvn clean`.

## Lien vers la documentation Checkstyle (profil Google)
`config/checkstyle/google_checks.xml`

    
   