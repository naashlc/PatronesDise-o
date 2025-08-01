public class PremiumCustomerDiscount implements DiscountStrategy {
    @Override
    public double calculateDiscount(Sale sale) {
        return sale.getSubtotal() * 0.10; // 10% descuento
    }
}