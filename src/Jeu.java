import java.util.ArrayList;

public class Jeu {

    private Joueur joueur;
    private Plateau plateau;

    public Joueur getJoueur() {
        return joueur;
    }

    public Plateau getPlateau() {
        return plateau;
    }

    /**
     * Initialisation du jeu.
     * Création du plateau et d'un joueur.
     */
    public void initJeu(int nLig, int nCol, String pseudo) {
        joueur = new Joueur(null, (int) (8 * Math.random()) + 2, pseudo); // salle initiale null, assignée plus tard
        plateau = new Plateau(nLig, nCol, this); // taille du plateau
    }

    /**
     * Gère les tours de jeu.
     * Fait jouer le joueur et les adversaires tant que le joueur n'est pas
     * neutralisé et n'a pas choisi d'arrêter le jeu
     */
    public void joue() {
        //booleen fait pour arreter le joueur
        boolean partie = true;
        //biucle tant que  le joueur n'a pas perdu ou decidé d'arrété las partie
        while (!joueur.getReserve().estVide() && partie) {

            System.out.println(plateau.toString());//Affichage plateau
            System.out.println("Énergie de " + this.joueur.getPseudo() + " : " + joueur.getReserve().getContenu()); //affichage energie joueur
            System.out.println("Force de " + joueur.getPseudo() + " : " + joueur.getForce());//affichage force joueur
            System.out.println("Collecteur : " + joueur.getScore()); // affichage de la quantité d'énergie du collecteur

            // 2. Vérifie si tous les adversaires sont éliminés
            ArrayList<Adversaire> adversaires = getTousAdversaires(); // compte le nombre d'adversaire par tour
            if (adversaires.isEmpty()) {
                System.out.println(
                        "Félicitations ! Tous les adversaires ont été vaincus !\nScore : " + joueur.getScore());
                break; //Arrête le jeu lorsque tout les adversaire sont mort
            }

            // 3. Tour du joueur
            joueur.avance(); //fait avancer le joueur 1 fois 

            //meme affcihage que ligne 36 à 39
            System.out.println(plateau.toString());
            System.out.println("Énergie de " + this.joueur.getPseudo() + " : " + joueur.getReserve().getContenu());
            System.out.println("Force de " + joueur.getPseudo() + " : " + joueur.getForce());
            System.out.println("Collecteur : " + joueur.getScore());

            joueur.avance(); //refait avanacer le joueur

            // 4. Tour des adversaires
            System.out.println("Les adversaires avancent..");
            for (Adversaire a : adversaires) { // pour tout les adversaire en gros
                a.avance();  // methode pour avancer les adversaire
            }

            // 5. Fin de tour
            System.out.println("Continuer à jouer ? (o/n)");
            String reponse = Lire.S();
            switch(reponse){
                case "o" :{break;}
                case "n" : {partie = false; break;} // arrête la partie car change condition du while l 34
                default : {System.out.println("Mauvaise séléction, la partie continuie par défaut"); break;}
            }
        }

        if (joueur.getReserve().estVide()) { //verifie que le joueur n'est pas mort
            System.out.println("Le joueur a été neutralisé !");
        } else if (!partie) { //annonce que la partie va être terminé.
            System.out.println("Partie arrêtée par le joueur.");
        }
    }

    /**
     * Crée une instance de jeu.
     * Cela crée un joueur, un plateau rempli de bidons et d'adversaires, et lance
     * le jeu (méthode joue())
     * 
     * @param nbLig
     * @param nbCol
     */
    public Jeu(int nbLig, int nbCol, String pseudo) {
        initJeu(nbLig, nbCol, pseudo); //créée le jeu (plateau et joueur)
        joue(); //lance une partie
    }

    /**
     * 
     * 
     * @return une array list qui contient le nombre d'aversaire sur le plateau  
     */
    private ArrayList<Adversaire> getTousAdversaires() {
        ArrayList<Adversaire> adversaires = new ArrayList<>();
        for (int i = 0; i < plateau.getNbLig() + 2; i++) {
            for (int j = 0; j < plateau.getNbCol() + 2; j++) {
                Salle s = plateau.getSalle(i, j); //prend la salle de coordonnée i, j du plateau
                if (s instanceof SalleDedans) { // verifie que cette salle est une SalleDedans avec instanceof
                    Personnage p = ((SalleDedans) s).getPersonnage(); //recupere le personnage de cette salle
                    if (p instanceof Adversaire) { // on verifie que c'est bien uin adversaire 
                        adversaires.add((Adversaire) p); // si tout est bon , on l'ajoute dans l'arraylist
                    }
                }
            }
        }
        return adversaires;
    }
    //juste une methode poue ne pas avoir d'érreur de non utilisation dans le jeu donc que sa présence ne change rien reelement c'est pour faire jolie
    public void close() {
        return;
    }
}
