public class Joueur extends Personnage {

    private String pseudo;
    private Collecteur collecteur;

    public String getPseudo() {
        return pseudo;
    }

    /**
     * @return le contenu du colecteur
     */
    public int getScore() {
        return collecteur.getContenu();
    }

    /**
     * Action à effectuer quand un joueur (le joueur) rencontre un autre personnage.
     * p peut uniquement être un adversaire dans cette version du jeu, mais la
     * possibilité est ouverte pour une autre version du jeu où un joueur rencontre
     * un autre joueur ou, pourquoi pas, d'autres types de personnages.
     * Si p est un autre adversaire (Ce sera toujours le cas), il y a combat.
     * 
     * @param p Un personnage quelconque (En fait, un adversaire).
     */
    @Override
    public void rencontre(Personnage p) {
        System.out.println("Un combat éclate !");
        combat(this, p); // combat entre joueur et adversaire
    }

    /**
     * Action à effectuer après la perte d'un combat contre un adversaire.
     * Si le joueur est neutralisé, il a perdu. Le jeu est terminé.
     */
    @Override
    public void perd() {
        System.out.println("Le joueur a perdu le combat !");
    }

    /**
     * Avancée du joueur dans une direction demandée à l'utilisateur humain.
     * L'avancée induit l'exécution de la méthode entre(…) dans la salle de
     * destination.
     */
    @Override
    public void avance() {
        Direction d = Direction.getDirectionQuelconque(); // prend une direction verticale ou horizontale ou diagonnale 
        Salle s = this.salle.getVoisine(d); //recupere la salle de la direction saisie
        if (s instanceof SalleDedans) { // verif que c'est une SalleDedans
            SalleDedans voisine = (SalleDedans) s;
            voisine.entre(this); // on fait entrer le joueur
        } else {
            System.out
                    .println("Impossible, ne peut pas avancer dans une salle de type " + s.getClass().getSimpleName()); //retourne une erreur si pas une SalleDedans
        }
    }

    @Override
    public void prendEnergie(Personnage autre) {
        System.out.println("Combien voulez-vous prendre ? (max : " + autre.getEnergie() + ")");
        int gain = Lire.i();
        int recuperee = autre.getReserve().ajustementRetrait(gain);
        autre.getReserve().modifEnergie(-recuperee); //retire l'energie souhaitez par le joueur à l'autre

        //choix de ou l'energie recupérée va aller
        System.out.println("Voulez-vous (1) recharger votre énergie ou (2) stocker dans le collecteur ?");
        int choix = Lire.i();
        if (choix == 2) {
            collecteur.modifEnergie(recuperee);
            System.out.println("Énergie ajoutée au collecteur.");
        } else {
            this.reserve.modifEnergie(recuperee);
            System.out.println("Énergie ajoutée à la réserve personnelle.");
        }
    }

    /**
     * Action spécifique au joueur pour prendre de l'énergie dans une réserve
     * limitée.
     * La quantité à prendre est demandée à l'utilisateur, puis ajustée aux
     * possibilités de la réserve.
     * L'utilsateur choisit ensuite s'il reconstitue sa propre énergie ou s'il
     * ajoute l'énergie prise au collecteur.
     * 
     * @param r La réserve d'énergie limitée (bidon ou réserve d'énergie d'un
     *          adversaire)
     */
    @Override
    public void prendEnergie(ReserveLimitee r) {
        System.out.println("Combien voulez-vous prendre ? (max : " + r.getEnergie() + ")");
        int gain = Lire.i();
        int recuperee = r.ajustementRetrait(gain);
        r.modifEnergie(-recuperee); //retire l'energie souhaitez par le joueur à r

        //choix de ou l'energie recupérée va aller
        System.out.println("Voulez-vous (1) recharger votre énergie ou (2) stocker dans le collecteur ?");
        int choix = Lire.i();
        if (choix == 2) {
            collecteur.modifEnergie(recuperee);
            System.out.println("Énergie ajoutée au collecteur.");
        } else {
            this.reserve.modifEnergie(recuperee);
            System.out.println("Énergie ajoutée à la réserve personnelle.");
        }
    }

    public Joueur(SalleDedans s, int inertie, String p) {
        super(s, inertie, 10);
        this.pseudo = p;
        this.collecteur = new Collecteur();
    }

    /**
     * Restitue le symbole du joueur.
     * Utile pour afficher l'état du plateau.
     * 
     * @return une chaîne de caractère qui contient le symbole du joueur (Par
     *         exemple ♜ ou J)
     */
    @Override
    public String toString() {
        return "J ";
    }
}