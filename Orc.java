public class Orc extends Character {
    private static final int ATTACK_COST = 6;
    private int health;

    public Orc(String name, Weapon weapon) {
        super(name, 150, weapon);
    }

    //    @Override
//    public  void attack() {
//        this.attack(20);
//    }
    @Override
    public void attack() {
        if (this.health <= 0) {
            System.out.println(name + " мёртв!");
            return;
        }
        System.out.println(name + " бьёт " + weapon.getName());
    }

    @Override
    public void takeDamage(int amount) {
        this.health -= (amount / 2);
        System.out.println(name + " получает урон. Здоровье: " + health);
    }

    @Override
    public boolean isAlive() {
        return health > 0;
    }
}