import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class Task12 {
    enum SlotType {
        MOTORCYCLE, COMPACT, CHARGING, LARGE
    }

    static abstract class Vehicle {
        private final String registrationNumber;

        Vehicle(String registrationNumber) {
            if (registrationNumber == null || registrationNumber.trim().isEmpty()) {
                throw new IllegalArgumentException("Registration number is required");
            }
            this.registrationNumber = registrationNumber;
        }

        final String getRegistrationNumber() {
            return registrationNumber;
        }

        abstract SlotType requiredSlotType();

        abstract long firstHourRate();

        abstract long additionalHourRate();

        abstract long dailyMaximum();
    }

    static class Motorcycle extends Vehicle {
        Motorcycle(String registrationNumber) {
            super(registrationNumber);
        }

        @Override
        SlotType requiredSlotType() {
            return SlotType.MOTORCYCLE;
        }

        @Override
        long firstHourRate() {
            return 10;
        }

        @Override
        long additionalHourRate() {
            return 5;
        }

        @Override
        long dailyMaximum() {
            return 60;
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
        long firstHourRate() {
            return 30;
        }

        @Override
        long additionalHourRate() {
            return 15;
        }

        @Override
        long dailyMaximum() {
            return 180;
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
        long firstHourRate() {
            return 45;
        }

        @Override
        long additionalHourRate() {
            return 20;
        }

        @Override
        long dailyMaximum() {
            return 240;
        }
    }

    static final class ElectricMotorcycle extends Motorcycle {
        ElectricMotorcycle(String registrationNumber) {
            super(registrationNumber);
        }

        @Override
        SlotType requiredSlotType() {
            return SlotType.CHARGING;
        }

        @Override
        long firstHourRate() {
            return 15;
        }

        @Override
        long additionalHourRate() {
            return 7;
        }

        @Override
        long dailyMaximum() {
            return 84;
        }
    }

    static final class Van extends Vehicle {
        Van(String registrationNumber) {
            super(registrationNumber);
        }

        @Override
        SlotType requiredSlotType() {
            return SlotType.LARGE;
        }

        @Override
        long firstHourRate() {
            return 50;
        }

        @Override
        long additionalHourRate() {
            return 25;
        }

        @Override
        long dailyMaximum() {
            return 300;
        }
    }

    interface PricingRule {
        long calculateFee(Vehicle vehicle, long durationMinutes);
    }

    static final class SlabPricingRule implements PricingRule {
        @Override
        public long calculateFee(Vehicle vehicle, long durationMinutes) {
            if (durationMinutes < 0) {
                throw new IllegalArgumentException("Duration cannot be negative");
            }
            long total = 0;
            long remaining = durationMinutes;
            while (remaining > 0) {
                long segmentMinutes = Math.min(remaining, 24L * 60L);
                long billableHours = (segmentMinutes + 59L) / 60L;
                long segmentFee = vehicle.firstHourRate()
                        + Math.max(0L, billableHours - 1L) * vehicle.additionalHourRate();
                total += Math.min(segmentFee, vehicle.dailyMaximum());
                remaining -= segmentMinutes;
            }
            return total;
        }
    }

    interface ParkingPass {
        long apply(long standardFee, long durationMinutes);
    }

    static final class MonthlyPass implements ParkingPass {
        @Override
        public long apply(long standardFee, long durationMinutes) {
            return 0;
        }
    }

    static final class OneDayPass implements ParkingPass {
        private final long pricePerDay;

        OneDayPass(long pricePerDay) {
            if (pricePerDay < 0) {
                throw new IllegalArgumentException("Pass price cannot be negative");
            }
            this.pricePerDay = pricePerDay;
        }

        @Override
        public long apply(long standardFee, long durationMinutes) {
            long days = durationMinutes == 0 ? 0 : (durationMinutes + 1439L) / 1440L;
            return Math.min(standardFee, pricePerDay * days);
        }
    }

    static final class ParkingSlot {
        private final SlotType type;
        private String registrationNumber;

        ParkingSlot(SlotType type) {
            this.type = type;
        }

        boolean isAvailableFor(Vehicle vehicle) {
            return registrationNumber == null && type == vehicle.requiredSlotType();
        }

        void occupy(Vehicle vehicle) {
            if (!isAvailableFor(vehicle)) {
                throw new IllegalStateException("Slot is not suitable or is occupied");
            }
            registrationNumber = vehicle.getRegistrationNumber();
        }

        void release(String expectedRegistrationNumber) {
            if (!expectedRegistrationNumber.equals(registrationNumber)) {
                throw new IllegalStateException("Vehicle does not occupy this slot");
            }
            registrationNumber = null;
        }
    }

    static final class ParkingTicket {
        private static final AtomicLong NEXT_NUMBER = new AtomicLong(1);
        private final long number;
        private final Vehicle vehicle;
        private final int floor;
        private final int slot;
        private final Instant entryTime;

        ParkingTicket(Vehicle vehicle, int floor, int slot) {
            this.number = NEXT_NUMBER.getAndIncrement();
            this.vehicle = vehicle;
            this.floor = floor;
            this.slot = slot;
            this.entryTime = Instant.now();
        }
    }

    static final class ExitReceipt {
        private final long ticketNumber;
        private final String registrationNumber;
        private final long fee;

        ExitReceipt(long ticketNumber, String registrationNumber, long fee) {
            this.ticketNumber = ticketNumber;
            this.registrationNumber = registrationNumber;
            this.fee = fee;
        }

        @Override
        public String toString() {
            return "Receipt ticket=" + ticketNumber + ", vehicle=" + registrationNumber
                    + ", fee=" + fee;
        }
    }

    static final class ParkingFacility {
        private final ParkingSlot[][] floors;
        private final Map<String, ParkingTicket> activeTickets =
                new HashMap<String, ParkingTicket>();
        private final PricingRule pricingRule;

        ParkingFacility(SlotType[][] layout, PricingRule pricingRule) {
            if (layout == null || pricingRule == null) {
                throw new IllegalArgumentException("Layout and pricing rule are required");
            }
            this.pricingRule = pricingRule;
            this.floors = new ParkingSlot[layout.length][];
            for (int floor = 0; floor < layout.length; floor++) {
                this.floors[floor] = new ParkingSlot[layout[floor].length];
                for (int slot = 0; slot < layout[floor].length; slot++) {
                    if (layout[floor][slot] == null) {
                        throw new IllegalArgumentException("Slot type is required");
                    }
                    this.floors[floor][slot] = new ParkingSlot(layout[floor][slot]);
                }
            }
        }

        ParkingTicket enter(Vehicle vehicle) {
            if (vehicle == null) {
                throw new IllegalArgumentException("Vehicle is required");
            }
            String registrationNumber = vehicle.getRegistrationNumber();
            if (activeTickets.containsKey(registrationNumber)) {
                throw new IllegalStateException("Vehicle is already parked");
            }
            for (int floor = 0; floor < floors.length; floor++) {
                for (int slot = 0; slot < floors[floor].length; slot++) {
                    ParkingSlot candidate = floors[floor][slot];
                    if (candidate.isAvailableFor(vehicle)) {
                        candidate.occupy(vehicle);
                        ParkingTicket ticket = new ParkingTicket(vehicle, floor, slot);
                        activeTickets.put(registrationNumber, ticket);
                        return ticket;
                    }
                }
            }
            return null;
        }

        ExitReceipt exit(String registrationNumber, long durationMinutes, ParkingPass pass) {
            if (durationMinutes < 0) {
                throw new IllegalArgumentException("Duration cannot be negative");
            }
            ParkingTicket ticket = activeTickets.get(registrationNumber);
            if (ticket == null) {
                throw new IllegalArgumentException("No active ticket for vehicle");
            }
            long standardFee = pricingRule.calculateFee(ticket.vehicle, durationMinutes);
            long finalFee = pass == null ? standardFee : pass.apply(standardFee, durationMinutes);
            floors[ticket.floor][ticket.slot].release(registrationNumber);
            activeTickets.remove(registrationNumber);
            return new ExitReceipt(ticket.number, registrationNumber, finalFee);
        }

        int activeVehicleCount() {
            return activeTickets.size();
        }
    }

    public static void main(String[] args) {
        SlotType[][] layout = {
                { SlotType.MOTORCYCLE, SlotType.COMPACT, SlotType.CHARGING },
                { SlotType.LARGE, SlotType.CHARGING }
        };
        ParkingFacility facility = new ParkingFacility(layout, new SlabPricingRule());
        Vehicle[] arrivals = {
                new Motorcycle("TN01MC0001"),
                new Car("TN01CA0002"),
                new ElectricCar("TN01EV0003"),
                new ElectricMotorcycle("TN01EM0004"),
                new Van("TN01VN0005")
        };
        for (Vehicle vehicle : arrivals) {
            ParkingTicket ticket = facility.enter(vehicle);
            System.out.println(ticket == null ? "No suitable slot for "
                    + vehicle.getRegistrationNumber()
                    : "Issued ticket " + ticket.number + " for "
                    + vehicle.getRegistrationNumber());
        }
        System.out.println(facility.exit("TN01EV0003", 150,
                new OneDayPass(100)));
        System.out.println(facility.exit("TN01CA0002", 90,
                new MonthlyPass()));
        System.out.println("Vehicles still parked: " + facility.activeVehicleCount());
    }
}
