public class CustomerNotifier implements Observer {

    @Override
    public void update(String event, String message) {
        if (event.equals("WARNING")) {
            System.out.println("[WARNING] " + message);
        } else if (!event.equals("ORDER_PLACED")) {
            System.out.println("[NOTIFICATION] " + message);
        }
    }
}
