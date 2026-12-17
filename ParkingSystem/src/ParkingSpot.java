/** One numbered parking space. */
public class ParkingSpot {
    private int number;
    private Vehicle vehicle;   // null means the spot is free

    public ParkingSpot(int number) {
        this.number = number;
    }

    public int getNumber() { return number; }
    public Vehicle getVehicle() { return vehicle; }
    public boolean isFree() { return vehicle == null; }

    public void park(Vehicle v) { vehicle = v; }
    public void clear() { vehicle = null; }

    @Override
    public String toString() {
        return "Spot " + number + ": " + (isFree() ? "Free" : vehicle.toString());
    }
}
