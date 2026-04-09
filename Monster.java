public class Monster {
    protected String namaMonster;
    protected int hp;

    public Monster(String namaMonster, int hp) {
        this.namaMonster = namaMonster;
        this.hp = hp;
    }

    public void makeSound() {
        System.out.println(namaMonster + " mengeluarkan suara aneh...");
    }

    public void showInfo() {
        System.out.println("Nama: " + namaMonster);
        System.out.println("HP: " + hp);
    }
}