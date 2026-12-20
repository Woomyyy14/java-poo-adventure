public abstract class Reservoir {
    protected int contenu;

    /**
     * Restitue la quantité d'énergie disponible
     * 
     * @return un nombre entier positif ou nul
     */
    public int getContenu() {
        return contenu;
    }

    /**
     * Affecte une quantité d'énergie initiale
     * 
     * @param energie
     */
    protected void setEnergie(int energie) {
        if (energie < 0) //energie ne peut pas être negative
            this.contenu = 0;
        else
            this.contenu = energie;
    }

    /**
     * Restitue true si la réserve est vide
     * 
     * @return un booléen
     */
    public boolean estVide() {
        return contenu == 0;
    }

    /**
     * Ajustement du montant positif que l'on veut ajouter à un réservoir d'énergie.
     * Le code dépend du type de réservoir
     * 
     * @param montant La quantité d'énergie à ajouter au réservoir
     * @return La part du montant qu'il est possible d'ajouter au réservoir
     */
    public abstract int ajustementAjout(int montant);

    /**
     * Ajustement du montant positif que l'on veut retirer au réservoir.
     * Le montant que l'on peut retirer ne peut pas dépasser la quantité disponible.
     * 
     * @param montant La quantité d'énergie à retirer au réservoir
     * @return La part du montant qu'il est possible de retirer au réservoir
     */
    public int ajustementRetrait(int montant) {
        if (montant <= 0)
            return 0;
        return Math.min(montant, contenu);
    }

    /**
     * Modifie la quantité d'énergie disponible d'un montant spécifié positif ou
     * négatif
     * 
     * @param montant
     */
    public void modifEnergie(int montant) {
        if (montant > 0) {
            int ajout = ajustementAjout(montant);
            contenu += ajout;
        } else if (montant < 0) {
            int retrait = ajustementRetrait(-montant);
            contenu -= retrait;
        }
        // Si montant = 0 alors on fait rien
    }

    /**
     * Création d'un nouveau réservoir avec une énergie initiale
     * 
     * @param energie
     */
    public Reservoir(int energie) {
        this.setEnergie(energie);
    }

    /**
     * Transfert d'un montant positif d'énergie d'un réservoir externe au réservoir
     * courant
     * 
     * @param montant
     * @param autre
     */
    public void transfereDe(int montant, Reservoir autre) {
        if (montant <= 0 || autre == null)
            return;

        int retrait = autre.ajustementRetrait(montant);
        int ajout = this.ajustementAjout(retrait);
        int transfertEffectif = Math.min(retrait, ajout); //prend le minimum des deux

        autre.modifEnergie(-transfertEffectif);
        this.modifEnergie(transfertEffectif);
    }
}
