public class Goblin extends Monster {

    public Goblin(String namaMonster, int hp) {
        super(namaMonster, hp);
    }

    @Override
    public void makeSound() {
        System.out.println(namaMonster + ": kikikik... aku datang diam-diam!");
    }
}