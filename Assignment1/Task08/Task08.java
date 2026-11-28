import java.util.Arrays;
import java.util.List;

public class Task08 {
    static abstract class Vehicle {
        private final String registrationNumber;

        Vehicle(String registrationNumber) {
            this.registrationNumber = registrationNumber;
        }

        abstract double feeForHours(int hours);

        String getRegistrationNumber() {
            return registrationNumber;
        }
    }

    static final class Motorcycle extends Vehicle {
        Motorcycle(String registrationNumber) {
            super(registrationNumber);
        }

        @Override
        double feeForHours(int hours) {
            return Math.min(10 + Math.max(0, hours - 1) * 5, 60);
        }
    }

    static final class Car extends Vehicle {
        Car(String registrationNumber) {
            super(registrationNumber);
        }

        @Override
        double feeForHours(int hours) {
            return Math.min(30 + Math.max(0, hours - 1) * 15, 180);
        }
    }

    static void printFees(List<Vehicle> vehicles, int hours) {
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getRegistrationNumber() + ": "
                    + vehicle.feeForHours(hours));
        }
    }

    public static void main(String[] args) {
        List<Vehicle> vehicles = Arrays.<Vehicle>asList(
                new Motorcycle("TN01MC0001"), new Car("TN01CA0002"));
        printFees(vehicles, 3);
    }
}
