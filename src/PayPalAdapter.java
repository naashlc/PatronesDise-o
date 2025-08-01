public class PayPalAdapter implements PaymentProcessor {
    private PayPalPaymentProcessor paypal;

    public PayPalAdapter(PayPalPaymentProcessor paypal) {
        this.paypal = paypal;
    }

    @Override
    public PaymentResult processPayment(double amount, String paymentMethod) {
        boolean success = paypal.makePayment(amount, paymentMethod);
        return new PaymentResult(success, success ? "Pago con PayPal exitoso" : "El pago de PayPal falló");
    }
}