public class NoDiscount implements DiscountStrategy {
    @Override
    public double calculateDiscount(double subtotal) { return 0; }

    @Override
    public String getName() { return "Tanpa diskon"; }
}