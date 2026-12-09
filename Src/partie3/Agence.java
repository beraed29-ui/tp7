package partie3;

import java.util.ArrayList;

public class Agence {
    private String nom;
    private ArrayList<Equipement> parc = new ArrayList<>();
    private ArrayList<Location> locations = new ArrayList<>();

    public Agence(String nom) {
        this.nom = nom;
    }

    public void ajouterEquipement(Equipement e) {
        if (rechercherParReference(e.getReference()) == null) {
            parc.add(e);
        } else {
            System.out.println("Référence déjà existante : " + e.getReference());
        }
    }

    public void afficherDisponibles() {
        System.out.println("--- Équipements disponibles ---");
        for (Equipement e : parc) {
            if (e.isDisponible()) {
                System.out.println(e);
            }
        }
    }

    public Equipement rechercherParReference(String reference) {
        for (Equipement e : parc) {
            if (e.getReference().equals(reference)) {
                return e;
            }
        }
        return null;
    }

    public ArrayList<Equipement> rechercherParType(String type) {
        ArrayList<Equipement> resultat = new ArrayList<>();
        for (Equipement e : parc) {
            if (e.getType().equalsIgnoreCase(type)) {
                resultat.add(e);
            }
        }
        return resultat;
    }

    public boolean modifierEquipement(String reference, String nouvelleMarque, double nouveauPrix) {
        Equipement e = rechercherParReference(reference);
        if (e == null) return false;
        e.setMarque(nouvelleMarque);
        e.setPrixParJour(nouveauPrix);
        return true;
    }

    public boolean supprimerEquipement(String reference) {
        Equipement e = rechercherParReference(reference);
        if (e == null || !e.isDisponible()) return false;
        return parc.remove(e);
    }

    public Location louer(Client client, String reference, int nbJours) {
        Equipement e = rechercherParReference(reference);
        if (e == null || !e.isDisponible()) {
            System.out.println("Location impossible : " + reference);
            return null;
        }
        e.louer();
        Location l = new Location(client, e, nbJours);
        locations.add(l);
        return l;
    }

    public boolean retourner(int numeroLocation) {
        for (Location l : locations) {
            if (l.getNumero() == numeroLocation && !l.isTerminee()) {
                l.terminer();
                return true;
            }
        }
        return false;
    }

    public void afficherLocations() {
        System.out.println("--- Locations de l'agence " + nom + " ---");
        for (Location l : locations) {
            System.out.println(l);
        }
    }
}
