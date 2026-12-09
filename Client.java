package partie3;

public class Client {
    private String cin;
    private String nom;
    private String telephone;

    public Client(String cin, String nom, String telephone) {
        this.cin = cin;
        this.nom = nom;
        this.telephone = telephone;
    }

    public String getCin() { return cin; }
    public String getNom() { return nom; }
    public String getTelephone() { return telephone; }

    @Override
    public String toString() {
        return nom + " (CIN " + cin + ")";
    }
}
