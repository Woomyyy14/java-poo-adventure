public abstract class Personnage {
    protected SalleDedans salle; // salle actuelle
    protected ReserveLimitee reserve;
    protected int inertie;

    /**
     * Restitue la quantité d'énergie restante pour le personnage.
     * C'est la quantité d'énergie de la réserve d'énergie (ReserveLimitee) associée
     * au personnage
     * 
     * @return un entier positif ou nul
     */
    public int getEnergie() {
        return reserve.getEnergie();
    }

    public ReserveLimitee getReserve() {
        return reserve;
    }

    /**
     * Diminue l'énergie du personnage d'une unité (exécuté à chaque changement de
     * salle effectif)
     */
    public void decEnergie() {
        reserve.modifEnergie(-1);
    }

    /**
     * Restitue la force du personnage (sont inertie fois son énergie).
     * 
     * @return un entier positif ou nul
     */
    public int getForce() {
        return inertie * reserve.getEnergie();
    }

    public void setSalle(SalleDedans salle) {
        this.salle = salle;
    }

    public SalleDedans getSalle() {
        return this.salle;
    }

    /**
     * Restitue true si la réserve d'énergie du personnage est vide
     * 
     * @return
     */
    public boolean estNeutralise() {
        return reserve.getEnergie() <= 0;
    }

    /**
     * Migration du personnage de sa salle courante à une salle de destination.
     * Elle est possible si la salle de destination n'est pas occupée.
     * Cela consiste à libérer la salle d'origine (la salle couramment occupée), à
     * affecter la salle de destination au personnage et à faire décroître son
     * énergie
     * 
     * @param destination`
     */
    public void migre(SalleDedans destination) {
        if (destination.getPersonnage() == null) {
            if (salle != null) {
                salle.setPersonnage(null); // libération de l'ancienne salle
            }
            setSalle(destination); // mise à jour de la position
            destination.setPersonnage(this); // affectation du personnage dans la nouvelle salle
            decEnergie(); // perte d’énergie
        }
    }

    public abstract void avance();

    /**
     * Action d'un personnage pour prendre de l'énergie à un autre personnage.
     * Il prend de l'énergie dans la réserve d'énergie de l'autre personnage.
     * 
     * @param autre Le personnage à qui l'énergie est prise
     */
    public void prendEnergie(Personnage autre) {
        int montant = autre.reserve.ajustementRetrait(getReserve().getMax() - getReserve().getContenu());
        this.reserve.modifEnergie(montant);
        autre.reserve.modifEnergie(-montant);
    }

    /**
     * Action d'un personnage pour prendre de l'énergie dans une réserve limitée.
     * Le code dépend du type de personnage (Adversaire ou Joueur).
     * 
     * @param r La réserve d'énergie limitée (bidon ou réserve d'énergie du
     *          personnage)
     */
    public abstract void prendEnergie(ReserveLimitee r);

    /**
     * Action à effectuer après la perte d'un combat.
     * Le code dépend du type de Personnage.
     */
    public abstract void perd();

    /**
     *
     * @param p
     */
    public void rencontre(Personnage p) {
        combat(this, p);
    }

    /**
     * Action de combat entre deux personnages.
     * En fait, ce sont un Joueur et un Adversaire, mais il n'est pas besoin de le
     * spécifier.
     * Le gagnant est celui qui a la plus grande force. Il prend de l'énergie au
     * perdant (utilisation de prendEnergie(Personnage autre)) et la méthode perd()
     * est lancée pour le perdant
     * Le code ne dépend pas de qui est le joueur et qui est l'adversaire parce
     * c'est prendEnergie(…) et perd(…) qui seront différent suivant qui l'exécute.
     * 
     * @param p1 un Personnage
     * @param p2 un autre Personnage
     */
    public static void combat(Personnage p1, Personnage p2) {
        if (p1.getForce() > p2.getForce()) {
            p2.perd();
            p1.prendEnergie(p2);
        } else if (p2.getForce() > p1.getForce()) {
            p2.prendEnergie(p1);
            p1.perd();
        } else {
            // En cas d'égalité, personne ne gagne
            System.out.println("Match nul entre " + p1 + " et " + p2);
        }
    }

    /**
     * Initialise l'inertie, la réserve d'énergie et la position du personnage
     */
    public Personnage(SalleDedans s, int inertie, int energieInitiale) {
        this.inertie = inertie;
        this.reserve = new ReserveLimitee(energieInitiale);
        setSalle(s);
        if (s != null) {
            s.setPersonnage(this);
        }
    }
}
