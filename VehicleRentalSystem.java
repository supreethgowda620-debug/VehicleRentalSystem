
import java.util.Scanner;

public class VehicleRentalSystem {

    static Scanner sc = new Scanner(System.in);

    static int[] id = new int[100];
    static String[] name = new String[100];
    static String[] type = new String[100];
    static double[] rent = new double[100];
    static boolean[] available = new boolean[100];

    static int count = 0;

    public static void registerVehicle() {

        System.out.print("Enter Vehicle ID: ");
        id[count] = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Vehicle Name: ");
        name[count] = sc.nextLine();

        System.out.print("Enter Vehicle Type: ");
        type[count] = sc.nextLine();

        System.out.print("Enter Rent Per Day: ");
        rent[count] = sc.nextDouble();

        available[count] = true;

        count++;

        System.out.println("Vehicle Registered Successfully!");
    }

    public static void displayVehicles() {

        System.out.println("\nAvailable Vehicles:");

        for (int i = 0; i < count; i++) {

            if (available[i]) {

                System.out.println("ID: " + id[i]);
                System.out.println("Name: " + name[i]);
                System.out.println("Type: " + type[i]);
                System.out.println("Rent Per Day: " + rent[i]);
                System.out.println("--------------------");
            }
        }
    }

    public static void main(String[] args) {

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
                    System.out.println("Coming Soon");
                    break;

                case 4:
                    System.out.println("Coming Soon");
                    break;

                case 5:
                    System.out.println("Coming Soon");
                    break;

                case 6:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
