public class SaleReportBuilder {
    private Sale sale;
    private boolean includeCustomerDetails;
    private boolean includeItemDetails;
    private boolean includeTaxDetails;
    private String format;

    public SaleReportBuilder(Sale sale) {
        this.sale = sale;
        this.format = "PDF";
    }

    public SaleReportBuilder withCustomerDetails() {
        this.includeCustomerDetails = true;
        return this;
    }

    public SaleReportBuilder withItemDetails() {
        this.includeItemDetails = true;
        return this;
    }

    public SaleReportBuilder withTaxDetails() {
        this.includeTaxDetails = true;
        return this;
    }

    public SaleReportBuilder format(String format) {
        this.format = format;
        return this;
    }

    public SaleReport build() {
        return new SaleReport(sale, includeCustomerDetails, includeItemDetails,
                includeTaxDetails, format);
    }
}