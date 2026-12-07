import java.util.Scanner;

public class CashPayment implements PaymentStrategy {

    @Override
    public String getName() {
        return "Cash";
    }

    @Override
    public boolean pay(double amount, Scanner sc) {
        System.out.print("Enter cash amount: $");
        double cash;
        try {
            cash = Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Wrong amount. Please enter a valid number.");
            return false;
        }
        if (Double.isNaN(cash) || Double.isInfinite(cash) || cash < amount) {
            System.out.println("Not enough money.");
            return false;
        }
        System.out.println("Your change: $" + String.format("%.2f", cash - amount));
        return true;
    }
}
