public class LaundryServiceFactory {
    public static LaundryService createService(String type) {
        if (type.equalsIgnoreCase("biasa")) {
            return new CuciBiasa();
        } else if (type.equalsIgnoreCase("setrika")) {
            return new CuciSetrika();
        } else if (type.equalsIgnoreCase("dryclean")) {
            return new DryClean();
        }
        throw new IllegalArgumentException("Jenis layanan tidak dikenal: " + type);
    }
}