public abstract class SaleServiceDecorator extends SaleService {
    protected SaleService saleService;

    public SaleServiceDecorator(SaleService saleService) {
        this.saleService = saleService;
    }

    @Override
    public void processSale(Sale sale) {
        saleService.processSale(sale);
    }
}