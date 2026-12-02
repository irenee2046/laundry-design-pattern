public class AdminNotifier implements OrderObserver {
    @Override
    public void update(String customerName, String status) {
        System.out.println("  [Notifikasi Admin] Pesanan " + customerName
                + " tercatat dengan status: " + status);
    }
}