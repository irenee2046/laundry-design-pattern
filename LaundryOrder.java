import java.util.ArrayList;
import java.util.List;

public class LaundryOrder {
    private String customerName;
    private LaundryService service;
    private double weightKg;
    private DiscountStrategy discountStrategy;
    private String status;
    private List<OrderObserver> observers = new ArrayList<>();

    public LaundryOrder(String customerName, LaundryService service,
                        double weightKg, DiscountStrategy discountStrategy) {
        this.customerName = customerName;
        this.service = service;
        this.weightKg = weightKg;
        this.discountStrategy = discountStrategy;
    }

    public double getSubtotal() {
        return service.getPricePerKg() * weightKg;
    }

    public double getDiscount() {
        return discountStrategy.calculateDiscount(getSubtotal());
    }

    public double getTotal() {
        return getSubtotal() - getDiscount();
    }

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void setStatus(String status) {
        this.status = status;
        System.out.println("Status pesanan: " + status);
        notifyObservers();
    }

    private void notifyObservers() {
        for (OrderObserver observer : observers) {
            observer.update(customerName, status);
        }
    }

    public String getCustomerName() { return customerName; }
    public LaundryService getService() { return service; }
    public double getWeightKg() { return weightKg; }
    public DiscountStrategy getDiscountStrategy() { return discountStrategy; }
}