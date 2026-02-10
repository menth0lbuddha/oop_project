public class Main {
    public static void main(String[] args) {
        Elf legolas = new Elf("Леголас");
        Orc azog = new Orc("Азог");

        legolas.attack(azog);
        azog.attack(legolas);

        System.out.println("Леголас жив?" + legolas.isAlive());
        System.out.println("Азог жив?" + azog.isAlive());

    }
}