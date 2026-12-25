import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    private static String readText(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private static int readNumber(String message) {
        while (true) {
            try {
                return Integer.parseInt(readText(message));
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readPrice(String message) {
        while (true) {
            try {
                return Double.parseDouble(readText(message));
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid price.");
            }
        }
    }

    private static boolean readAvailability() {
        while (true) {
            String answer = readText("Is the vehicle available? (yes/no): ");
            if (answer.equalsIgnoreCase("yes")) return true;
            if (answer.equalsIgnoreCase("no")) return false;
            System.out.println("Please enter yes or no.");
        }
    }

    private static void showMenu() {
        System.out.println("\n=== RIDENEST - VEHICLE RENTAL MANAGEMENT ===");
        System.out.println("1. Register vehicle");
        System.out.println("2. View all vehicles");
        System.out.println("3. View available vehicles");
        System.out.println("4. Update vehicle details and rental price");
        System.out.println("5. Remove vehicle");
        System.out.println("0. Exit");
    }

    public static void main(String[] args) {
        VehicleService service = new VehicleService();
        int choice;

        do {
            showMenu();
            choice = readNumber("Choose an option: ");

            if (choice == 1) {
                String name = readText("Vehicle name: ");
                String type = readText("Vehicle type (Car/Bike/Other): ");
                String model = readText("Vehicle model: ");
                double price = readPrice("Rental price per day (Rs.): ");
                boolean available = readAvailability();
                service.registerVehicle(name, type, model, price, available);
            } else if (choice == 2) {
                service.viewAllVehicles();
            } else if (choice == 3) {
                service.viewAvailableVehicles();
            } else if (choice == 4) {
                service.viewAllVehicles();
                int id = readNumber("Enter vehicle ID to update: ");
                String name = readText("New vehicle name: ");
                String type = readText("New vehicle type: ");
                String model = readText("New vehicle model: ");
                double price = readPrice("New rental price per day (Rs.): ");
                boolean available = readAvailability();
                service.updateVehicle(id, name, type, model, price, available);
            } else if (choice == 5) {
                service.viewAllVehicles();
                int id = readNumber("Enter vehicle ID to remove: ");
                service.removeVehicle(id);
            } else if (choice == 0) {
                System.out.println("Thank you for using RIDENEST!");
            } else {
                System.out.println("Please choose a valid menu option.");
            }
        } while (choice != 0);

        scanner.close();
    }
}
