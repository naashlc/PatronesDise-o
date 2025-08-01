public class EmailNotificationService implements NotificationService {
    @Override
    public void sendNotification(String recipient, String subject, String message) {
        System.out.println("Enviando email a: " + recipient);
        System.out.println("Asunto: " + subject);
        System.out.println("Mensaje: " + message);
    }
}