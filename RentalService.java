package vehiclerental;

import java.util.ArrayList;
import java.util.List;

public class RentalService implements BillingRules {
    private List<Vehicle> vehicles = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();

    public void addPerson(Person p) {
        if (p instanceof Customer) {
            customers.add((Customer) p);
        }
    }

    public void addVehicle(Vehicle v) {
        vehicles.add(v);
    }

    public Customer getCustomerById(int customerId) {
        for (Customer c : customers) {
            if (c.getCustomerId() == customerId) return c;
        }
        return null;
    }

    public void rentVehicle(int customerId, int vehicleId, int days) throws InvalidRentalException {
        Customer customer = getCustomerById(customerId);
        if (customer == null) throw new InvalidRentalException("Customer not found");

        Vehicle vehicle = null;
        for (Vehicle v : vehicles) {
            if (v.getVehicleId() == vehicleId) {
                vehicle = v;
                break;
            }
        }
        if (vehicle == null) throw new InvalidRentalException("Vehicle not found!");
        if (!vehicle.isAvailable()) throw new InvalidRentalException("Vehicle is not available!");

        customer.rentVehicle(vehicleId);
        vehicle.setAvailable(false);
        vehicle.rentVehicle();
        System.out.println(customer.name + " has rented " + vehicle.getBrand() + " for " + days + " days.");

        generateBill(customer, days);
    }

    public void returnVehicle(int vehicleId) {
        Vehicle vehicle = null;
        Customer customer = null;

        // find vehicle
        for (Vehicle v : vehicles) {
            if (v.getVehicleId() == vehicleId) {
                vehicle = v;
                break;
            }
        }

        if (vehicle == null) {
            System.out.println("Vehicle not found!");
            return;
        }

        // find customer who rented it
        for (Customer c : customers) {
            if (c.hasRentedVehicle(vehicleId)) {
                customer = c;
                break;
            }
        }

        if (customer != null) {
            customer.returnVehicle(vehicleId);
            vehicle.setAvailable(true);
            vehicle.returnVehicle();
            System.out.println(customer.name + " has returned " + vehicle.getBrand());
        } else {
            System.out.println("No customer has rented this vehicle.");
        }
    }

    public void generateBill(Customer c, int days) {
        double total = calculateBill(days);
        printBill();
        System.out.println("Total Bill for " + c.name + ": $" + total);
    }

    @Override
    public double calculateBill(int days) {
        return BASE_RENTAL_FEE + (days * INSURANCE_FEE) + (BASE_RENTAL_FEE * TAX_PERCENT);
    }

    @Override
    public void printBill() {
        System.out.println("Bill generated successfully.");
    }

    public void displayDetails() {
        System.out.println("\n--- Customers ---");
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
        } else {
            for (Customer c : customers) {
                c.displayDetails();
                System.out.println();
            }
        }

        System.out.println("\n--- Vehicles ---");
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found.");
        } else {
            for (Vehicle v : vehicles) {
                v.displayVehicleDetails();
                System.out.println();
            }
        }
    }
}
