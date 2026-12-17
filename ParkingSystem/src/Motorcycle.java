public class Motorcycle extends Vehicle {
    public Motorcycle(String plateNumber, String ownerName) {
        super(plateNumber, ownerName);
    }

    @Override
    public double getRatePerHour() { return 1.5; }

    @Override
    public String getType() { return "Motorcycle"; }
}
