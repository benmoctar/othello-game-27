# OthelloGame_equipe_27

##  Description
Implémentation en Java du jeu Othello avec une architecture MVC et une interface graphique en JavaFX.

Fonctionnalités principales :
- Jouer une partie complète sur un plateau 8×8.
- Affichage du joueur courant et du score.
- Bouton "New Game" pour recommencer.
- Bouton "Show Move" pour mettre en évidence les coups valides en vert.
- Coup invalide : la case clignote en rouge.
- Fin de partie : une boîte de dialogue félicite le gagnant et affiche le score final.



## Prérequis

Avant de lancer le projet, assurez-vous d’avoir :
- "Java 17+" installé
- "JavaFX SDK" (version compatible avec votre Java)
- "JUnit 5" (pour les tests)
- Un outil de build comme "Maven" ou "Gradle"



## Structure du projet
- "othello.model" : logique du jeu (plateau, règles, validation, retournement des pièces).
- "othello.controller" : gestion des interactions utilisateur (clics, boutons).
- "othelloApplication" : lancement de l’application JavaFX.



## Lancer le projet

### Avec Maven
```bash
mvn clean install
mvn javafx:run

### Avec gradle

./gradlew build
./gradlew run

### Compilation et execution manuelle

javac --module-path /chemin/vers/javafx/lib --add-modules javafx.controls -d out $(find src -name "*.java")
java --module-path /chemin/vers/javafx/lib --add-modules javafx.controls fr.univ_amu.m1info.board_game_library.othello.OthelloApplication


## Lancer les tests

### Avec Maven

mvn test

### Avec gradle

./gradlew test
