public class StripePaymentProcessor {
    public String charge(double amount, String token) {
        System.out.println("Procesando pago de s." + amount + " via Stripe");
        return "payment_" + System.currentTimeMillis();
    }
}
