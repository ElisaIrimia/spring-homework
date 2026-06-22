package week_4;
class Vehicle {
    String brand;
    int year;

    Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    void displayInfo() {
        System.out.println(brand + " (" + year + ")");
    }
}

class CarEx3 extends Vehicle {
    String model;

    CarEx3(String brand, String model, int year) {
        super(brand, year);
        this.model = model;
    }

    void displayInfo() {
        System.out.println("Car: " + brand + " " + model + " (" + year + ")");
    }
}

class Motorcycle extends Vehicle {
    boolean hasSidecar;

    Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    void displayInfo() {
        System.out.println("Motorcycle: " + brand + " (" + year + "), Sidecar: " + (hasSidecar ? "Yes" : "No"));
    }
}

public class Ex3 {
    public static void main(String[] args) {
        CarEx3 car = new CarEx3("Toyota", "Corolla", 2020);
        Motorcycle moto = new Motorcycle("Yamaha", 2018, false);

        car.displayInfo();
        moto.displayInfo();
    }
}