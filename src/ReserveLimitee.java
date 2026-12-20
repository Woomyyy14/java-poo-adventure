public class ReserveLimitee extends Reservoir {
    int max;

    public ReserveLimitee(int max) {
        super(max);
        this.max = max;
    }

    public ReserveLimitee() {
        this(10);
    }

    public int getMax() {
        return max;
    }

    public int getEnergie() {
        return contenu;
    }

    /**
     * Ajustement du montant positif que l'on veut ajouter à une réserve d'énergie.
     * Il ne faut pas dépasser le maximum d'énergie possible
     * 
     * @param montant La quantité d'énergie à ajouter à la réserve
     * @return La part du montant qu'il est possible d'ajouter à la réserve
     */
    @Override
    public int ajustementAjout(int montant) {
        if (montant <= 0)
            return 0;
        return Math.min(montant, max - contenu);
    }
}
