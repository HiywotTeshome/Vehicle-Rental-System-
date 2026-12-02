# Vehicle Rental System

A console-based Java application that models a vehicle rental workflow using OOP concepts including abstract classes, inheritance, interfaces, and custom exceptions.

## Features

* Add customers and cars with basic details and availability tracking
* Rent available vehicles for a given number of days and process returns
* Calculate and display rental bills
* Handle invalid rental attempts with a custom exception (`InvalidRentalException`)
* View registered customers and vehicles through a menu-driven console interface

## Project Structure

* `Person.java` & `Customer.java` — Base person model and customer tracking with rented vehicle IDs
* `Vehicle.java` & `Car.java` — Abstract vehicle class and `Car` implementation
* `BillingRules.java` — Billing constants and bill calculation/printing contract
* `InvalidRentalException.java` — Custom exception for invalid rental operations
* `RentalService.java` — Core logic for managing customers, vehicles, rentals, returns, and billing
* `VehicleRentalTest.java` — Interactive console menu entry point
