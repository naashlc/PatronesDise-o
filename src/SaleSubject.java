import java.util.ArrayList;
import java.util.List;

public class SaleSubject {
    private List<SaleObserver> observers = new ArrayList<>();

    public void addObserver(SaleObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(SaleObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(Sale sale, String event) {
        for (SaleObserver observer : observers) {
            switch (event) {
                case "CREADO":
                    observer.onSaleCreated(sale);
                    break;
                case "COMPLETADO":
                    observer.onSaleCompleted(sale);
                    break;
                case "CANCELADO":
                    observer.onSaleCancelled(sale);
                    break;
            }
        }
    }
}