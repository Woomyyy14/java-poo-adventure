cat <<'EOF' > README.md
# Jeu d'aventure en Java (POO)

Projet universitaire réalisé en binôme en Licence Informatique (UE INFO2A, 2025).

## Présentation
Application Java en ligne de commande mettant en œuvre les principes de la programmation orientée objet (encapsulation, héritage, modélisation par classes) autour d'un plateau composé de salles, de personnages et d'éléments de gestion de ressources.

## Architecture des classes (`src/`)
* **Moteur et plateau** : `Main.java`, `Jeu.java`, `Plateau.java`, `Direction.java`, `Lire.java`
* **Personnages** : `Personnage.java`, `Joueur.java`, `Adversaire.java`
* **Environnement** : `Salle.java`, `SalleDedans.java`, `SalleBidon.java`, `Bordure.java`
* **Ressources et inventaire** : `Collecteur.java`, `Reservoir.java`, `ReserveLimitee.java`, `Bidon.java`

## Compilation et exécution
```bash
# Compilation
javac src/*.java

# Exécution
java -cp src Main
