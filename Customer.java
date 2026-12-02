package vehiclerental;

import java.util.ArrayList;
import java.util.List;

public class Customer extends Person {
    private int customerId;
    private String licenseNumber;
    private List<Integer> rentedVehicleIds;

    public Customer(int customerId, String name, int age, String contactNumber, String licenseNumber) {
        super(name, age, contactNumber);
        this.customerId = customerId;
        this.licenseNumber = licenseNumber;
        this.rentedVehicleIds = new ArrayList<>();
    }

    public int getCustomerId() {
        return customerId;
    }

    public void rentVehicle(int vehicleId) {
        rentedVehicleIds.add(vehicleId);
    }

    public void returnVehicle(int vehicleId) {
        rentedVehicleIds.remove((Integer) vehicleId);
    }

    public boolean hasRentedVehicle(int vehicleId) {
        return rentedVehicleIds.contains(vehicleId);
    }

    @Override
    public void displayDetails() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + contactNumber);
        System.out.println("License: " + licenseNumber);
        System.out.println("Rented Vehicles: " + rentedVehicleIds);
    }

    @Override
    public String getRole() {
        return "Customer";
    }
}
