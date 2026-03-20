public class Armor implements Suit {
    private Suit suit;
    private String name;
    private double powerBoost;

    public Armor(Suit suit, String name, double powerBoost) {
        this.suit = suit;
        this.name = name;
        this.powerBoost = powerBoost;
    }

    @Override
    public String getDescription() {
        return suit.getDescription() + " + " + name;
    }

    @Override
    public double getPower() {
        return suit.getPower() + powerBoost;
    }
}