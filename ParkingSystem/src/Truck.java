public class Truck extends Vehicle {
    private static final double SERVICE_FEE = 2.0;

    public Truck(String plateNumber, String ownerName) {
        super(plateNumber, ownerName);
    }

    @Override
    public double getRatePerHour() { return 6.0; }

    @Override
    public String getType() { return "Truck"; }

    /** Trucks pay an extra flat service fee (method overriding). */
    @Override
    public double calculateFee(int hours) {
        return super.calculateFee(hours) + SERVICE_FEE;
    }
}
