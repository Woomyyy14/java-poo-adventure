public class Main {
    public static void main(String[] args) {

        System.out.println(
                "Bonjour. \n\nBienvenu dans le jeu.\n\nSaurez-vous gagner seul contre tous?\nBonne chance cher joueur !\n");

        System.out.print("Entrez le nombre de lignes du plateau : ");
        int nbLig = Lire.i();

        System.out.print("Entrez le nombre de colonnes du plateau : ");
        int nbCol = Lire.i();

        System.out.println("Choisissez votre pseudo");
        String pseudo = Lire.S();

        Jeu jeu = new Jeu(nbLig, nbCol, pseudo);
        jeu.close(); // juste pour pas avoir d'érreur de non utilisation de classe comme expliquer dans la classe jeu
    }
}
