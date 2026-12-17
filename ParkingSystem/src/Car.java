public class Car extends Vehicle {
    public Car(String plateNumber, String ownerName) {
        super(plateNumber, ownerName);
    }

    @Override
    public double getRatePerHour() { return 3.0; }

    @Override
    public String getType() { return "Car"; }
}
