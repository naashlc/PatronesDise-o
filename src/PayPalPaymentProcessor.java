public class PayPalPaymentProcessor {
    public boolean makePayment(double amount, String account) {
        System.out.println("Procesando pago de s." + amount + " via PayPal");
        return true;
    }
}
