public class KitchenDisplay implements Observer {

    @Override
    public void update(String event, String message) {
        if (event.equals("ORDER_PLACED")) {
            System.out.println("[KITCHEN] New order to prepare: " + message);
        }
    }
}
