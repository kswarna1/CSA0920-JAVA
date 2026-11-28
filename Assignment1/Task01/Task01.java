import java.util.ArrayList;
import java.util.List;

public class Task01 {
    static final class Vehicle {
        private final String registrationNumber;
        private final String type;

        Vehicle(String registrationNumber, String type) {
            if (registrationNumber == null || registrationNumber.trim().isEmpty()) {
                throw new IllegalArgumentException("Registration number is required");
            }
            this.registrationNumber = registrationNumber;
            this.type = type;
        }

        String getRegistrationNumber() {
            return registrationNumber;
        }

        @Override
        public String toString() {
            return registrationNumber + " (" + type + ")";
        }
    }

    static final class ParkingSlot {
        private final int floor;
        private final int number;
        private Vehicle vehicle;

        ParkingSlot(int floor, int number) {
            this.floor = floor;
            this.number = number;
        }

        boolean park(Vehicle candidate) {
            if (vehicle != null) {
                return false;
            }
            vehicle = candidate;
            return true;
        }

        Vehicle release() {
            Vehicle leaving = vehicle;
            vehicle = null;
            return leaving;
        }

        @Override
        public String toString() {
            return "floor " + floor + ", slot " + number;
        }
    }

    static final class ParkingTicket {
        private final long number;
        private final Vehicle vehicle;
        private final ParkingSlot slot;

        ParkingTicket(long number, Vehicle vehicle, ParkingSlot slot) {
            this.number = number;
            this.vehicle = vehicle;
            this.slot = slot;
        }

        @Override
        public String toString() {
            return "Ticket " + number + ": " + vehicle + " at " + slot;
        }
    }

    public static void main(String[] args) {
        List<ParkingSlot> slots = new ArrayList<ParkingSlot>();
        slots.add(new ParkingSlot(0, 1));
        slots.add(new ParkingSlot(0, 2));
        Vehicle vehicle = new Vehicle("TN01AB1111", "car");
        ParkingSlot allocated = slots.get(0);
        allocated.park(vehicle);
        ParkingTicket ticket = new ParkingTicket(1, vehicle, allocated);

        System.out.println(ticket);
        System.out.println("Candidate classes: Vehicle, ParkingSlot, ParkingTicket");
        System.out.println("Empty slots: " + (slots.size() - 1));
    }
}
