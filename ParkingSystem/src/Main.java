import java.util.Scanner;

/** Console menu for the Parking Lot Management System. */
public class Main {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(5);
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n===== PARKING LOT MENU =====");
            System.out.println("1. Park a vehicle");
            System.out.println("2. Remove a vehicle (pay fee)");
            System.out.println("3. Show all spots");
            System.out.println("4. Show free spots count");
            System.out.println("5. Show total income");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
                switch (choice) {
                    case 1:
                        System.out.print("Type (1=Car, 2=Motorcycle, 3=Truck): ");
                        int type = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Plate number: ");
                        String plate = sc.nextLine().trim();
                        System.out.print("Owner name: ");
                        String owner = sc.nextLine().trim();
                        Vehicle v;
                        if (type == 1) v = new Car(plate, owner);
                        else if (type == 2) v = new Motorcycle(plate, owner);
                        else if (type == 3) v = new Truck(plate, owner);
                        else {
                            System.out.println("Invalid vehicle type.");
                            break;
                        }
                        int spot = lot.parkVehicle(v);
                        System.out.println(v + " parked at spot " + spot + ".");
                        break;
                    case 2:
                        System.out.print("Plate number: ");
                        String p = sc.nextLine().trim();
                        System.out.print("Hours parked: ");
                        int hours = Integer.parseInt(sc.nextLine().trim());
                        double fee = lot.removeVehicle(p, hours);
                        System.out.printf("Vehicle removed. Fee to pay: %.2f EUR%n", fee);
                        break;
                    case 3:
                        for (ParkingSpot s : lot.getSpots()) System.out.println(s);
                        break;
                    case 4:
                        System.out.println("Free spots: " + lot.countFreeSpots()
                                + " of " + lot.getSpots().size());
                        break;
                    case 5:
                        System.out.printf("Total income: %.2f EUR%n", lot.getTotalIncome());
                        break;
                    case 0:
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (ParkingException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error: please enter a valid number.");
                choice = -1;
            }
        }
        sc.close();
    }
}
