public class Main {
    public static void main(String[] args) {
        LaundryFacade facade = new LaundryFacade();

        // Skenario 1: Cuci + Setrika, 5 kg, member
        facade.receiveLaundry("Andi", "setrika", 5, new MemberDiscount());

        System.out.println();

        // Skenario 2: Dry Clean, 3 kg, promo
        facade.receiveLaundry("Budi", "dryclean", 3, new PromoDiscount());
    }
}