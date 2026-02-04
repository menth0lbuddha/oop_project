public class Character {
    protected String name;
    protected int health;
    protected Weapon weapon;


    public Character(String name, int health, Weapon weapon) {
        this.name = name;
        this.health = health;
        this.weapon = weapon;
    }

    public void attack() {
        if (health <= 0) {
            System.out.println(name + " мертв и не может атаковать!");
            return;
        }
        int amount = 10;

    }

    public void takeDamage(int amount) {
        this.health -= amount;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

//    public void attack(int amount) {
//    }

    public boolean isAlive(){
        return health > 0;
    }
}
