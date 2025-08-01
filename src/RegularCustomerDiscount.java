public class RegularCustomerDiscount implements DiscountStrategy {
    @Override
    public double calculateDiscount(Sale sale) {
        return sale.getSubtotal() * 0.05; // 5% descuento
    }
}