public interface InventoryService {
    void updateStock(Product product, int quantity);
    boolean checkStock(Product product, int quantity);
}