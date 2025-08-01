public class BasicSaleService extends SaleService {
    @Override
    public void processSale(Sale sale) {
        System.out.println("Procesando venta básica ID: " + sale.getId());
        sale.setStatus(SaleStatus.CONFIRMADO);
    }
}