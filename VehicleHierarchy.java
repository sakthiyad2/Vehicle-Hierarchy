import java.util.Scanner;

class Vehicle {

    protected String model;
    protected String type;
    protected double mileage;
    protected double fuelCapacity;

    public Vehicle(String a, String b, double c, double d) {
        this.model = a;
        this.type = b;
        this.mileage = c;
        this.fuelCapacity = d;
    }

    public void displayDetails() {
        System.out.println("Vehicle Details");
    }
}

class Car extends Vehicle {

    private int seats;

    public Car(String a, String b, double c, double d, int e) {
        super(a, b, c, d);
        this.seats = e;
    }


    public void displayDetails() {
        System.out.println("\n----- Car Details -----");
        System.out.println("Model: " + model);
        System.out.println("Type: " + type);
        System.out.println("Seats: " + seats);
        System.out.println("Mileage: " + mileage);
        System.out.println("Fuel Capacity: " + fuelCapacity);
    }
}

class Bike extends Vehicle {

    private boolean pillionSeat;

    public Bike(String a, String b, double c, double d, boolean e) {
        super(a, b, c, d);
        this.pillionSeat = e;
    }

    public void displayDetails() {
        System.out.println("\n----- Bike Details -----");
        System.out.println("Model: " + model);
        System.out.println("Type: " + type);
        System.out.println("Pillion Seat: " + (pillionSeat ? "Yes" : "No"));
        System.out.println("Mileage: " + mileage);
        System.out.println("Fuel Capacity: " + fuelCapacity);
    }
}

public class VehicleHierarchy {

    public static void main(String[] args) {

        Scanner S = new Scanner(System.in);

        System.out.println("Enter Car Model:");
        String carModel = S.nextLine();
        System.out.println("Enter Car Type:");
        String carType = S.nextLine();
        System.out.println("Enter Car Mileage:");
        double carMileage = S.nextDouble();
        System.out.println("Enter Car Fuel Capacity:");
        double carFuel = S.nextDouble();
        System.out.println("Enter Number of Seats:");
        int seats = S.nextInt();
        S.nextLine();

        System.out.println("\nEnter Bike Model:");
        String bikeModel = S.nextLine();
        System.out.println("Enter Bike Type:");
        String bikeType = S.nextLine();
        System.out.println("Enter Bike Mileage:");
        double bikeMileage = S.nextDouble();
        System.out.println("Enter Bike Fuel Capacity:");
        double bikeFuel = S.nextDouble();
        System.out.println("Does it have Pillion Seat? (true/false)");
        boolean pillion = S.nextBoolean();

        Vehicle v1 = new Car(carModel, carType, carMileage, carFuel, seats);
        Vehicle v2 = new Bike(bikeModel, bikeType, bikeMileage, bikeFuel, pillion);

        v1.displayDetails();
        v2.displayDetails();
        S.close();
    }
}