package partie3;

public abstract class Equipement {
    private String reference;
    private String marque;
    private double prixParJour;
    private boolean disponible;

    public Equipement(String reference, String marque, double prixParJour) {
        this.reference = reference;
        this.marque = marque;
        this.prixParJour = prixParJour;
        this.disponible = true;
    }

    public String getReference() { return reference; }
    public String getMarque() { return marque; }
    public double getPrixParJour() { return prixParJour; }
    public boolean isDisponible() { return disponible; }

    public void setMarque(String marque) { this.marque = marque; }

    public void setPrixParJour(double prixParJour) {
        if (prixParJour > 0) {
            this.prixParJour = prixParJour;
        }
    }

    public void louer() { disponible = false; }
    public void retourner() { disponible = true; }

    public double calculerPrix(int nbJours) {
        return prixParJour * nbJours;
    }

    public abstract String getType();

    @Override
    public String toString() {
        return getType() + " [" + reference + "] " + marque + " - " + prixParJour
                + " DT/jour - " + (disponible ? "Disponible" : "Loué");
    }
}
