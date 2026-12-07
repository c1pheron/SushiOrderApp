public class SauceDecorator extends RollDecorator {

    private String sauce;
    private double price;

    public SauceDecorator(SushiRoll roll, String sauce, double price) {
        super(roll);
        this.sauce = sauce;
        this.price = price;
    }

    @Override
    public String getDescription() {
        return roll.getDescription() + ", " + sauce;
    }

    @Override
    public double getPrice() {
        return roll.getPrice() + price;
    }

    @Override
    public boolean has(String type) {
        if (type.equals("sauce")) {
            return true;
        }
        return roll.has(type);
    }
}
