import java.util.Scanner;

public interface PaymentStrategy {

    String getName();

    boolean pay(double amount, Scanner sc);
}
