public class SaleReport {
    private Sale sale;
    private boolean includeCustomerDetails;
    private boolean includeItemDetails;
    private boolean includeTaxDetails;
    private String format;

    public SaleReport(Sale sale, boolean includeCustomerDetails, boolean includeItemDetails,
                        boolean includeTaxDetails, String format) {
        this.sale = sale;
        this.includeCustomerDetails = includeCustomerDetails;
        this.includeItemDetails = includeItemDetails;
        this.includeTaxDetails = includeTaxDetails;
        this.format = format;
    }

    public String generate() {
        StringBuilder report = new StringBuilder();
        report.append("ID: ").append(sale.getId()).append("\n");
        report.append("Fecha: ").append(sale.getCreatedAt()).append("\n");

        if (includeCustomerDetails) {
            report.append("Cliente: ").append(sale.getCustomer().getName()).append("\n");
            report.append("Email: ").append(sale.getCustomer().getEmail()).append("\n");
        }

        if (includeItemDetails) {
            report.append("\n--- ITEMS ---\n");
            for (SaleItem item : sale.getItems()) {
                report.append(item.getProduct().getName())
                        .append(" x").append(item.getQuantity())
                        .append(" = s.").append(item.getSubtotal()).append("\n");
            }
        }

        report.append("\nSubtotal: s.").append(sale.getSubtotal()).append("\n");
        report.append("Descuento: s.").append(sale.getDiscount()).append("\n");

        if (includeTaxDetails) {
            report.append("Impuestos: s.").append(sale.getTax()).append("\n");
        }

        report.append("TOTAL: s.").append(sale.getTotal()).append("\n");

        return report.toString();
    }
}