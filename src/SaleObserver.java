public interface SaleObserver {
    void onSaleCreated(Sale sale);
    void onSaleCompleted(Sale sale);
    void onSaleCancelled(Sale sale);
}
