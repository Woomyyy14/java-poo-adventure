public class SalleBidon extends SalleDedans {
    private Bidon bidon;

    /**
     * Création d'une salle qui contient un bidon.
     * Elle doit s'affecter un nouveau bidon plein.
     * 
     * @param lig Numéro de la ligne dans le plateau
     * @param col Numéro de la colonne dans le plateau
     * @param p   Le plateau qui contient la salle
     */
    public SalleBidon(int lig, int col, Plateau p) {
        super(lig, col, p);
        this.bidon = new Bidon();
    }

    /**
     * La chaîne qui représente une telle salle doit restituer le symbole d'un bidon
     * en plus de celui de leur occupant éventuel
     * 
     * @return
     */
    @Override
    public String toString() {
        if (getPersonnage() != null)
            return (bidon.toString() + getPersonnage().toString()).replace(" ", "");
        else
            return bidon.toString();
    }

    /**
     * Si le personnage p est entré, il peut prendre de l'énergie dans le bidon
     * 
     * @param p
     */
    @Override
    public void entre(Personnage p) {
        if (p.estNeutralise()) {
            return;
        }

        // si bidon contient de l'énergie, le personnage peut en prendre
        if (!bidon.estVide()) {
            p.prendEnergie(bidon);
        }

        if (personnage == null && !p.estNeutralise()) { // si salle vide et p pas mort alors on entre
            p.migre(this);
        }
    }
}