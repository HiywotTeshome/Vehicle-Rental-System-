package vehiclerental;

public class Car extends Vehicle {
    private int seatingCapacity;
    private String fuelType;

    public Car(int vehicleId, String brand, int seatingCapacity, String fuelType, boolean available) {
        super(vehicleId, brand, "DefaultModel", 100, available);
        this.seatingCapacity = seatingCapacity;
        this.fuelType = fuelType;
    }

    @Override
    public void rentVehicle() {
        if (available) {
            available = false;
            System.out.println("Car rented successfully: " + brand);
        } else {
            System.out.println("Car is not available for rent: " + brand);
        }
    }

    @Override
    public void returnVehicle() {
        available = true;
        System.out.println("Car returned successfully: " + brand);
    }

    @Override
    public void displayVehicleDetails() {
        super.displayVehicleDetails();
        System.out.println("Seating Capacity: " + seatingCapacity);
        System.out.println("Fuel Type: " + fuelType);
    }
}
