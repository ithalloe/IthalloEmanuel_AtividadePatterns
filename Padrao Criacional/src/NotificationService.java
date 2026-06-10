public class NotificationService {
    private final NotificationFactory factory;

    public NotificationService(NotificationFactory factory) {
        this.factory = factory;
    }

    public void notify(String message) {
        // Cria a notificação via factory — sem uso direto de "new" no cliente
        Notification notification = factory.createNotification();
        notification.send(message);
    }
}
