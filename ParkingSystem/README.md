# Parking Lot Management System (Java, Console)

A simple console application that manages a parking lot: parking vehicles,
calculating fees, and tracking income. Built to demonstrate core
Object-Oriented Programming (OOP) principles in Java.

## Features
- Park cars, motorcycles and trucks in the first free spot
- Remove a vehicle and calculate the fee by hours parked
- View all spots, free spot count and total income
- Error handling (lot full, duplicate plate, unknown plate, invalid input)

## Fee Rates
| Vehicle | Rate per hour | Extra |
|---|---|---|
| Car | 3.00 EUR | - |
| Motorcycle | 1.50 EUR | - |
| Truck | 6.00 EUR | +2.00 EUR service fee |

Minimum charge is 1 hour.

## OOP Concepts Used
| Concept | Where |
|---|---|
| Encapsulation | Private fields + getters in `Vehicle`, `ParkingSpot`, `ParkingLot` |
| Inheritance | `Car`, `Motorcycle`, `Truck` extend `Vehicle` |
| Abstraction | Abstract class `Vehicle` (`getRatePerHour()`, `getType()`) |
| Polymorphism | Each subclass defines its own rate; `Truck` overrides `calculateFee()` |
| Interface | `Payable` implemented by `Vehicle` |
| Exceptions | `ParkingException` for rule violations |
| Collections | `ArrayList<ParkingSpot>` in `ParkingLot` |

## Class Diagram (simplified)
```
<<interface>> Payable
        ^
   Vehicle (abstract)
   ^      ^       ^
 Car  Motorcycle  Truck

ParkingLot 1 --- * ParkingSpot 1 --- 0..1 Vehicle
```

## Project Structure
```
src/
  Payable.java   ParkingException.java   Vehicle.java
  Car.java       Motorcycle.java         Truck.java
  ParkingSpot.java   ParkingLot.java     Main.java
```

## How to Run
Requires JDK 8 or newer.
```
javac -d out src/*.java
java -cp out Main
```
Or open the `src` folder in IntelliJ IDEA / Eclipse / VS Code and run `Main`.

## Sample Usage
```
Choose: 1
Type (1=Car, 2=Motorcycle, 3=Truck): 1
Plate number: H-AB 123
Owner name: Anna
Car H-AB 123 (owner: Anna) parked at spot 1.

Choose: 2
Plate number: H-AB 123
Hours parked: 3
Vehicle removed. Fee to pay: 9.00 EUR
```

## Future Improvements
Save data to a file or database, add a GUI (JavaFX), add entry/exit timestamps
instead of typing hours, and add monthly passes.

## Author
Your Name – Student ID
