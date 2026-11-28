package task10;

public class Task10 {
    static final class ParkingTicket {
        private final long ticketNumber;
        private final String registrationNumber;
        private final int floor;
        private final int slot;

        ParkingTicket(long ticketNumber, String registrationNumber, int floor, int slot) {
            if (ticketNumber <= 0 || registrationNumber == null
                    || registrationNumber.trim().isEmpty() || floor < 0 || slot < 0) {
                throw new IllegalArgumentException("Invalid ticket details");
            }
            this.ticketNumber = ticketNumber;
            this.registrationNumber = registrationNumber;
            this.floor = floor;
            this.slot = slot;
        }

        public long getTicketNumber() {
            return ticketNumber;
        }

        public String getRegistrationNumber() {
            return registrationNumber;
        }

        public int getFloor() {
            return floor;
        }

        public int getSlot() {
            return slot;
        }
    }

    public static void main(String[] args) {
        ParkingTicket ticket = new ParkingTicket(42, "TN01AB1111", 1, 8);
        System.out.println("Ticket " + ticket.getTicketNumber() + " for "
                + ticket.getRegistrationNumber() + " at "
                + ticket.getFloor() + "/" + ticket.getSlot());
    }
}
