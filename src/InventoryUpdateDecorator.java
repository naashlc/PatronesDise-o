public class InventoryUpdateDecorator extends SaleServiceDecorator {
    private InventoryService inventoryService;

    public InventoryUpdateDecorator(SaleService saleService, InventoryService inventoryService) {
        super(saleService);
        this.inventoryService = inventoryService;
    }

    @Override
    public void processSale(Sale sale) {
        super.processSale(sale);
        for (SaleItem item : sale.getItems()) {
            inventoryService.updateStock(item.getProduct(), item.getQuantity());
        }
    }
}
