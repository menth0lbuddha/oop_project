public class Sword implements Weapon {
    @Override
    public String getName() {
        return "Sword";
    }
    @Override
    public int attack() {
        return 20;
    }

}