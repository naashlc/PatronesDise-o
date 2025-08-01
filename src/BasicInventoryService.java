public class BasicInventoryService implements InventoryService {
    @Override
    public void updateStock(Product product, int quantity) {
        int newStock = product.getStock() - quantity;
        product.setStock(newStock);
        System.out.println("Stock actualizado para " + product.getName() + ": " + newStock);
    }

    @Override
    public boolean checkStock(Product product, int quantity) {
        return product.getStock() >= quantity;
    }
}