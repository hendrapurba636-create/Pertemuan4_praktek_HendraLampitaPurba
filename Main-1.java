public class Main {
    public static void main(String[] args) {
        Goblin g1 = new Goblin("Upin", 45);
        Dragon d1 = new Dragon("Ipin", 250, 120);

        g1.showInfo();
        g1.makeSound();

        System.out.println();

        d1.showInfo();
        d1.makeSound();
        d1.attackFire();
    }
}