public class Bordure extends Salle {

    /**
     * Restitue l'aspect du bord du plateau. Par exemple, ██
     * 
     * @return
     */
    @Override
    public String toString() {
        return "██";
    }

    public Bordure(int lig, int col, Plateau p) {
        super(lig, col, p);
    }

    // Envoie un message quand un personnage essaye de passer sur la bordure et ne
    // le fait pas entrer
    @Override
    public void entre(Personnage p) {
        System.out.println(" !! " + p + " ne peut pas entrer dans une salle de bordure en (" + lig + "," + col + ")");
    }

}
