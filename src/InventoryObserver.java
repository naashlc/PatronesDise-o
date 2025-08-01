public class InventoryObserver implements SaleObserver {
    @Override
    public void onSaleCreated(Sale sale) {
        System.out.println("Inventario: Reservando stock para venta " + sale.getId());
    }

    @Override
    public void onSaleCompleted(Sale sale) {
        System.out.println("Inventario: Stock actualizado para venta " + sale.getId());
    }

    @Override
    public void onSaleCancelled(Sale sale) {
        System.out.println("Inventario: Liberando stock para venta " + sale.getId());
    }
}