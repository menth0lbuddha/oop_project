public class Elf extends Character {
    private static final int BASE_HEALTH = 100;

    public Elf(String name) {
        super(name, BASE_HEALTH, new Bow());
    }

    @Override
    public void attack(Character target) {
        System.out.println(getName() + " атакует!");
        super.attack(target);
    }
}