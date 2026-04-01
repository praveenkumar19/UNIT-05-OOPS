import java.util.*;

// Step 1: Vehicle Interface
interface Vehicle {
    void rent();
}

// Step 2: Concrete Classes
class Car implements Vehicle {
    public void rent() {
        System.out.println("Car rented - Comfortable for family trips.");
    }
}

class Bike implements Vehicle {
    public void rent() {
        System.out.println("Bike rented - Best for solo rides.");
    }
}

class Truck implements Vehicle {
    public void rent() {
        System.out.println("Truck rented - Suitable for heavy transport.");
    }
}

// Step 3: Factory Class
class VehicleFactory {
    public static Vehicle getVehicle(String type) {
        if (type == null) return null;

        switch (type.toLowerCase()) {
            case "car":
                return new Car();
            case "bike":
                return new Bike();
            case "truck":
                return new Truck();
            default:
                System.out.println("Invalid vehicle type!");
                return null;
        }
    }
}

// Step 4: Main Class
public class VehicleRentalApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter vehicle type (Car/Bike/Truck): ");
        String type = sc.nextLine();

        Vehicle vehicle = VehicleFactory.getVehicle(type);

        if (vehicle != null) {
            vehicle.rent();
        }

        sc.close();
    }
}