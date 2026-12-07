import java.util.Scanner;

public class MobileWalletPayment implements PaymentStrategy {

    @Override
    public String getName() {
        return "Mobile wallet";
    }

    @Override
    public boolean pay(double amount, Scanner sc) {
        System.out.print("Enter phone number (9-15 digits): ");
        String phone = sc.nextLine().replace(" ", "").replace("-", "").trim();
        String digits = phone.startsWith("+") ? phone.substring(1) : phone;
        if (digits.length() < 9 || digits.length() > 15) {
            System.out.println("Phone number must be between 9 and 15 digits.");
            return false;
        }
        for (int i = 0; i < digits.length(); i++) {
            if (!Character.isDigit(digits.charAt(i))) {
                System.out.println("Phone number must contain only digits.");
                return false;
            }
        }
        int code = (int) (Math.random() * 9000) + 1000;
        System.out.println("SMS code sent to " + phone + ": " + code);
        System.out.print("Enter SMS code: ");
        String entered = sc.nextLine().trim();
        if (!entered.equals(String.valueOf(code))) {
            System.out.println("Wrong SMS code.");
            return false;
        }
        System.out.println("$" + String.format("%.2f", amount) + " paid from mobile wallet.");
        return true;
    }
}
