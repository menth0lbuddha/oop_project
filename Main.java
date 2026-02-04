//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Weapon elfBow = new Bow() {
            @Override
            public int getDamage() {
                return 0;
            }
        };

        Weapon orcSword = new Sword();

        Elf Legolas = new Elf("Леголас", 100, new Bow());
        Orc Azog = new Orc("Азог", 150, 150);  //?????weapon150




    }
}