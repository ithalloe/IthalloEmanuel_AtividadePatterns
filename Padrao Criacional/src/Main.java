public class Main {
    public static void main(String[] args) {
        String message = "Bem-vindo ao sistema!";

        // Cada service recebe uma factory diferente — polimorfismo em ação
        NotificationService emailService = new NotificationService(new EmailNotificationFactory());
        NotificationService smsService   = new NotificationService(new SMSNotificationFactory());
        NotificationService pushService  = new NotificationService(new PushNotificationFactory());

        emailService.notify(message);
        smsService.notify(message);
        pushService.notify(message);
    }
}
