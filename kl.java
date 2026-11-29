
class Vehicle {
    String brand;
    int speed;

    // Parent class constructor
    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    void displayVehicle() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }
}

// Child class 1
class Car extends Vehicle {

    Car(String brand, int speed) {
        super(brand, speed);
    }

    // Car-specific method
    void carType() {
        System.out.println("This is a four-wheeler car.");
    }
}

// Child class 2
class Bike extends Vehicle {

    Bike(String brand, int speed) {
        super(brand, speed);
    }

    // Bike-specific method
    void bikeType() {
        System.out.println("This is a two-wheeler bike.");
    }
}

// Main class
public class kl {
    public static void main(String[] args) {

        Car c1 = new Car("Toyota", 180);

        
        c1.displayVehicle();
        c1.carType();

        Bike b1 = new Bike("Yamaha", 120);

        
        b1.displayVehicle();
        b1.bikeType();
    }
}
