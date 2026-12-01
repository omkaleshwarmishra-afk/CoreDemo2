package in.omkaleshvar.notification;

public class FakeEmailService implements NotificationService{

    @Override
    public void sendNotification() {
        System.out.println("fake email");
    }
}
