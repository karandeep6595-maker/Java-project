/** Abstract parent class for all vehicles. */
public abstract class Vehicle implements Payable {
    private String plateNumber;   // encapsulation
    private String ownerName;

    public Vehicle(String plateNumber, String ownerName) {
        this.plateNumber = plateNumber;
        this.ownerName = ownerName;
    }

    public String getPlateNumber() { return plateNumber; }
    public String getOwnerName() { return ownerName; }

    /** Each vehicle type has its own hourly rate (polymorphism). */
    public abstract double getRatePerHour();

    /** Each vehicle type has a name. */
    public abstract String getType();

    @Override
    public double calculateFee(int hours) {
        if (hours < 1) hours = 1;   // minimum 1 hour
        return hours * getRatePerHour();
    }

    @Override
    public String toString() {
        return getType() + " " + plateNumber + " (owner: " + ownerName + ")";
    }
}
