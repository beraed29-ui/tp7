package partie2;

public class TestParcours {
    public static void main(String[] args) {
        Parcours p1 = new Parcours("Découverte de la médina", "Monastir", 90);
        Parcours p2 = new Parcours("Balade sur la corniche", "Mahdia", 60);

        ParcoursGuide pg = new ParcoursGuide("Amphithéâtre romain", "El Jem", 120, "Sami");

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(pg);

        p1.setDuree(75);

        System.out.println("Après modification :");
        System.out.println(p1);
    }
}
