package com.tnsif.inheritanceprograms;

import java.util.Scanner;

// Parent class
class Vehicle {
    String brand;
    double rentperday;

    public Vehicle(String brand, double rentperday) {
        super();
        this.brand = brand;
        this.rentperday = rentperday;
    }

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Rent per day: " + rentperday);
    }
}

// Child class
class Car extends Vehicle {
    int seatingCapacity;

    public Car(String brand, double rentperday, int seatingCapacity) {
        super(brand, rentperday);
        this.seatingCapacity = seatingCapacity;
    }

    void displayCarDetails() {
        System.out.println("Seating capacity: " + seatingCapacity);
    }
}

// Grandchild class
class LuxuryCar extends Car {
    double luxuryCharge;

    public LuxuryCar(String brand, double rentperday,
                     int seatingCapacity, double luxuryCharge) {
        super(brand, rentperday, seatingCapacity);
        this.luxuryCharge = luxuryCharge;
    }

    void calculateRent(int days) {
        double total = (rentperday + luxuryCharge) * days;

        System.out.println("\nRental Details:");
        System.out.println("Luxury charge per day: " + luxuryCharge);
        System.out.println("Rental days: " + days);
        System.out.println("Total rent: " + total);
    }
}

public class MultipleInheritance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter vehicle brand:");
        String brand = sc.nextLine();

        System.out.println("Enter rent per day:");
        double rent = sc.nextDouble();

        System.out.println("Enter seating capacity:");
        int seats = sc.nextInt();

        System.out.println("Enter luxury charge per day:");
        double charge = sc.nextDouble();

        System.out.println("Enter rental days:");
        int days = sc.nextInt();

        LuxuryCar c = new LuxuryCar(brand, rent, seats, charge);

        System.out.println("\nVehicle Details:");
        c.displayDetails();
        c.displayCarDetails();
        c.calculateRent(days);

        sc.close();
    }
}
