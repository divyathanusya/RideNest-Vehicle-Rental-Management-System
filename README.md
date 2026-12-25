# RIDENEST - Vehicle Rental Management

A Core Java console application for managing a rental vehicle inventory.

## Features
- Register cars, bikes and other rental vehicles.
- View all registered vehicles.
- View only available vehicles.
- Update vehicle name, type, model, rental price and availability.
- Remove vehicles from the inventory.
- Save and load inventory data using Java object serialization.

## Run
Open a terminal in this folder and run:

```text
javac *.java
java Main
```

The application creates `ridenest-data.dat` automatically to store vehicle inventory.

## Source files
- `Vehicle.java` - vehicle details and getters/setters.
- `DataFile.java` - stores the vehicle list.
- `FileHandler.java` - saves and loads inventory data.
- `VehicleService.java` - vehicle inventory operations.
- `Main.java` - menu and user input.
