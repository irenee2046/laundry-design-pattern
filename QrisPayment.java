public class QrisPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Pembayaran melalui QRIS berhasil: Rp" + String.format("%.0f", amount));
    }

    @Override
    public String getName() { return "QRIS"; }
}