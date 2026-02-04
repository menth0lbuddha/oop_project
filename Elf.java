//import java.util.ArrayList;
//import java.util.List;

public class Elf extends Character {
    private static final int ATTACK_COST = 10;

//    private final List<String> consumedPotion = new ArrayList<>();

    public Elf(String name) {
        super(name,
                100,
                new Bow() {
                    @Override
                    public int getDamage() {
                        return 0;
                    }
                });
        int courageLevel = 100;
    }
    @Override
    public void attack() {
        this.attack(10);
    }

    @Override
    public void attack (int amount) {
        if (health <= 0) {
            System.out.println(name + " мёртв!");
            return;
        }
        System.out.println(name + " стреляет из " + weapon.getName());
    }

//    public void drinkPotion(Potion potion) {
//        if (potion == Potion.POISON) {
//            throw new PoisonException(name + " выпивает яд и умирает.");
//        }
//        this.health +=
//    }
}
