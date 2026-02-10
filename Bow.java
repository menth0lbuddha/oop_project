public class Bow implements Weapon {

    @Override
    public String getName() {
        return "Bow";
    }

    @Override
    public int getDamage() {
        return 10;
    }
}
