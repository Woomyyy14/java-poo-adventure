public class Adversaire extends Personnage {
    private Joueur j;

    /**
     * Restitue la direction que l'on doit prendre pour aller vers le joueur
     * 
     * @return direction vers le joueur
     */
    public Direction getDirectionVersJoueur() {
        // calcul des différences de ligne et de colonne entre l'adversaire et le
        // joueur donner dans l'énoncer
        int dLig = j.getSalle().getLig() - this.salle.getLig();
        int dCol = j.getSalle().getCol() - this.salle.getCol();
        // Verifie que le joueur et l'adversaire ne sont pas déjà au même endroit
        if (dLig == 0 && dCol == 0) {
            System.out.println("L'adversaire est déjà sur la même case que le joueur. Aucune avancée.");
            return null;
        }
        // Initialisation des direction ligne et colonne pour plus tard retourner un
        // object de type Direction avec des int en paramètre
        int dirLig = 0;
        int dirCol = 0;

        // Calcul de la direction sur l'axe ligne (lig)
        if (Math.abs(dLig) > Math.abs(dCol)) {
            if (dLig > 0) {
                dirLig = 1; // Aller vers le haut
            } else if (dLig < 0) {
                dirLig = -1; // Aller vers le bas
            }
        }
        // Calcul de la direction sur l'axe colonne (col)
        else if (dCol != 0) {
            if (dCol > 0) {
                dirCol = 1; // Aller vers la droite
            } else if (dCol < 0) {
                dirCol = -1; // Aller vers la gauche
            }
        }
        return new Direction(dirLig, dirCol);
    }

    /**
     * Avancée de l'adversaire.
     * Il fuit/course le joueur suivant que sa force est plus petite/plus grande que
     * la sienne.
     * Il est possible de faire plusieurs types d'adversaires (sous classes) avec
     * d'autres types de comportements.
     * Avancer consiste à tenter de changer de salle dans une direction donnée, avec
     * la possibilité d'interagir avec le contenu de la salle.
     */
    @Override
    public void avance() {
        // verifie si la direction n'est pas null cad si le jouur n'est pas dans la même
        // salle que l'adversaire
        if (getDirectionVersJoueur() == null) {
            return;
        }
        Direction versJoueur = getDirectionVersJoueur();
        Direction direction;
        // Initialise la direction pour savoir si il doit aller vers le joueur ou s'il
        // doit fuir en fonction de leurs force
        if (this.getForce() >= j.getForce()) {
            direction = versJoueur; // attaque
        } else {
            direction = versJoueur.getInverse(); // fuit
        }
        // envoie de l'adversaire dans la salle de la direction
        Salle s = salle.getVoisine(direction);
        if (s instanceof SalleDedans) {
            SalleDedans voisine = (SalleDedans) s;
            voisine.entre(this);
        } else {
            System.out.println("Adversaire ne peut pas avancer dans une salle de type " + s.getClass().getSimpleName());
        }
    }

    /**
     * Action spécifique à un adversaire pour prendre de l'énergie dans une réserve
     * limitée.
     * Par principe, un adversaire prend toute l'énergie qu'il peut dans une réserve
     * (bidon ou l'énergie du joueur)
     * 
     * @param r La réserve d'énergie limitée (bidon ou réserve d'énergie du joueur)
     */
    @Override
    public void prendEnergie(ReserveLimitee r) {
        int montant = r.ajustementRetrait(r.getEnergie());
        r.modifEnergie(-montant);
        this.reserve.modifEnergie(montant);
    }

    /**
     * Action à effectuer quand un adversaire rencontre un autre personnage (C'est
     * le cas quand un des protagoniste est dans une salle et l'autre a déclenché la
     * méthode entre de cette salle).
     * Si p est un autre adversaire, il ne se passe rien. Si c'est le joueur, il y a
     * combat.
     * 
     * @param p Le joueur ou un autre adversaire.
     */
    @Override
    public void rencontre(Personnage p) {
        if (p instanceof Joueur) { // verifie si c'est un joueur et dans cecas la il combat
            System.out.println("Un combat éclate !");
            combat(this, p);
        }
    }

    /**
     * Action à effectuer après la perte d'un combat contre le joueur.
     * Si l'adversaire est neutralisé (Ce n'est pas obligatoire ; le joueur n'a pas
     * forcément pu prendre toute son énergie), il libère la place dans la salle.
     */
    @Override
    public void perd() {
        System.out.println("Un adversaire a été vaincu !");
        if (salle != null) {
            salle.setPersonnage(null);
        }
        // supressions de l'adversaire dans la salle une fois vaincu
    }

    /**
     * Initialise un Adversaire avec une inertie aléatoire entre 2 et 9, le joueur
     * qu'il référencera et la salle initiale dans laquelle il est placé
     * (éventuellement)
     * 
     * @param leJoueur permet à chaque adversaire de référencer le joueur pour
     *                 « savoir » où il est à chaque instant
     * @param position salle initiale de l'adversaire
     */
    public Adversaire(SalleDedans s, int inertie, Joueur j) {
        super(s, inertie, 10);
        this.j = j;
    }

    /**
     * Restitue le symbole d'un adversaire.
     * Utile pour afficher l'état du plateau.
     * 
     * @return une chaîne de caractère qui contient le symbole d'un adversaire (Par
     *         exemple Par exemple ♟ ou A ici)
     */
    @Override
    public String toString() {
        return "A ";
    }
}