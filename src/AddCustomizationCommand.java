public class AddCustomizationCommand implements Command {

    private RollCustomizer customizer;
    private SushiRoll newRoll;
    private SushiRoll oldRoll;

    public AddCustomizationCommand(RollCustomizer customizer, SushiRoll newRoll) {
        this.customizer = customizer;
        this.newRoll = newRoll;
    }

    @Override
    public void execute() {
        oldRoll = customizer.getRoll();
        customizer.setRoll(newRoll);
    }

    @Override
    public void undo() {
        customizer.setRoll(oldRoll);
    }
}
