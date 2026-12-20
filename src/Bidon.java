public class Bidon extends ReserveLimitee {

    public Bidon() {
        super(); // initialise le bidon avec sa capacité max
    }

    /**
     * Ajustement du montant positif que l'on veut ajouter à un bidon.
     * Le montant est ajusté à 0 parce qu'on ne peut pas ajouter d'énergie à un
     * bidon.
     * Il est possible d'afficher aussi une erreur si cette méthode est lancée.
     * 
     * @param montant La quantité d'énergie à ajouter au bidon (Aucune quantité au
     *                dessus de 0 n'est valable)
     * @return La part du montant qu'il est possible d'ajouter au bidon (0)
     */
    @Override
    public int ajustementAjout(int montant) {
        if (montant > 0) {
            System.out.println("Erreur : Impossible d'ajouter de l'énergie dans un bidon.");
        }
        return 0; // On ne peut rien ajouter dans un bidon
    }

    /**
     * Restitue le symbole d'un bidon.
     * Utile pour afficher l'état du plateau.
     * 
     * @return une chaîne de caractère qui contient le symbole d'un bidon d'énergie
     *         (Par exemple ☼ ou o ici et . quand il est vide)
     */
    @Override
    public String toString() {
        if (estVide())
            return ". ";
        else
            return "o ";
    }

}