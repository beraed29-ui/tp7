package partie3;

public class CamionGrue extends PoidsLourd {
    private double hauteurLevage;

    public CamionGrue(String reference, String marque, double prixParJour,
                      String immatriculation, double chargeMax, double hauteurLevage) {
        super(reference, marque, prixParJour, immatriculation, chargeMax);
        this.hauteurLevage = hauteurLevage;
    }

    public double getHauteurLevage() { return hauteurLevage; }

    @Override
    public String getType() { return "Camion-grue"; }

    @Override
    public double calculerPrix(int nbJours) {
        return super.calculerPrix(nbJours) + 100 * nbJours;
    }

    @Override
    public String toString() {
        return super.toString() + " - Levage : " + hauteurLevage + " m";
    }
}
