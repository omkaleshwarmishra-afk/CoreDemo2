package in.omkaleshvar;

import in.omkaleshvar.notification.EmailService;
import in.omkaleshvar.notification.NotificationService;

public class OrderService {

    NotificationService notification ;

    public OrderService(NotificationService notification) {
        this.notification = notification;
    }

    public void placeOrder() {
        System.out.println("Order Placed");
        // business logic
        notification.sendNotification();
    }
}
