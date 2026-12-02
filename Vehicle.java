package vehiclerental;

public abstract class Vehicle {
    protected int vehicleId;
    protected String brand;
    protected String model;
    protected double rentalPricePerDay;
    protected boolean available;

    public Vehicle(int vehicleId, String brand, String model, double rentalPricePerDay, boolean available) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.rentalPricePerDay = rentalPricePerDay;
        this.available = available;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public abstract void rentVehicle();
    public abstract void returnVehicle();

    public void displayVehicleDetails() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price per Day: " + rentalPricePerDay);
        System.out.println("Available: " + available);
    }
}
