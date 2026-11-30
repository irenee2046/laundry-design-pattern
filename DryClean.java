public class DryClean implements LaundryService {
    @Override
    public String getName() { return "Dry Clean"; }

    @Override
    public double getPricePerKg() { return 12000; }
}