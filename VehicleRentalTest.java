package vehiclerental;

import java.util.Scanner;

public class VehicleRentalTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RentalService service = new RentalService();
        int choice;

        do {
            System.out.println("\n1. Add Customer");
            System.out.println("2. Add Vehicle");
            System.out.println("3. Rent Vehicle");
            System.out.println("4. Return Vehicle");
            System.out.println("5. Generate Bill");
            System.out.println("6. Display Details");
            System.out.println("7. Exit");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Customer ID: ");
                    int customerId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Contact Number: ");
                    String contact = sc.nextLine();
                    System.out.print("Enter License Number: ");
                    String license = sc.nextLine();

                    Customer customer = new Customer(customerId, name, age, contact, license);
                    service.addPerson(customer);
                    System.out.println("Customer added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Vehicle ID: ");
                    int vehicleId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Brand: ");
                    String brand = sc.nextLine();
                    System.out.print("Enter Seating Capacity: ");
                    int seats = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Fuel Type: ");
                    String fuel = sc.nextLine();

                    Vehicle vehicle = new Car(vehicleId, brand, seats, fuel, true);
                    service.addVehicle(vehicle);
                    System.out.println("Vehicle added successfully!");
                    break;

                case 3:
                    System.out.print("Enter Customer ID: ");
                    int custId = sc.nextInt();
                    System.out.print("Enter Vehicle ID: ");
                    int vehId = sc.nextInt();
                    System.out.print("Enter Number of Days: ");
                    int days = sc.nextInt();
                    sc.nextLine();

                    try {
                        service.rentVehicle(custId, vehId, days);
                    } catch (InvalidRentalException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.print("Enter Vehicle ID to return: ");
                    int returnId = sc.nextInt();
                    service.returnVehicle(returnId);
                    break;

                case 5:
                    System.out.print("Enter Customer ID: ");
                    int billCustId = sc.nextInt();
                    System.out.print("Enter Number of Days: ");
                    int billDays = sc.nextInt();
                    Customer c = service.getCustomerById(billCustId);
                    if (c != null) service.generateBill(c, billDays);
                    else System.out.println("Customer not found!");
                    break;

                case 6:
                    service.displayDetails();
                    break;

                case 7:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
