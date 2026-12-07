public abstract class RollDecorator extends SushiRoll {

    protected SushiRoll roll;

    public RollDecorator(SushiRoll roll) {
        this.roll = roll;
    }

    @Override
    public boolean has(String type) {
        return roll.has(type);
    }

    @Override
    public boolean hasExtra(String name) {
        return roll.hasExtra(name);
    }
}
