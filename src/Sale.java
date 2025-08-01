import java.util.ArrayList;
import java.util.List;

public class Sale extends BaseEntity {
    private Customer customer;
    private List<SaleItem> items;
    private double subtotal;
    private double discount;
    private double tax;
    private double total;
    private SaleStatus status;

    public Sale(Customer customer) {
        super();
        this.customer = customer;
        this.items = new ArrayList<>();
        this.status = SaleStatus.PENDIENTE;
    }

    public void addItem(SaleItem item) {
        items.add(item);
        calculateTotal();
    }

    private void calculateTotal() {
        subtotal = items.stream().mapToDouble(SaleItem::getSubtotal).sum();
        tax = subtotal * 0.18; // 18% tax
        total = subtotal + tax - discount;
    }

    // Getters y setters
    public Customer getCustomer() { return customer; }
    public List<SaleItem> getItems() { return items; }
    public double getSubtotal() { return subtotal; }
    public double getDiscount() { return discount; }
    public void setDiscount(double discount) {
        this.discount = discount;
        calculateTotal();
    }
    public double getTax() { return tax; }
    public double getTotal() { return total; }
    public SaleStatus getStatus() { return status; }
    public void setStatus(SaleStatus status) { this.status = status; }
}
