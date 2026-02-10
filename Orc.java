public class Orc extends Character {
    private static final int BASE_HEALTH = 100;

    public Orc(String name) {
        super(name, BASE_HEALTH, new Sword());
    }

    @Override
    public void takeDamage(int amount) {
        int reduced = amount / 2;
        super.takeDamage(reduced);
    }

    @Override
    public void attack(Character target) {
        System.out.println(getName() + " яростно атакует!");
        super.attack(target);
    }
}

