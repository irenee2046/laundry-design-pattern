import java.util.ArrayList;
import java.util.List;

public class LaundryFacade {
    private static final String[] ALUR_STATUS = {"DITERIMA", "DICUCI", "SELESAI", "DIAMBIL"};
    private List<LaundryOrder> orders = new ArrayList<>();

    public LaundryOrder receiveLaundry(String customerName, String serviceType,
                                       double weightKg, DiscountStrategy discount) {
        // Factory: buat layanan
        LaundryService service = LaundryServiceFactory.createService(serviceType);

        // Buat pesanan (Strategy dipakai untuk diskon)
        LaundryOrder order = new LaundryOrder(customerName, service, weightKg, discount);

        // Observer: daftarkan penerima notifikasi
        order.addObserver(new CustomerNotifier());
        order.addObserver(new CashierNotifier());
        order.addObserver(new AdminNotifier());

        orders.add(order);
        order.setStatus("DITERIMA");
        return order;
    }

    public boolean advanceStatus(LaundryOrder order) {
        if (order.getStatus().equals("DIBATALKAN")) {
            System.out.println("Pesanan sudah dibatalkan, status tidak bisa dilanjutkan.");
            return false;
        }
        int index = 0;
        for (int i = 0; i < ALUR_STATUS.length; i++) {
            if (ALUR_STATUS[i].equals(order.getStatus())) {
                index = i;
            }
        }
        if (index == ALUR_STATUS.length - 1) {
            System.out.println("Pesanan sudah berstatus DIAMBIL.");
            return false;
        }
        String next = ALUR_STATUS[index + 1];
        if (next.equals("DIAMBIL") && !order.isPaid()) {
            System.out.println("Pesanan belum lunas. Bayar dulu sebelum cucian diambil.");
            return false;
        }
        order.setStatus(next);
        return true;
    }

    // Strategy: metode pembayaran dipilih dari luar
    public void payOrder(LaundryOrder order, PaymentStrategy payment) {
        if (order.getStatus().equals("DIBATALKAN")) {
            System.out.println("Pesanan sudah dibatalkan, tidak bisa dibayar.");
            return;
        }
        if (order.isPaid()) {
            System.out.println("Pesanan ini sudah lunas.");
            return;
        }
        payment.pay(order.getTotal());
        order.markPaid(payment.getName());
        System.out.println("Status pembayaran: LUNAS");
    }

    public boolean cancelOrder(LaundryOrder order) {
        if (order.getStatus().equals("DIBATALKAN")) {
            System.out.println("Pesanan sudah dibatalkan sebelumnya.");
            return false;
        }
        if (order.getStatus().equals("DIAMBIL")) {
            System.out.println("Cucian sudah diambil, pesanan tidak bisa dibatalkan.");
            return false;
        }
        if (order.isPaid()) {
            System.out.println("Catatan: pesanan sudah lunas, pengembalian dana diproses manual.");
        }
        order.setStatus("DIBATALKAN");
        return true;
    }

    public LaundryOrder findOrder(int id) {
        for (LaundryOrder order : orders) {
            if (order.getId() == id) {
                return order;
            }
        }
        return null;
    }

    public List<LaundryOrder> getOrders() {
        return orders;
    }

    public void printOrder(LaundryOrder order) {
        System.out.println("--------------------------------");
        System.out.println("ID pesanan : " + order.getId());
        System.out.println("Pelanggan  : " + order.getCustomerName());
        System.out.println("Layanan    : " + order.getService().getName()
                + " (Rp" + String.format("%.0f", order.getService().getPricePerKg()) + "/kg)");
        System.out.println("Berat      : " + order.getWeightKg() + " kg");
        System.out.println("Subtotal   : Rp" + String.format("%.0f", order.getSubtotal()));
        System.out.println("Diskon     : " + order.getDiscountStrategy().getName()
                + " (-Rp" + String.format("%.0f", order.getDiscount()) + ")");
        System.out.println("TOTAL      : Rp" + String.format("%.0f", order.getTotal()));
        System.out.println("Pembayaran : " + (order.isPaid()
                ? "LUNAS (" + order.getPaymentMethod() + ")" : "BELUM LUNAS"));
        System.out.println("Status     : " + order.getStatus());
        System.out.println("--------------------------------");
    }
}