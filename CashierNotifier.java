public class CashierNotifier implements OrderObserver {
    @Override
    public void update(String customerName, String status) {
        System.out.println("  [Notifikasi Kasir] Pesanan " + customerName
                + " berubah ke status: " + status);
    }
}