package game;

public class Main {

    public static void main(String[] args) {

        Hero hero1 = new Hero("Knight", 100, 20);
        HeroStrength hero2 = new HeroStrength("Tank", 150, 15);

        System.out.println("=== Status Awal ===");
        hero1.display();
        hero2.display();

        System.out.println("\n=== Berlatih ===");
        hero1.berlatih();
        hero2.berlatih();

        System.out.println("\n=== Terkena Serangan ===");
        hero1.terimaSerangan(50);
        hero2.terimaSerangan(50);

        System.out.println("\n=== Status Akhir ===");
        hero1.display();
        hero2.display();
    }
}