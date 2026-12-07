import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrderManager {

    private static OrderManager instance;
    private ArrayList<Order> orders = new ArrayList<>();
    private int nextId = 1;

    private OrderManager() {
    }

    public static OrderManager getInstance() {
        if (instance == null) {
            instance = new OrderManager();
        }
        return instance;
    }

    public Order createOrder() {
        Order order = new Order(nextId);
        nextId++;
        return order;
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public List<Order> getOrders() {
        return Collections.unmodifiableList(orders);
    }
}
