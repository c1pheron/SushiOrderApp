public class SizeDecorator extends RollDecorator {

    private String size;
    private double price;

    public SizeDecorator(SushiRoll roll, String size, double price) {
        super(roll);
        this.size = size;
        this.price = price;
    }

    @Override
    public String getDescription() {
        return roll.getDescription() + ", " + size;
    }

    @Override
    public double getPrice() {
        return roll.getPrice() + price;
    }

    @Override
    public boolean has(String type) {
        if (type.equals("size")) {
            return true;
        }
        return roll.has(type);
    }
}
