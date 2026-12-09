package partie3;

public class Location {
    private static int compteur = 0;
    private int numero;
    private Client client;
    private Equipement equipement;
    private int nbJours;
    private boolean terminee;

    public Location(Client client, Equipement equipement, int nbJours) {
        this.numero = ++compteur;
        this.client = client;
        this.equipement = equipement;
        this.nbJours = nbJours;
        this.terminee = false;
    }

    public int getNumero() { return numero; }
    public Client getClient() { return client; }
    public Equipement getEquipement() { return equipement; }
    public boolean isTerminee() { return terminee; }

    public double getMontant() {
        return equipement.calculerPrix(nbJours);
    }

    public void terminer() {
        terminee = true;
        equipement.retourner();
    }

    @Override
    public String toString() {
        return "Location n°" + numero + " : " + client + " -> " + equipement.getType()
                + " [" + equipement.getReference() + "] " + nbJours + " jour(s) - "
                + getMontant() + " DT" + (terminee ? " (terminée)" : " (en cours)");
    }
}
