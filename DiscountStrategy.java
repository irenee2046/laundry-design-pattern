public interface DiscountStrategy {
    double calculateDiscount(double subtotal);
    String getName();
}