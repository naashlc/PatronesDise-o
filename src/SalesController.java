import java.util.List;

public class SalesController {
    private SaleSubject saleSubject;
    private DiscountCalculator discountCalculator;
    private NotificationFactory notificationFactory;
    private PaymentProcessor paymentProcessor;
    private SaleService saleService;

    public SalesController() {
        this.saleSubject = new SaleSubject();
        this.notificationFactory = new ConcreteNotificationFactory();

        // Configurar observadores
        saleSubject.addObserver(new EmailNotificationObserver());
        saleSubject.addObserver(new InventoryObserver());

        // Configurar procesador de pagos con adapter
        this.paymentProcessor = new PayPalAdapter(new PayPalPaymentProcessor());

        // Configurar servicio de ventas con decoradores
        NotificationService notificationService = new EmailNotificationService();
        InventoryService inventoryService = new BasicInventoryService();

        this.saleService = new NotificationSaleDecorator(
                new InventoryUpdateDecorator(
                        new BasicSaleService(),
                        inventoryService
                ),
                notificationService
        );
    }

    public Sale createSale(Customer customer, List<SaleItem> items) {
        Sale sale = new Sale(customer);

        // Agregar items
        for (SaleItem item : items) {
            sale.addItem(item);
        }

        // Calcular descuento según tipo de cliente
        DiscountStrategy discountStrategy = getDiscountStrategy(customer.getType());
        discountCalculator = new DiscountCalculator(discountStrategy);
        double discount = discountCalculator.calculateDiscount(sale);
        sale.setDiscount(discount);

        // Notificar observadores
        saleSubject.notifyObservers(sale, "CREADO");

        return sale;
    }

    public boolean processSale(Sale sale) {
        // Procesar pago
        PaymentResult paymentResult = paymentProcessor.processPayment(sale.getTotal(), "credit_card");

        if (paymentResult.isSuccess()) {
            // Procesar venta con decoradores
            saleService.processSale(sale);
            sale.setStatus(SaleStatus.COMPLETADO);

            // Notificar observadores
            saleSubject.notifyObservers(sale, "COMPLETADO");

            return true;
        } else {
            sale.setStatus(SaleStatus.CANCELADO);
            saleSubject.notifyObservers(sale, "CANCELADO");
            return false;
        }
    }

    private DiscountStrategy getDiscountStrategy(com.salesystem.enums.CustomerType type) {
        switch (type) {
            case PREMIUM:
                return new PremiumCustomerDiscount();
            case VIP:
                return new VIPCustomerDiscount();
            default:
                return new RegularCustomerDiscount();
        }
    }

    public String generateSaleReport(Sale sale) {
        SaleReportBuilder builder = new SaleReportBuilder(sale);
        return builder.withCustomerDetails()
                .withItemDetails()
                .withTaxDetails()
                .format("PDF")
                .build()
                .generate();
    }
}