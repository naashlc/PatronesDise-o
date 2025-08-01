public class StripeAdapter implements PaymentProcessor {
    private StripePaymentProcessor stripe;

    public StripeAdapter(StripePaymentProcessor stripe) {
        this.stripe = stripe;
    }

    @Override
    public PaymentResult processPayment(double amount, String paymentMethod) {
        String result = stripe.charge(amount, paymentMethod);
        boolean success = result != null && result.startsWith("payment_");
        return new PaymentResult(success, success ? "Strip de pago exitoso" : "Stripe de pago fallo");
    }
}