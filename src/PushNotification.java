public class PushNotification implements Notification {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Enviando notificación push a " + recipient + ": " + message);
    }
}