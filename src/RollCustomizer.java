import java.util.Stack;

public class RollCustomizer {

    private SushiRoll roll;
    private Stack<Command> history = new Stack<>();
    private NotificationService notifier;

    public RollCustomizer(SushiRoll roll, NotificationService notifier) {
        this.roll = roll;
        this.notifier = notifier;
    }

    public SushiRoll getRoll() {
        return roll;
    }

    public void setRoll(SushiRoll roll) {
        this.roll = roll;
    }

    public void addCustomization(SushiRoll newRoll) {
        Command command = new AddCustomizationCommand(this, newRoll);
        command.execute();
        history.push(command);
        notifier.notifyObservers("INFO", "Customization added. Roll: " + roll.getDescription()
                + " | Price: $" + String.format("%.2f", roll.getPrice()));
    }

    public void undo() {
        if (history.isEmpty()) {
            notifier.notifyObservers("WARNING", "Nothing to undo.");
            return;
        }
        Command last = history.pop();
        last.undo();
        notifier.notifyObservers("INFO", "Last customization removed. Roll: " + roll.getDescription()
                + " | Price: $" + String.format("%.2f", roll.getPrice()));
    }
}
