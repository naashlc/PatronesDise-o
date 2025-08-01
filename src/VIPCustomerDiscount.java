public class VIPCustomerDiscount implements DiscountStrategy {
    @Override
    public double calculateDiscount(Sale sale) {
        return sale.getSubtotal() * 0.15; // 15% descuento
    }
}
