public class Weapon implements Suit {
    private Suit suit;
    private String name;
    private double damageBoost;

    public Weapon(Suit suit, String name, double damageBoost) {
        this.suit = suit;
        this.name = name;
        this.damageBoost = damageBoost;
    }

    @Override
    public String getDescription() {
        return suit.getDescription() + " + " + name;
    }

    @Override
    public double getPower() {
        return suit.getPower() + damageBoost;
    }
}