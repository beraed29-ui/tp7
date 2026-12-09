package partie3;

public abstract class PoidsLourd extends Equipement {
    private String immatriculation;
    private double chargeMax;

    public PoidsLourd(String reference, String marque, double prixParJour,
                      String immatriculation, double chargeMax) {
        super(reference, marque, prixParJour);
        this.immatriculation = immatriculation;
        this.chargeMax = chargeMax;
    }

    public String getImmatriculation() { return immatriculation; }
    public double getChargeMax() { return chargeMax; }

    @Override
    public String toString() {
        return super.toString() + " - Immat : " + immatriculation + " - Charge : " + chargeMax + " t";
    }
}
