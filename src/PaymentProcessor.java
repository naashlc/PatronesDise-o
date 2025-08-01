public interface PaymentProcessor {
    PaymentResult processPayment(double amount, String paymentMethod);
}