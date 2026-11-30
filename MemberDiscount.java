public class MemberDiscount implements DiscountStrategy {
    @Override
    public double calculateDiscount(double subtotal) { return subtotal * 0.10; }

    @Override
    public String getName() { return "Diskon member 10%"; }
}
