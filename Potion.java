public enum Potion {
    HEALING(15),
    COURAGE(10),
    POISON(-1000);

    private final int potionValue;

    Potion(int potionValue) {
        this.potionValue = potionValue;
    }

    public int getPotionValue() {
        return potionValue;
    }
}