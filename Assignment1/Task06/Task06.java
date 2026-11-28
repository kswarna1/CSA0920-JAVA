abstract class Vehicle {
    private final String registrationNumber;

    Vehicle(String registrationNumber) {
        this.registrationNumber = registrationNumber;
        System.out.println("Vehicle constructor: " + registrationNumber);
    }

    String getRegistrationNumber() {
        return registrationNumber;
    }

    abstract String category();
}

class Car extends Vehicle {
    Car(String registrationNumber) {
        super(registrationNumber);
        System.out.println("Car constructor");
    }

    @Override
    String category() {
        return "car";
    }
}

class ElectricCar extends Car {
    ElectricCar(String registrationNumber) {
        super(registrationNumber);
        System.out.println("ElectricCar constructor");
    }

    @Override
    String category() {
        return "electric car";
    }
}

class Motorcycle extends Vehicle {
    Motorcycle(String registrationNumber) {
        super(registrationNumber);
        System.out.println("Motorcycle constructor");
    }

    @Override
    String category() {
        return "motorcycle";
    }
}

public class Task06 {
    public static void main(String[] args) {
        Vehicle vehicle = new ElectricCar("TN01EV1234");
        System.out.println("Created " + vehicle.category() + " "
                + vehicle.getRegistrationNumber());
        new Motorcycle("TN02MC5678");
    }
}
