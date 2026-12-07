import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);
    private static SushiRollFactory factory = new SushiRollFactory();
    private static NotificationService notifier = new NotificationService();
    private static OrderManager manager = OrderManager.getInstance();

    public static void main(String[] args) {
        notifier.addObserver(new CustomerNotifier());
        notifier.addObserver(new KitchenDisplay());

        System.out.println("===== Welcome to Sushi Roll Shop =====");
        while (true) {
            System.out.println("\n1. New order");
            System.out.println("2. Order history");
            System.out.println("3. Exit");
            int choice = readNumber(1, 3);
            if (choice == 1) {
                newOrder();
            } else if (choice == 2) {
                showHistory();
            } else {
                System.out.println("Goodbye!");
                break;
            }
        }
    }

    private static int readNumber(int min, int max) {
        while (true) {
            System.out.print("Your choice: ");
            if (!sc.hasNextLine()) {
                return max;
            }
            String line = sc.nextLine();
            try {
                int number = Integer.parseInt(line.trim());
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException e) {
                // handled by retry message below
            }
            System.out.println("Wrong input. Please enter a number from " + min + " to " + max + ".");
        }
    }

    private static void newOrder() {
        Order order = manager.createOrder();
        System.out.println("\nOrder #" + order.getId() + " started");
        addRoll(order);

        while (true) {
            order.printOrder();
            System.out.println("1. Add another roll");
            System.out.println("2. Enter promo code");
            System.out.println("3. Place the order");
            System.out.println("4. Cancel the order");
            int choice = readNumber(1, 4);

            if (choice == 1) {
                addRoll(order);
            } else if (choice == 2) {
                System.out.print("Enter promo code: ");
                String code = sc.nextLine();
                if (order.applyPromo(code)) {
                    notifier.notifyObservers("INFO", "Promo code applied. New total: $" + String.format("%.2f", order.getTotal()));
                } else {
                    notifier.notifyObservers("WARNING", "Promo code is not valid.");
                }
            } else if (choice == 3) {
                if (order.getRolls().isEmpty()) {
                    notifier.notifyObservers("WARNING", "Your order is empty. Please add a roll first.");
                } else if (pay(order)) {
                    order.setStatus("PLACED");
                    manager.addOrder(order);
                    notifier.notifyObservers("INFO", "Order #" + order.getId() + " is placed! Thank you!");
                    StringBuilder rolls = new StringBuilder();
                    for (SushiRoll roll : order.getRolls()) {
                        rolls.append("[").append(roll.getDescription()).append("] ");
                    }
                    notifier.notifyObservers("ORDER_PLACED", "Order #" + order.getId() + " " + rolls.toString().trim());
                    return;
                }
            } else {
                order.setStatus("CANCELLED");
                manager.addOrder(order);
                notifier.notifyObservers("INFO", "Order #" + order.getId() + " is cancelled.");
                return;
            }
        }
    }

    private static void addRoll(Order order) {
        SushiRoll roll = makeRoll();
        if (roll != null) {
            order.addRoll(roll);
            notifier.notifyObservers("INFO", roll.getDescription() + " added to order. Order total: $"
                    + String.format("%.2f", order.getTotal()));
        }
    }

    private static SushiRoll makeRoll() {
        System.out.println("\nChoose sushi roll:");
        System.out.println("1. California Roll - $8.50");
        System.out.println("2. Philadelphia Roll - $11.00");
        System.out.println("3. Dragon Roll - $13.50");
        System.out.println("4. Spicy Tuna Roll - $10.00");
        System.out.println("5. Veggie Roll - $6.50");
        int choice = readNumber(1, 5);
        SushiRoll roll = factory.createRoll(choice);
        notifier.notifyObservers("INFO", "You chose " + roll.getDescription() + ". Price: $"
                + String.format("%.2f", roll.getPrice()));

        RollCustomizer customizer = new RollCustomizer(roll, notifier);
        while (true) {
            System.out.println("\nCustomize your roll:");
            System.out.println("1. Cooking style");
            System.out.println("2. Sauce");
            System.out.println("3. Topping");
            System.out.println("4. Size");
            System.out.println("5. Undo last customization");
            System.out.println("6. Done");
            System.out.println("7. Remove this roll");
            int option = readNumber(1, 7);

            if (option == 1) {
                chooseStyle(customizer);
            } else if (option == 2) {
                chooseSauce(customizer);
            } else if (option == 3) {
                chooseTopping(customizer);
            } else if (option == 4) {
                chooseSize(customizer);
            } else if (option == 5) {
                customizer.undo();
            } else if (option == 6) {
                return customizer.getRoll();
            } else {
                notifier.notifyObservers("INFO", "Roll removed.");
                return null;
            }
        }
    }

    private static void chooseStyle(RollCustomizer customizer) {
        if (customizer.getRoll().has("style")) {
            notifier.notifyObservers("WARNING", "You already chose a cooking style. Undo it first to change it.");
            return;
        }
        String[] names = {"Tempura", "Baked", "Aburi"};
        double[] prices = {1.50, 2.00, 1.80};
        int choice = showOptions(names, prices);
        if (choice <= names.length) {
            customizer.addCustomization(new CookingStyleDecorator(customizer.getRoll(), names[choice - 1], prices[choice - 1]));
        }
    }

    private static void chooseSauce(RollCustomizer customizer) {
        if (customizer.getRoll().has("sauce")) {
            notifier.notifyObservers("WARNING", "You already chose a sauce. Undo it first to change it.");
            return;
        }
        String[] names = {"Spicy mayo", "Teriyaki", "Eel sauce"};
        double[] prices = {0.50, 0.50, 0.60};
        int choice = showOptions(names, prices);
        if (choice <= names.length) {
            customizer.addCustomization(new SauceDecorator(customizer.getRoll(), names[choice - 1], prices[choice - 1]));
        }
    }

    private static void chooseTopping(RollCustomizer customizer) {
        String[] names = {"Avocado", "Cream cheese", "Tobiko", "Sesame"};
        double[] prices = {1.00, 1.20, 1.80, 0.30};
        int choice = showOptions(names, prices);
        if (choice <= names.length) {
            String name = names[choice - 1];
            if (customizer.getRoll().hasExtra(name)) {
                notifier.notifyObservers("WARNING", name + " is already added.");
            } else {
                customizer.addCustomization(new ToppingDecorator(customizer.getRoll(), name, prices[choice - 1]));
            }
        }
    }

    private static void chooseSize(RollCustomizer customizer) {
        if (customizer.getRoll().has("size")) {
            notifier.notifyObservers("WARNING", "You already chose a size. Undo it first to change it.");
            return;
        }
        String[] names = {"Large (12 pcs)", "Party (16 pcs)"};
        double[] prices = {4.00, 7.50};
        int choice = showOptions(names, prices);
        if (choice <= names.length) {
            customizer.addCustomization(new SizeDecorator(customizer.getRoll(), names[choice - 1], prices[choice - 1]));
        }
    }

    private static int showOptions(String[] names, double[] prices) {
        for (int i = 0; i < names.length; i++) {
            System.out.println((i + 1) + ". " + names[i] + " (+$" + String.format("%.2f", prices[i]) + ")");
        }
        System.out.println((names.length + 1) + ". Back");
        return readNumber(1, names.length + 1);
    }

    private static boolean pay(Order order) {
        System.out.println("\nTotal to pay: $" + String.format("%.2f", order.getTotal()));
        System.out.println("1. Cash");
        System.out.println("2. Card");
        System.out.println("3. Mobile wallet");
        System.out.println("4. Back");
        int choice = readNumber(1, 4);

        PaymentStrategy payment;
        if (choice == 1) {
            payment = new CashPayment();
        } else if (choice == 2) {
            payment = new CardPayment();
        } else if (choice == 3) {
            payment = new MobileWalletPayment();
        } else {
            return false;
        }

        boolean success = payment.pay(order.getTotal(), sc);
        if (success) {
            notifier.notifyObservers("INFO", "Payment by " + payment.getName() + " was successful.");
        } else {
            notifier.notifyObservers("WARNING", "Payment failed. Please try again.");
        }
        return success;
    }

    private static void showHistory() {
        System.out.println("\n----- Order history -----");
        if (manager.getOrders().isEmpty()) {
            System.out.println("No orders yet.");
            return;
        }
        for (Order order : manager.getOrders()) {
            System.out.println("Order #" + order.getId() + " | " + order.getStatus() + " | "
                    + order.getRolls().size() + " roll(s) | $" + String.format("%.2f", order.getTotal()));
        }
    }
}
