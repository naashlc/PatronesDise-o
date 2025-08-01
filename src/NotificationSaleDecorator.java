public class NotificationSaleDecorator extends SaleServiceDecorator {
    private NotificationService notificationService;

    public NotificationSaleDecorator(SaleService saleService, NotificationService notificationService) {
        super(saleService);
        this.notificationService = notificationService;
    }

    @Override
    public void processSale(Sale sale) {
        super.processSale(sale);
        notificationService.sendNotification(
                sale.getCustomer().getEmail(),
                "Venta confirmada",
                "Su venta ha sido confirmada exitosamente"
        );
    }
}