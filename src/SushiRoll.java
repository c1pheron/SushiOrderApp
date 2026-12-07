public abstract class SushiRoll {

    public abstract String getDescription();

    public abstract double getPrice();

    public boolean has(String type) {
        return false;
    }

    public boolean hasExtra(String name) {
        return false;
    }
}
