import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {

    private int id;
    private ArrayList<SushiRoll> rolls = new ArrayList<>();
    private String status = "NEW";
    private double discount = 0;

    public Order(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public List<SushiRoll> getRolls() {
        return Collections.unmodifiableList(rolls);
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void addRoll(SushiRoll roll) {
        rolls.add(roll);
    }

    public boolean applyPromo(String code) {
        if (code == null) {
            return false;
        }
        String trimmed = code.trim();
        if (trimmed.equalsIgnoreCase("SUSHI10")) {
            discount = 0.10;
            return true;
        }
        if (trimmed.equalsIgnoreCase("STUDENT15")) {
            discount = 0.15;
            return true;
        }
        return false;
    }

    public double getSubtotal() {
        double sum = 0;
        for (SushiRoll roll : rolls) {
            sum = sum + roll.getPrice();
        }
        return sum;
    }

    public double getTotal() {
        double total = getSubtotal() - getSubtotal() * discount;
        return Math.round(total * 100) / 100.0;
    }

    public void printOrder() {
        System.out.println("\n----- Order #" + id + " -----");
        if (rolls.isEmpty()) {
            System.out.println("No rolls yet");
        }
        for (int i = 0; i < rolls.size(); i++) {
            SushiRoll roll = rolls.get(i);
            System.out.println((i + 1) + ". " + roll.getDescription() + " - $" + String.format("%.2f", roll.getPrice()));
        }
        if (discount > 0) {
            System.out.println("Discount: " + (int) (discount * 100) + "%");
        }
        System.out.println("Total: $" + String.format("%.2f", getTotal()));
        System.out.println("---------------------");
    }
}
