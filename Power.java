public class Power implements Suit {
    private Suit suit;
    private String name;
    private double energyBoost;

    public Power(Suit suit, String name, double energyBoost) {
        this.suit = suit;
        this.name = name;
        this.energyBoost = energyBoost;
    }

    @Override
    public String getDescription() {
        return suit.getDescription() + " + " + name;
    }

    @Override
    public double getPower() {
        return suit.getPower() + energyBoost;
    }
}