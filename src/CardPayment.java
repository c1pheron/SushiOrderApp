import java.util.Scanner;

public class CardPayment implements PaymentStrategy {

    @Override
    public String getName() {
        return "Card";
    }

    @Override
    public boolean pay(double amount, Scanner sc) {
        System.out.print("Enter card number (16 digits): ");
        String card = sc.nextLine().replace(" ", "").trim();
        if (card.length() != 16) {
            System.out.println("Card number must have 16 digits.");
            return false;
        }
        for (int i = 0; i < card.length(); i++) {
            if (!Character.isDigit(card.charAt(i))) {
                System.out.println("Card number must contain only digits.");
                return false;
            }
        }
        System.out.println("Card ending with " + card.substring(12) + " was charged $" + String.format("%.2f", amount));
        return true;
    }
}
