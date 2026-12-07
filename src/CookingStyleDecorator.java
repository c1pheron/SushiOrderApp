public class CookingStyleDecorator extends RollDecorator {

    private String style;
    private double price;

    public CookingStyleDecorator(SushiRoll roll, String style, double price) {
        super(roll);
        this.style = style;
        this.price = price;
    }

    @Override
    public String getDescription() {
        return roll.getDescription() + ", " + style;
    }

    @Override
    public double getPrice() {
        return roll.getPrice() + price;
    }

    @Override
    public boolean has(String type) {
        if (type.equals("style")) {
            return true;
        }
        return roll.has(type);
    }
}
