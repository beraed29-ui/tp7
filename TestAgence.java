package partie3;

public class TestAgence {
    public static void main(String[] args) {
        Agence agence = new Agence("LocaPlus");

        agence.ajouterEquipement(new Camion("C01", "Volvo", 450, "123 TU 4567", 20, 15));
        agence.ajouterEquipement(new CamionGrue("G01", "Liebherr", 900, "210 TU 1111", 30, 25));
        agence.ajouterEquipement(new Velo("V01", "Decathlon", 15, "M", 21));
        agence.ajouterEquipement(new Trottinette("T01", "Xiaomi", 20, "L", 30));

        agence.afficherDisponibles();

        Client c1 = new Client("01234567", "Sami Ben Ali", "22 333 444");
        Client c2 = new Client("07654321", "Nour Trabelsi", "55 666 777");

        Location l1 = agence.louer(c1, "G01", 3);
        Location l2 = agence.louer(c2, "V01", 2);
        agence.louer(c2, "G01", 1);

        agence.afficherDisponibles();

        agence.modifierEquipement("T01", "Segway", 25);
        System.out.println("Recherche T01 : " + agence.rechercherParReference("T01"));
        System.out.println("Recherche par type Vélo : " + agence.rechercherParType("Vélo"));

        agence.retourner(l1.getNumero());
        System.out.println("Suppression C01 : " + agence.supprimerEquipement("C01"));

        agence.afficherLocations();
        agence.afficherDisponibles();
    }
}
