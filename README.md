# Sushi Roll Shop — Console Ordering Application

**Module:** Object Oriented Programming (5COSC018C) — Assessment 2  
**Group Members (Student IDs):** `00023271`, `00019826`

---

## 1. Chosen Product Type
**Sushi Rolls.** Customers can choose from five base sushi rolls, apply multiple customizations, add several rolls to an order, apply promo codes, and complete payment through a simulated checkout.

The UML class diagram is located in `src/resources/class_diagram_23271.png`.

---

## 2. Main Features
- **Roll Selection:** Choose from California Roll, Philadelphia Roll, Dragon Roll, Spicy Tuna Roll, or Veggie Roll.
- **Customizations:** Customize each roll with cooking style, sauce, toppings, and size, with automatic price updates.
- **Real-Time Notifications:** The user receives a notification after selecting a roll, applying or undoing a customization, applying a promo code, or placing/cancelling an order. The kitchen display is also notified when an order is placed.
- **Undo Last Customization:** Step-by-step undo restores the previous state of the roll being customized.
- **Mutually Exclusive Customizations:** Only one cooking style, one sauce, and one size can be applied per roll (the user must undo before changing). Duplicate toppings are also prevented.
- **Multiple Rolls & Order History:** Add multiple rolls to a single order, place multiple sequential orders in one session, and view the complete order history.
- **Promo Codes:** Supports `SUSHI10` (10% discount) and `STUDENT15` (15% discount).
- **Payment Imitation:** Supports Cash (with change calculation), Card (16-digit validation), and Mobile Wallet (phone number validation + simulated SMS verification code).
- **Safe Input Handling:** All user inputs are validated so invalid entries never crash the application.

---

## 3. Design Patterns Used

### Creational Patterns: Factory and Singleton
- **Factory (`SushiRollFactory`):** Creates concrete `SushiRoll` objects based on the user's menu selection. This decouples `Main` from concrete roll constructors and makes adding new roll types easy in a single place.
- **Singleton (`OrderManager`):** Ensures that only one instance manages order numbering and stores the order history throughout the application lifecycle, preventing duplicate order IDs.

### Structural Pattern: Decorator
- **Decorator (`RollDecorator`, `CookingStyleDecorator`, `SauceDecorator`, `SizeDecorator`, `ToppingDecorator`):** Dynamically wraps a `SushiRoll` object to add descriptions, prices, and customization tracking (`has()` / `hasExtra()`). We chose Decorator to avoid class explosion from every possible combination of roll, cooking style, sauce, size, and toppings.

### Behavioral Patterns: Command, Observer, and Strategy
- **Command (`Command`, `AddCustomizationCommand`, `RollCustomizer`):** Encapsulates each customization action along with the previous roll state and pushes it onto a history stack, enabling clean step-by-step Undo functionality.
- **Observer (`Observer`, `NotificationService`, `CustomerNotifier`, `KitchenDisplay`):** Decouples event generation from notification delivery. Customers receive real-time order updates and warnings, while the kitchen display receives new order alerts when checkout succeeds.
- **Strategy (`PaymentStrategy`, `CashPayment`, `CardPayment`, `MobileWalletPayment`):** Encapsulates each payment method in its own class behind a shared `pay()` interface, allowing the checkout process to switch payment methods dynamically.

---

## 4. OOP Principles Applied
- **Encapsulation:** Fields are declared `private` (or `protected` in `RollDecorator`) and accessed via controlled public methods. `Order.getRolls()` and `OrderManager.getOrders()` return unmodifiable lists (`Collections.unmodifiableList`) to protect internal collections.
- **Inheritance:** All five concrete sushi roll classes and `RollDecorator` extend `SushiRoll`; all four concrete decorators extend `RollDecorator` and inherit shared `has()` and `hasExtra()` delegation logic.
- **Abstraction:** `SushiRoll` and `RollDecorator` are abstract classes, while `Command`, `Observer`, and `PaymentStrategy` are interfaces defining clear contracts.
- **Polymorphism:** `SushiRoll` references dynamically invoke overridden `getDescription()`, `getPrice()`, `has()`, and `hasExtra()` methods. Similarly, `Command`, `Observer`, and `PaymentStrategy` references execute type-specific behavior at runtime.

---

## 5. Git Log Usernames & Student IDs
*(To be matched with Git log screenshots in `src/resources/git_log_23271_1.png` and `src/resources/git_log_23271_2.png`)*

| Git Username | Student ID | Primary Responsibilities |
| :--- | :--- | :--- |
| `c1pheron` | `00023271` | `SushiRoll` hierarchy, `SushiRollFactory`, Decorator pattern (`RollDecorator` + 4 decorators), `Order`, `OrderManager` (Singleton), UML Class Diagram |
| `salohiddin55` | `00019826` | Command pattern (`Command`, `AddCustomizationCommand`, `RollCustomizer`), Observer pattern (`Observer`, `NotificationService`, `CustomerNotifier`, `KitchenDisplay`), Strategy pattern (`PaymentStrategy` + 3 payment classes), `Main` console flow & README |

---

## 6. How to Run & Additional Notes
1. Open the `SushiOrderApp` folder in **IntelliJ IDEA** (JDK 17 or higher).
2. Open `src/Main.java` and run `public static void main(String[] args)`.
3. Follow the numbered prompts in the console.

**Notes & Assumptions:**
- All prices are displayed in USD (`$`) formatted to two decimal places.
- Payment processing (Card, Cash, Mobile Wallet SMS code) is a console simulation for demonstration purposes; no real financial transaction or SMS transmission occurs.
- Valid promo codes for testing are `SUSHI10` (10% off) and `STUDENT15` (15% off).
