public class Character {
    private final String name;
    private int health;
    private Weapon weapon;


    public Character(String name, int health, Weapon weapon) {
        this.name = name;
        this.health = health;
        this.weapon = weapon;
    }

    public void attack(Character target) {
        if (!isAlive()) {
            System.out.println(name + " мертв и не может атаковать!");
            return;
        }
        if (weapon == null) {
            throw new NoWeaponException(name + " безоружен и не может атаковать!");
        }


        int damage = weapon.getDamage();
        System.out.println(
                name + " атакует " + target.getName() +
                        " с помощью " + weapon.getName() +
                        " на " + damage + " урона.");
        target.takeDamage(damage);
    }

    public void takeDamage(int amount) {
        if (amount < 0) {
            return;
        }
        health -= amount;
        if (health < 0) {
            health = 0;
        }
        System.out.println(name + " получает " + amount + " урона. Здоровье: " + health);
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public boolean isAlive(){
        return health > 0;
    }
    public void setWeapon (Weapon weapon) {
        this.weapon = weapon;
    }

    public Weapon getWeapon() {
        return weapon;
    }
}

