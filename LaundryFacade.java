public class LaundryFacade {
    public void receiveLaundry(String customerName, String serviceType,
                               double weightKg, DiscountStrategy discount) {
        System.out.println("=== PESANAN LAUNDRY ===");

        // Factory: buat layanan
        LaundryService service = LaundryServiceFactory.createService(serviceType);

        // Buat pesanan (Strategy dipakai untuk diskon)
        LaundryOrder order = new LaundryOrder(customerName, service, weightKg, discount);

        // Observer: daftarkan penerima notifikasi
        order.addObserver(new CustomerNotifier());
        order.addObserver(new CashierNotifier());

        System.out.println("Pelanggan : " + customerName);
        System.out.println("Layanan   : " + service.getName()
                + " (Rp" + String.format("%.0f", service.getPricePerKg()) + "/kg)");
        System.out.println("Berat     : " + weightKg + " kg");
        System.out.println("Subtotal  : Rp" + String.format("%.0f", order.getSubtotal()));
        System.out.println("Diskon    : " + discount.getName()
                + " (-Rp" + String.format("%.0f", order.getDiscount()) + ")");
        System.out.println("TOTAL     : Rp" + String.format("%.0f", order.getTotal()));
        System.out.println();

        // Alur status
        order.setStatus("DITERIMA");
        order.setStatus("DICUCI");
        order.setStatus("SELESAI");
        order.setStatus("DIAMBIL");
    }
}