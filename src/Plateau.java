import java.util.ArrayList;
import java.util.Collections;

public class Plateau {
    private int nbLig, nbCol; // lignes et colonnes effectives, sans les bordures
    private Salle[][] salles; // taille réelle : (nbLig + 2) x (nbCol + 2)
    private Joueur joueur;
    private double tauxBidons = 0.15;
    private double tauxAdversaires = 0.1;

    /**
     * Restitue le nombre effectif de lignes occupables (sans compter les bords).
     * 
     * @return un nombre entier
     */
    public int getNbLig() {
        return this.nbLig;
    }

    /**
     * Restitue le nombre effectif de colonnes occupables (sans compter les bords).
     * 
     * @return un nombre entier
     */
    public int getNbCol() {
        return this.nbCol;
    }

    /**
     * Restitue la salle d'indices lig et col.
     * Si lig et col ne sont pas valide, la méthode restitue null
     * 
     * @param lig numéro de ligne
     * @param col idem lignes
     * @return la salle de numéro de ligne lig et de numéro de colonne col, et null
     *         si lig ou col n'est pas valide
     */
    public Salle getSalle(int lig, int col) {
        if (isValide(lig, col)) {
            return this.salles[lig][col];
        }
        return null;
    }

    /**
     * Affecte une salle dans le plateau à la position lig-col si cette position est
     * valide
     * 
     * @param s   La salle à affecter
     * @param lig numéro de ligne valide
     * @param col numéro de colonne valide
     */
    public void setSalle(Salle s, int lig, int col) {
        if (isValide(lig, col)) {
            this.salles[lig][col] = s;
        }
    }

    /**
     * Restitue true si et seulement si les numéros de ligne lig et de colonne col
     * sont valides
     * 
     * @param lig valide entre 0 et le nombre de lignes occupables +1 (la première
     *            (0) et la dernière (nbLig()+1) sont occupées par des salles de
     *            type Bordure)
     * @param col idem lig
     * @return un booléen qui vaut true en cas de validité des paramètres
     */
    private boolean isValide(int lig, int col) {
        return lig >= 0 && lig < nbLig + 2 && col >= 0 && col < nbCol + 2;
    }

    /**
     * Restitue la salle immédiatement voisine d'une salle interne dans la direction
     * donnée.
     * Le numéro de ligne de la nouvelle salle est obtenu en faisant la somme du
     * numéro de ligne lig de la salle en paramètre et du dLig de la direction.
     * Idem pour les colonnes.
     * 
     * @param s Une salle interne au plateau (SalleDedans)
     * @param d Une direction quelconque, y compris en diagonales.
     * @return Une salle quelconque, y compris une salle de type Bordure
     */
    public Salle getVoisine(SalleDedans s, Direction d) {
        int lig = s.getLig() + d.getdLig();
        int col = s.getCol() + d.getdCol();
        return getSalle(lig, col);
    }

    /**
     * Initialisation du contenu du plateau.
     * Placement de salles de type Bordure tout autour (aux ligne et colonne 0,
     * ainsi qu'à la ligne getNbLig()+1 et à la colonne getNbCol()+1).
     * Placement aléatoire de salles de type SalleBidon (sauf au centre)
     * Placement aléatoire d'adversaires (pas dans les salles SalleBidon ni au
     * centre)
     * Placement du joueur au centre.
     */
    private void initContenu() {
        // Placement des Bordures et des SallesDedans
        for (int i = 0; i < nbLig + 2; i++) {
            for (int j = 0; j < nbCol + 2; j++) {
                if (i == 0 || i == nbLig + 1 || j == 0 || j == nbCol + 1) { // verifie si c'est un bord du plateau
                    setSalle(new Bordure(i, j, this), i, j); // si oui , on place une nouvelle bordure
                } else {
                    setSalle(new SalleDedans(i, j, this), i, j); // sinon on met une SalleDedans
                }
            }
        }

        ArrayList<SalleDedans> sallesDisponibles = new ArrayList<>();
        int centreLig = nbLig / 2 + 1;
        int centreCol = nbCol / 2 + 1;

        for (int i = 1; i <= nbLig; i++) {
            for (int j = 1; j <= nbCol; j++) {
                if (i == centreLig && j == centreCol)
                    continue; // fait passer la boucle au tour suivant sans executer le reste
                Salle s = getSalle(i, j); //recupération de la salle aux coordonnées i,j
                if (s instanceof SalleDedans) { // Verifie si s est une SalleDedans 
                    sallesDisponibles.add((SalleDedans) s); //l'ajoute au salle dispo
                }
            }
        }
        Collections.shuffle(sallesDisponibles); // randomise les salles du tableau 

        int nbBidons = (int) (sallesDisponibles.size() * tauxBidons); //proportion de bidon par rapport au nombre de salle dispo arrondi en entier
        //pose des bidon dans l'arrayliste qui represente les case du tableau de manière random
        for (int i = 0; i < nbBidons; i++) {
            SalleDedans s = sallesDisponibles.get(i);
            int lig = s.getLig();
            int col = s.getCol();
            SalleBidon sb = new SalleBidon(lig, col, this);
            setSalle(sb, lig, col);
            sallesDisponibles.set(i, sb); // remplace la l'objet d'index i par une SalleBidon
        }

        int nbAdversaires = (int) (sallesDisponibles.size() * tauxAdversaires); //proportion de d'adversaire par rapport au nombre de salle dispo arrondi en entier
        int pos = nbBidons; // compte le nombre de bidon et d'avdversaire posés
        int adversairesPlaces = 0; //adversaireplacés

        while (adversairesPlaces < nbAdversaires && pos < sallesDisponibles.size()) { // verifie que l'on ne pose pas plus d'adversaire que l'en demande et que le nombre de bidon+adversaire ne depasse pas le nombre de salle dispo
            SalleDedans s = sallesDisponibles.get(pos);
            if (!(s instanceof SalleBidon) && s.getPersonnage() == null) { //verif que y'a pas de bidon et que y'a personne
                Adversaire a = new Adversaire(s, (int) (8 * Math.random()) + 2, joueur); //crée un nouveau joueur
                a.setSalle(s); //applique la salle etudié à l'adversaire
                s.setPersonnage(a); //applique l'adversaire à la salle étudié
                adversairesPlaces++;
            }
            pos++;
        }
        
        //pose le joueur au centre
        SalleDedans centre = (SalleDedans) getSalle(centreLig, centreCol);
        joueur.setSalle(centre);
        centre.setPersonnage(joueur);
    }

    /**
     * Restitue l'état du plateau (C'est cette chaîne qu'il faut afficher à chaque
     * tour).
     * On effectue une boucle sur les lignes et les colonnes du plateau en demandant
     * à concaténant les toString() des différentes salles — plus "\n" à la fin de
     * chaque ligne.
     * 
     * @return La chaîne de caractères qui représente le plateau
     */
    @Override
    public String toString() {
        String sb = "";
        for (int i = 0; i < nbLig + 2; i++) {
            for (int j = 0; j < nbCol + 2; j++) {
                sb += (this.salles[i][j].toString());
            }
            sb += "\n";
        }
        return sb;
    }

    /**
     * Création d'une instance de type Plateau.
     * Il faut au moins spécifier le nombre de lignes et de colonnes effectifs ainsi
     * que le jeu auquel appartient le plateau.
     * Il peut y avoir d'autres paramètres (proportion d'adversaires et de bidons
     * dans le plateau)
     */
    public Plateau(int nbLig, int nbCol, Jeu jeu) {
        this.nbLig = nbLig;
        this.nbCol = nbCol;
        this.joueur = jeu.getJoueur();
        this.salles = new Salle[nbLig + 2][nbCol + 2];
        initContenu(); // on initialise ici les salles et le contenu (joueur, bidons, adversaires)
    }

}
