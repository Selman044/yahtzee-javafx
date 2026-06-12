# Yahtzee JavaFX

## Présentation

Ce projet est une application graphique développée en JavaFX dans le cadre d’un TP d’Interfaces Graphiques en L2 Informatique.

L’objectif était de réaliser une première application JavaFX complète autour du jeu Yahtzee en manipulant les composants graphiques, les événements, les images et l’organisation d’une interface.

## Fonctionnalités

* Affichage d’une fenêtre JavaFX nommée **Yahtzee**
* Affichage de cinq dés à l’aide d’images
* Bouton permettant de lancer les dés
* Possibilité de bloquer ou débloquer un dé en cliquant dessus
* Les dés bloqués conservent leur valeur lors des lancers suivants
* Comptage automatique du nombre de Yahtzee réalisés
* Bouton permettant de quitter l’application
* Icône personnalisée pour la fenêtre

## Technologies

* Java
* JavaFX
* IntelliJ IDEA
* Git
* GitHub

## Lancement

Le projet peut être lancé directement depuis IntelliJ IDEA avec JavaFX configuré.

Exécution du fichier JAR :

```bash
java --module-path chemin/vers/javafx/lib --add-modules javafx.controls,javafx.graphics -jar IGTP1_Yahtzee.jar
```

## Organisation du projet

```text
IGTP1_Yahtzee/
├── src/
├── ressources/
│   └── die_faces/
├── README.md
└── .gitignore
```

Le projet repose principalement sur une classe `Yahtzee` qui gère l’interface graphique, les lancers de dés, le blocage des dés et le comptage des Yahtzee.

## Remarques

Projet réalisé dans le cadre des travaux pratiques d’Interfaces Graphiques afin de découvrir JavaFX, la gestion d’événements, le chargement de ressources et l’organisation d’une application graphique en Java.
