
import java.util.*;
import java.io.*;

class Vehicle {
    int id;
    String name;
    String type;
    double rentPerDay;
    boolean available;
    int rentalDays;

    Vehicle(int id, String name, String type, double rentPerDay) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.rentPerDay = rentPerDay;
        this.available = true;
        this.rentalDays = 0;
    }
}

public class VehicleRentalSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Vehicle> vehicles = new ArrayList<>();

    static final String FILE_NAME = "vehicles.txt";

    // Save vehicle details
    public static void saveData() {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME));

            for (Vehicle v : vehicles) {
                writer.println(v.id + "|" + v.name + "|" + v.type
                        + "|" + v.rentPerDay + "|" + v.available
                        + "|" + v.rentalDays);
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving data!");
        }
    }

    // Load saved vehicle details
    public static void loadData() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (Scanner reader = new Scanner(file)) {

            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] data = line.split("\\|", -1);

                if (data.length == 6) {
                    Vehicle v = new Vehicle(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Double.parseDouble(data[3])
                    );

                    v.available = Boolean.parseBoolean(data[4]);
                    v.rentalDays = Integer.parseInt(data[5]);

                    vehicles.add(v);
                }
            }

        } catch (Exception e) {
            System.out.println("Error loading vehicle data!");
        }
    }

    // Register vehicle
    public static void registerVehicle() {

        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Vehicle v : vehicles) {
            if (v.id == id) {
                System.out.println("Vehicle ID already exists!");
                return;
            }
        }// Registers a new vehicle in the rental system.

        System.out.print("Enter Vehicle Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Vehicle Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Rent Per Day: ");
        double rent = sc.nextDouble();

        if (rent <= 0) {
            System.out.println("Invalid rental rate!");
            return;
        }

        vehicles.add(new Vehicle(id, name, type, rent));

        saveData();

        System.out.println("Vehicle registered successfully!");
    }

    // Display available vehicles
    public static void displayVehicles() {

        System.out.println("\nAvailable Vehicles:");

        boolean found = false;

        for (Vehicle v : vehicles) {

            if (v.available) {
                System.out.println("ID: " + v.id);
                System.out.println("Name: " + v.name);
                System.out.println("Type: " + v.type);
                System.out.println("Rent Per Day: " + v.rentPerDay);
                System.out.println("----------------------");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No available vehicles!");
        }
    }

    // Rent vehicle
    public static void rentVehicle() {

        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();

        for (Vehicle v : vehicles) {

            if (v.id == id) {

                if (!v.available) {
                    System.out.println("Vehicle is already rented!");
                    return;
                }

                System.out.print("Enter Rental Days: ");
                int days = sc.nextInt();

                if (days <= 0) {
                    System.out.println("Invalid rental days!");
                    return;
                }

                v.rentalDays = days;
                v.available = false;

                saveData();

                System.out.println("Vehicle rented successfully!");
                return;
            }
        }

        System.out.println("Vehicle not found!");

        // Rents an available vehicle to a customer.

    }

    // Return vehicle
    public static void returnVehicle() {

        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();

        for (Vehicle v : vehicles) {

            if (v.id == id) {

                if (v.available) {
                    System.out.println("Vehicle is not currently rented!");
                    return;
                }

                double charge = v.rentPerDay * v.rentalDays;

                System.out.println("Vehicle returned successfully!");
                System.out.println("Rental Charges: Rs. " + charge);

                v.available = true;
                v.rentalDays = 0;

                saveData();
                return;
            }
        }

        System.out.println("Vehicle not found!");
        // Returns a rented vehicle to the system.
    }

    // Calculate rental charges
    public static void calculateCharges() {

        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();

        for (Vehicle v : vehicles) {

            if (v.id == id) {

                if (v.available) {
                    System.out.println("Vehicle is not currently rented!");
                    return;
                }

                double total = v.rentPerDay * v.rentalDays;

                System.out.println("Vehicle: " + v.name);
                System.out.println("Rental Days: " + v.rentalDays);
                System.out.println("Rent Per Day: Rs. " + v.rentPerDay);
                System.out.println("Total Charges: Rs. " + total);

                return;
            }
        }

        System.out.println("Vehicle not found!");
    }

    // Main method
    public static void main(String[] args) {

        loadData();

        int choice;

        do {
            System.out.println("\n===== VEHICLE RENTAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Register Vehicle");
            System.out.println("2. Display Available Vehicles");
            System.out.println("3. Rent Vehicle");
            System.out.println("4. Return Vehicle");
            System.out.println("5. Calculate Rental Charges");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    registerVehicle();
                    break;

                case 2:
                    displayVehicles();
                    break;

                case 3:
                    rentVehicle();
                    break;

                case 4:
                    returnVehicle();
                    break;

                case 5:
                    calculateCharges();
                    break;

                case 6:
                    System.out.println("Thank you for using Vehicle Rental System!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
