package partie3;

public class Camion extends PoidsLourd {
    private double volumeBenne;

    public Camion(String reference, String marque, double prixParJour,
                  String immatriculation, double chargeMax, double volumeBenne) {
        super(reference, marque, prixParJour, immatriculation, chargeMax);
        this.volumeBenne = volumeBenne;
    }

    public double getVolumeBenne() { return volumeBenne; }

    @Override
    public String getType() { return "Camion"; }

    @Override
    public String toString() {
        return super.toString() + " - Benne : " + volumeBenne + " m3";
    }
}
