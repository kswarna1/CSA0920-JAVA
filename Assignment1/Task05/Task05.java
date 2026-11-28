import java.util.concurrent.atomic.AtomicLong;

public class Task05 {
    static final class ParkingTicket {
        private static final AtomicLong NEXT_NUMBER = new AtomicLong(1000);
        private final long number;
        private final String registrationNumber;

        ParkingTicket(String registrationNumber) {
            if (registrationNumber == null || registrationNumber.trim().isEmpty()) {
                throw new IllegalArgumentException("Registration number is required");
            }
            this.number = NEXT_NUMBER.getAndIncrement();
            this.registrationNumber = registrationNumber;
        }

        long getNumber() {
            return number;
        }
    }

    static final class ParkingFacility {
        private int occupiedSlots;

        ParkingTicket admit(String registrationNumber) {
            ParkingTicket ticket = new ParkingTicket(registrationNumber);
            occupiedSlots++;
            return ticket;
        }

        void vehicleLeaves() {
            if (occupiedSlots == 0) {
                throw new IllegalStateException("Facility is already empty");
            }
            occupiedSlots--;
        }

        int getOccupiedSlots() {
            return occupiedSlots;
        }
    }

    public static void main(String[] args) {
        ParkingFacility north = new ParkingFacility();
        ParkingFacility south = new ParkingFacility();
        ParkingTicket first = north.admit("TN01AB1111");
        ParkingTicket second = south.admit("TN02CD2222");
        System.out.println("Ticket numbers across facilities: " + first.getNumber()
                + ", " + second.getNumber());
        System.out.println("Occupancy north/south: " + north.getOccupiedSlots()
                + "/" + south.getOccupiedSlots());
        north.vehicleLeaves();
        System.out.println("North occupancy after exit: " + north.getOccupiedSlots());
    }
}
