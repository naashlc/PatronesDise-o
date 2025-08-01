public class SaleItem {
    private Product product;
    private int quantity;
    private double unitPrice;
    private double subtotal;

    public SaleItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
        this.unitPrice = product.getPrice();
        this.subtotal = quantity * unitPrice;
    }

    // Getters y setters
    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
        this.subtotal = quantity * unitPrice;
    }
    public double getUnitPrice() { return unitPrice; }
    public double getSubtotal() { return subtotal; }
}
