import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LaundryFacade facade = new LaundryFacade();
        boolean running = true;

        while (running) {
            System.out.println("\n=== SISTEM LAUNDRY KILOAN ===");
            System.out.println("1. Tambah pesanan");
            System.out.println("2. Lihat semua pesanan");
            System.out.println("3. Lanjutkan status pesanan");
            System.out.println("4. Bayar pesanan");
            System.out.println("5. Batalkan pesanan");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");

            switch (sc.nextLine().trim()) {
                case "1": tambahPesanan(sc, facade); break;
                case "2": lihatPesanan(facade); break;
                case "3": lanjutkanStatus(sc, facade); break;
                case "4": bayarPesanan(sc, facade); break;
                case "5": batalkanPesanan(sc, facade); break;
                case "6": running = false; break;
                default: System.out.println("Menu tidak valid.");
            }
        }
        System.out.println("Terima kasih.");
        sc.close();
    }

    private static void tambahPesanan(Scanner sc, LaundryFacade facade) {
        System.out.print("Nama pelanggan : ");
        String nama = sc.nextLine().trim();
        if (nama.isEmpty()) {
            System.out.println("Nama tidak boleh kosong.");
            return;
        }

        System.out.println("Layanan: 1. Cuci Biasa (Rp5000/kg)  2. Cuci + Setrika (Rp8000/kg)  3. Dry Clean (Rp12000/kg)");
        System.out.print("Pilih layanan  : ");
        String layanan;
        switch (sc.nextLine().trim()) {
            case "1": layanan = "biasa"; break;
            case "2": layanan = "setrika"; break;
            case "3": layanan = "dryclean"; break;
            default:
                System.out.println("Pilihan layanan tidak valid.");
                return;
        }

        System.out.print("Berat (kg)     : ");
        double berat;
        try {
            berat = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            System.out.println("Berat harus berupa angka.");
            return;
        }
        if (berat <= 0) {
            System.out.println("Berat harus lebih dari 0.");
            return;
        }

        System.out.println("Diskon: 1. Tanpa diskon  2. Member 10%  3. Promo Rp5000");
        System.out.print("Pilih diskon   : ");
        DiscountStrategy diskon;
        switch (sc.nextLine().trim()) {
            case "1": diskon = new NoDiscount(); break;
            case "2": diskon = new MemberDiscount(); break;
            case "3": diskon = new PromoDiscount(); break;
            default:
                System.out.println("Pilihan diskon tidak valid.");
                return;
        }

        System.out.println();
        LaundryOrder order = facade.receiveLaundry(nama, layanan, berat, diskon);

        System.out.print("Sudah dibayar? (y/n): ");
        if (sc.nextLine().trim().equalsIgnoreCase("y")) {
            PaymentStrategy pembayaran = pilihPembayaran(sc);
            if (pembayaran != null) {
                facade.payOrder(order, pembayaran);
            }
        }

        System.out.println("\nPesanan berhasil dicatat:");
        facade.printOrder(order);
    }

    private static PaymentStrategy pilihPembayaran(Scanner sc) {
        System.out.println("Metode: 1. Cash  2. QRIS");
        System.out.print("Pilih metode   : ");
        switch (sc.nextLine().trim()) {
            case "1": return new CashPayment();
            case "2": return new QrisPayment();
            default:
                System.out.println("Metode pembayaran tidak valid.");
                return null;
        }
    }

    private static void lihatPesanan(LaundryFacade facade) {
        List<LaundryOrder> daftar = facade.getOrders();
        if (daftar.isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return;
        }
        for (LaundryOrder order : daftar) {
            facade.printOrder(order);
        }
    }

    private static void lanjutkanStatus(Scanner sc, LaundryFacade facade) {
        LaundryOrder order = pilihPesanan(sc, facade);
        if (order != null) {
            facade.advanceStatus(order);
        }
    }

    private static void bayarPesanan(Scanner sc, LaundryFacade facade) {
        LaundryOrder order = pilihPesanan(sc, facade);
        if (order == null) {
            return;
        }
        PaymentStrategy pembayaran = pilihPembayaran(sc);
        if (pembayaran != null) {
            facade.payOrder(order, pembayaran);
        }
    }

    private static void batalkanPesanan(Scanner sc, LaundryFacade facade) {
        LaundryOrder order = pilihPesanan(sc, facade);
        if (order != null) {
            facade.cancelOrder(order);
        }
    }

    private static LaundryOrder pilihPesanan(Scanner sc, LaundryFacade facade) {
        if (facade.getOrders().isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return null;
        }
        System.out.print("Masukkan ID pesanan: ");
        try {
            int id = Integer.parseInt(sc.nextLine().trim());
            LaundryOrder order = facade.findOrder(id);
            if (order == null) {
                System.out.println("Pesanan dengan ID " + id + " tidak ditemukan.");
            }
            return order;
        } catch (NumberFormatException e) {
            System.out.println("ID harus berupa angka.");
            return null;
        }
    }
}