import java.util.ArrayList;
import java.util.List;

public class SalesSystemApp {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE VENTAS ===");

        // Crear controlador
        SalesController controller = new SalesController();

        // Crear productos
        Product laptop = new Product("Laptop ASUS", "Laptop para oficina", 3000.0, 10, "Electrónicos");
        Product mouse = new Product("Mouse Logitech", "Mouse inalámbrico", 520.0, 50, "Perifericos");

        // Crear cliente
        Customer customer = new Customer("Jeix Lopez", "asd@email.com", "999888777", "Piura, Perú", com.salesystem.enums.CustomerType.PREMIUM);

        // Crear items de venta
        List<SaleItem> items = new ArrayList<>();
        items.add(new SaleItem(laptop, 1));
        items.add(new SaleItem(mouse, 2));

        // Crear venta
        Sale sale = controller.createSale(customer, items);

        System.out.println("\n=== DETALLES DE LA VENTA ===");
        System.out.println("Cliente: " + sale.getCustomer().getName());
        System.out.println("Subtotal: s." + sale.getSubtotal());
        System.out.println("Descuento: s." + sale.getDiscount());
        System.out.println("Impuestos: s." + sale.getTax());
        System.out.println("Total: s." + sale.getTotal());

        // Procesar venta
        System.out.println("\n=== PROCESANDO VENTA ===");
        boolean success = controller.processSale(sale);

        if (success) {
            System.out.println("Venta procesada exitosamente!");
            System.out.println("Estado: " + sale.getStatus());

            // Generar reporte
            System.out.println("\n=== REPORTE DE VENTA ===");
            String report = controller.generateSaleReport(sale);
            System.out.println(report);
        } else {
            System.out.println("Error al procesar la venta");
        }
    }
}