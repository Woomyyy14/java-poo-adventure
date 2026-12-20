public abstract class Salle {
    protected int lig; // Ligne de la salle
    protected int col; // Colonne de la salle
    protected Plateau plateau; // Plateau auquel appartient la salle

    /**
     * Constructeur d'une salle
     * 
     * @param lig     La ligne de la salle dans le plateau
     * @param col     La colonne de la salle dans le plateau
     * @param plateau Le plateau de jeu contenant cette salle
     */
    public Salle(int lig, int col, Plateau plateau) {
        this.lig = lig;
        this.col = col;
        this.plateau = plateau;
    }

    /**
     * Retourne la ligne de la salle
     * 
     * @return la ligne (int)
     */
    public int getLig() {
        return lig;
    }

    /**
     * Retourne la colonne de la salle
     * 
     * @return la colonne (int)
     */
    public int getCol() {
        return col;
    }

    /**
     * Retourne le plateau contenant cette salle
     * 
     * @return le plateau
     */
    public Plateau getPlateau() {
        return plateau;
    }

    /**
     * Méthode lancée par un personnage qui tente d'accéder à une salle au cours de
     * son déplacement (méthode avance du personnage).
     * Elle gère l'interaction entre le personnage et son contenu, et entérine
     * éventuellement l'entrée dans la salle.
     * Elle n'a pas de corps ici car l'intéraction dépend du type de salle
     * (sous-classes)
     * 
     * @param p
     */
    public abstract void entre(Personnage p);

}
