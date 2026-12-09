package partie3;

public class Velo extends MaterielUrbain {
    private int nbVitesses;

    public Velo(String reference, String marque, double prixParJour, String taille, int nbVitesses) {
        super(reference, marque, prixParJour, taille);
        this.nbVitesses = nbVitesses;
    }

    public int getNbVitesses() { return nbVitesses; }

    @Override
    public String getType() { return "Vélo"; }

    @Override
    public String toString() {
        return super.toString() + " - " + nbVitesses + " vitesses";
    }
}
