public class SalleDedans extends Salle {
    protected Personnage personnage = null;

    public Personnage getPersonnage() {
        return personnage;
    }

    public void setPersonnage(Personnage p) {
        this.personnage = p;
    }

    /**
     * Restitue la chaîne qui représente le contenu de la salle
     * 
     * @return une chaine de charactère pour le plateau
     */
    @Override
    public String toString() {
        if (personnage == null)
            return "  ";
        else
            return personnage.toString();
    }

    /**
     * Restitue la salle voisine dans une direction donnée
     * 
     * @param d Une direction
     * @return Une nouvelle salle, qui peut être au bord du plateau
     */
    public Salle getVoisine(Direction d) {
        return plateau.getVoisine(this, d);
    }

    public Salle getVoisine(int i) {
        return getVoisine(new Direction(i));
    }

    public Salle getVoisine(String directionTexte) {
        return getVoisine(new Direction(directionTexte));
    }

    /**
     * Crée une salle interne au plateau initialement sans occupant
     * 
     * @param lig Numéro de ligne de la salle
     * @param col Numéro de colonne de la salle
     * @param p   Plateau auquel appartient la salle
     */
    public SalleDedans(int lig, int col, Plateau plateau) {
        super(lig, col, plateau);
    }

    /**
     * Action à effectuer quand un personnage se présente pour entrer dans la salle
     * C'est le personnage entrant qui exécute cette méthode quand il avance vers
     * cette salle
     * Si la salle a un occupant, il faut gérer l'interaction avec lui
     * Puis, si la salle est inocuppée, p peut y entrer effectivement (migre(…)).
     * 
     * @param p référence un personnage, joueur ou adversaire
     */
    @Override
    public void entre(Personnage p) {
        if (p.estNeutralise()) {
            return;
        }

        // interaction avec personnage existant avec methode rencontre()
        if (personnage != null) {
            personnage.rencontre(p);
        }

        // migration si la salle est libre maintenant
        if (personnage == null && !p.estNeutralise()) {
            p.migre(this);
        }
    }
}
