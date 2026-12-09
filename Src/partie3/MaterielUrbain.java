package partie3;

public abstract class MaterielUrbain extends Equipement {
    private String taille;

    public MaterielUrbain(String reference, String marque, double prixParJour, String taille) {
        super(reference, marque, prixParJour);
        this.taille = taille;
    }

    public String getTaille() { return taille; }

    @Override
    public String toString() {
        return super.toString() + " - Taille : " + taille;
    }
}
