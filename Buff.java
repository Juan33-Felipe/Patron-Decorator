public class Buff implements Suit {
    private Suit suit;
    private String name;
    private double multiplier;

    public Buff(Suit suit, String name, double multiplier) {
        this.suit = suit;
        this.name = name;
        this.multiplier = multiplier;
    }

    @Override
    public String getDescription() {
        return suit.getDescription() + " [" + name + " ACTIVE]";
    }

    @Override
    public double getPower() {
        // Aquí está la magia: envuelve el total y lo potencia
        return suit.getPower() * multiplier;
    }
}