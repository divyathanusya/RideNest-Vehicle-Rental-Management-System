public class VehicleService {
    private DataFile data;
    private int nextVehicleId;

    public VehicleService() {
        data = FileHandler.loadData();
        nextVehicleId = getNextVehicleId();
    }

    private int getNextVehicleId() {
        int largestId = 0;
        for (Vehicle vehicle : data.getVehicles()) {
            if (vehicle.getId() > largestId) largestId = vehicle.getId();
        }
        return largestId + 1;
    }

    private Vehicle findVehicle(int id) {
        for (Vehicle vehicle : data.getVehicles()) {
            if (vehicle.getId() == id) return vehicle;
        }
        return null;
    }

    private void save() {
        FileHandler.saveData(data);
    }

    public void registerVehicle(String name, String type, String model,
                                double rentalPrice, boolean available) {
        if (name.isEmpty() || type.isEmpty() || model.isEmpty() || rentalPrice <= 0) {
            System.out.println("Enter valid vehicle details and a price greater than zero.");
            return;
        }

        Vehicle vehicle = new Vehicle(nextVehicleId++, name, type, model,
                rentalPrice, available);
        data.getVehicles().add(vehicle);
        save();
        System.out.println("Vehicle registered successfully. Vehicle ID: " + vehicle.getId());
    }

    public void viewAllVehicles() {
        if (data.getVehicles().isEmpty()) {
            System.out.println("No vehicles found in the inventory.");
            return;
        }
        System.out.println("\nID | Name | Type | Model | Rental Price | Availability");
        for (Vehicle vehicle : data.getVehicles()) System.out.println(vehicle);
    }

    public void viewAvailableVehicles() {
        boolean found = false;
        System.out.println("\nAvailable Vehicles");
        System.out.println("ID | Name | Type | Model | Rental Price | Availability");
        for (Vehicle vehicle : data.getVehicles()) {
            if (vehicle.isAvailable()) {
                System.out.println(vehicle);
                found = true;
            }
        }
        if (!found) System.out.println("No vehicles are currently available.");
    }

    public void updateVehicle(int id, String name, String type, String model,
                              double rentalPrice, boolean available) {
        Vehicle vehicle = findVehicle(id);
        if (vehicle == null) {
            System.out.println("Vehicle not found.");
            return;
        }
        if (name.isEmpty() || type.isEmpty() || model.isEmpty() || rentalPrice <= 0) {
            System.out.println("Enter valid vehicle details and a price greater than zero.");
            return;
        }

        vehicle.setName(name);
        vehicle.setType(type);
        vehicle.setModel(model);
        vehicle.setRentalPrice(rentalPrice);
        vehicle.setAvailable(available);
        save();
        System.out.println("Vehicle details updated successfully.");
    }

    public void removeVehicle(int id) {
        Vehicle vehicle = findVehicle(id);
        if (vehicle == null) {
            System.out.println("Vehicle not found.");
            return;
        }
        data.getVehicles().remove(vehicle);
        save();
        System.out.println("Vehicle removed from inventory successfully.");
    }
}
