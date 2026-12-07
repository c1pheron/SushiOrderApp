public class ToppingDecorator extends RollDecorator {

    private String topping;
    private double price;

    public ToppingDecorator(SushiRoll roll, String topping, double price) {
        super(roll);
        this.topping = topping;
        this.price = price;
    }

    @Override
    public String getDescription() {
        return roll.getDescription() + ", " + topping;
    }

    @Override
    public double getPrice() {
        return roll.getPrice() + price;
    }

    @Override
    public boolean hasExtra(String name) {
        if (name.equals(topping)) {
            return true;
        }
        return roll.hasExtra(name);
    }
}
