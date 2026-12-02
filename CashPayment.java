public class CashPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Pembayaran tunai (cash) diterima: Rp" + String.format("%.0f", amount));
    }

    @Override
    public String getName() { return "Cash"; }
}