public class CustomerNotifier implements OrderObserver {
    @Override
    public void update(String customerName, String status) {
        System.out.println("  [Notifikasi Pelanggan] " + customerName
                + ", cucian Anda sekarang: " + status);
    }
}