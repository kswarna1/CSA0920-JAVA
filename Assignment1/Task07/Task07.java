public class Task07 {
    enum SlotType {
        MOTORCYCLE, COMPACT, CHARGING
    }

    static abstract class Vehicle {
        private final String registrationNumber;

        Vehicle(String registrationNumber) {
            if (registrationNumber == null || registrationNumber.trim().isEmpty()) {
                throw new IllegalArgumentException("Registration number is required");
            }
            this.registrationNumber = registrationNumber;
        }

        String getRegistrationNumber() {
            return registrationNumber;
        }

        abstract SlotType requiredSlotType();

        abstract int hourlyRate();
    }

    static final class Motorcycle extends Vehicle {
        Motorcycle(String registrationNumber) {
            super(registrationNumber);
        }

        @Override
        SlotType requiredSlotType() {
            return SlotType.MOTORCYCLE;
        }

        @Override
        int hourlyRate() {
            return 10;
        }
    }

    static class Car extends Vehicle {
        Car(String registrationNumber) {
            super(registrationNumber);
        }

        @Override
        SlotType requiredSlotType() {
            return SlotType.COMPACT;
        }

        @Override
        int hourlyRate() {
            return 30;
        }
    }

    static final class ElectricCar extends Car {
        ElectricCar(String registrationNumber) {
            super(registrationNumber);
        }

        @Override
        SlotType requiredSlotType() {
            return SlotType.CHARGING;
        }

        @Override
        int hourlyRate() {
            return 45;
        }
    }

    static final class ParkingFacility {
        private final SlotType[][] layout;
        private final String[][] occupants;

        ParkingFacility(SlotType[][] layout) {
            this.layout = new SlotType[layout.length][];
            this.occupants = new String[layout.length][];
            for (int floor = 0; floor < layout.length; floor++) {
                this.layout[floor] = layout[floor].clone();
                this.occupants[floor] = new String[layout[floor].length];
            }
        }

        int[] allocate(Vehicle vehicle) {
            for (int floor = 0; floor < layout.length; floor++) {
                for (int slot = 0; slot < layout[floor].length; slot++) {
                    if (occupants[floor][slot] == null
                            && layout[floor][slot] == vehicle.requiredSlotType()) {
                        occupants[floor][slot] = vehicle.getRegistrationNumber();
                        return new int[] { floor, slot };
                    }
                }
            }
            return null;
        }
    }

    public static void main(String[] args) {
        ParkingFacility facility = new ParkingFacility(new SlotType[][] {
                { SlotType.MOTORCYCLE, SlotType.COMPACT },
                { SlotType.CHARGING }
        });
        Vehicle[] arrivals = {
                new Motorcycle("TN01MC0001"),
                new Car("TN01CA0002"),
                new ElectricCar("TN01EV0003")
        };
        for (Vehicle vehicle : arrivals) {
            int[] position = facility.allocate(vehicle);
            System.out.println(vehicle.getRegistrationNumber() + " -> "
                    + java.util.Arrays.toString(position) + ", rate/hour="
                    + vehicle.hourlyRate());
        }
    }
}
