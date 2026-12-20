public class Collecteur extends Reservoir {

    /**
     * Ajustement du montant positif que l'on veut ajouter à un Collecteur.
     * Il n'y a aucun ajustement à faire car la quantité d'énergie que peut contenir
     * un collecteur n'est pas limitée.
     * 
     * @param montant La quantité d'énergie à ajouter au collecteur
     * @return la quantité d'énergie que l'on peut ajouter en fonction du montant
     *         spécifié… c'est-à-dire ce montant
     */
    @Override
    public int ajustementAjout(int montant) {
        return montant;
    }

    /**
     * Ajustement du montant positif que l'on veut retirer au collecteur.
     * Le montant est ajusté à 0 parce qu'on ne peut pas retirer d'énergie à un
     * collecteur.
     * Il est possible d'afficher aussi une erreur si cette méthode est lancée.
     * 
     * @param montant La quantité d'énergie à retirer au collecteur (Aucune quantité
     *                au dessus de 0 n'est valide)
     * @return La part du montant qu'il est possible de retirer au collecteur (0)
     */
    @Override
    public int ajustementRetrait(int montant) {
        // verifie que l'on essaye pas de retirer
        if (montant > 0) {
            System.out.println("Erreur : tentative de retrait d'énergie sur un collecteur !");
        }
        return 0;
    }

    public Collecteur() {
        super(0); // contenu initial vide
    }
}
