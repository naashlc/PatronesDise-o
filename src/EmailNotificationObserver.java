public class EmailNotificationObserver implements SaleObserver {
    @Override
    public void onSaleCreated(Sale sale) {
        System.out.println("Email enviado: Nueva venta creada para " + sale.getCustomer().getName());
    }

    @Override
    public void onSaleCompleted(Sale sale) {
        System.out.println("Email enviado: Venta completada para " + sale.getCustomer().getName());
    }

    @Override
    public void onSaleCancelled(Sale sale) {
        System.out.println("Email enviado: Venta cancelada para " + sale.getCustomer().getName());
    }
}