import java.time.Instant;
import java.util.concurrent.atomic.AtomicLong;

public class Task04 {
    static final class ParkingTicket {
        private static final AtomicLong NEXT_NUMBER = new AtomicLong(1);
        private final long number;
        private final String registrationNumber;
        private final int floor;
        private final int slot;
        private final Instant entryTime;

        ParkingTicket(String registrationNumber, int floor, int slot) {
            this(NEXT_NUMBER.getAndIncrement(), registrationNumber, floor, slot, Instant.now());
        }

        ParkingTicket(String registrationNumber, int floor, int slot, Instant entryTime) {
            this(NEXT_NUMBER.getAndIncrement(), registrationNumber, floor, slot, entryTime);
        }

        private ParkingTicket(long number, String registrationNumber, int floor, int slot,
                              Instant entryTime) {
            if (registrationNumber == null || registrationNumber.trim().isEmpty()
                    || entryTime == null) {
                throw new IllegalArgumentException("Ticket details are required");
            }
            this.number = number;
            this.registrationNumber = registrationNumber;
            this.floor = floor;
            this.slot = slot;
            this.entryTime = entryTime;
        }

        ParkingTicket(ParkingTicket original) {
            this(original.registrationNumber, original.floor, original.slot, original.entryTime);
        }

        @Override
        public String toString() {
            return "Ticket " + number + " for " + registrationNumber
                    + " at " + floor + "/" + slot + " entered " + entryTime;
        }
    }

    public static void main(String[] args) {
        ParkingTicket original = new ParkingTicket("TN01AB1111", 0, 3);
        ParkingTicket reissued = new ParkingTicket(original);
        System.out.println(original);
        System.out.println(reissued);
        System.out.println("A reissued ticket receives a new unique number.");
    }
}
