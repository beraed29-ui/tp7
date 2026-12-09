package partie3;

public class Trottinette extends MaterielUrbain {
    private int autonomie;

    public Trottinette(String reference, String marque, double prixParJour, String taille, int autonomie) {
        super(reference, marque, prixParJour, taille);
        this.autonomie = autonomie;
    }

    public int getAutonomie() { return autonomie; }

    @Override
    public String getType() { return "Trottinette"; }

    @Override
    public String toString() {
        return super.toString() + " - Autonomie : " + autonomie + " km";
    }
}
