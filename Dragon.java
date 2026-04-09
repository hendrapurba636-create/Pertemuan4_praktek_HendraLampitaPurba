public class Dragon extends Monster {
    private int firePower;

    public Dragon(String namaMonster, int hp, int firePower) {
        super(namaMonster, hp);
        this.firePower = firePower;
    }

    @Override
    public void makeSound() {
        System.out.println(namaMonster + ": ROAARR! api siap diluncurkan!");
    }

    public void attackFire() {
        System.out.println(namaMonster + " menyerang dengan api sebesar " + firePower);
    }
}