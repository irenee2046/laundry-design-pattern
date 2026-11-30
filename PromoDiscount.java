public class PromoDiscount implements DiscountStrategy {
    @Override
    public double calculateDiscount(double subtotal) {
        return Math.min(5000, subtotal);
    }

    @Override
    public String getName() { return "Promo potongan Rp5000"; }
}