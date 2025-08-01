public class EmailNotification implements Notification {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Enviando email a " + recipient + ": " + message);
    }
}