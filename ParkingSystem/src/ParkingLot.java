import java.util.ArrayList;

/** Manages all spots and the income of the parking lot. */
public class ParkingLot {
    private ArrayList<ParkingSpot> spots = new ArrayList<>();
    private double totalIncome = 0;

    public ParkingLot(int capacity) {
        for (int i = 1; i <= capacity; i++) {
            spots.add(new ParkingSpot(i));
        }
    }

    public ArrayList<ParkingSpot> getSpots() { return spots; }
    public double getTotalIncome() { return totalIncome; }

    /** Parks a vehicle in the first free spot and returns the spot number. */
    public int parkVehicle(Vehicle v) throws ParkingException {
        for (ParkingSpot s : spots) {
            if (!s.isFree() && s.getVehicle().getPlateNumber().equalsIgnoreCase(v.getPlateNumber())) {
                throw new ParkingException("Vehicle " + v.getPlateNumber() + " is already parked.");
            }
        }
        for (ParkingSpot s : spots) {
            if (s.isFree()) {
                s.park(v);
                return s.getNumber();
            }
        }
        throw new ParkingException("The parking lot is full.");
    }

    /** Removes a vehicle and returns the fee it must pay. */
    public double removeVehicle(String plate, int hours) throws ParkingException {
        for (ParkingSpot s : spots) {
            if (!s.isFree() && s.getVehicle().getPlateNumber().equalsIgnoreCase(plate)) {
                double fee = s.getVehicle().calculateFee(hours);
                s.clear();
                totalIncome += fee;
                return fee;
            }
        }
        throw new ParkingException("No vehicle with plate " + plate + " found.");
    }

    public int countFreeSpots() {
        int count = 0;
        for (ParkingSpot s : spots) {
            if (s.isFree()) count++;
        }
        return count;
    }
}
