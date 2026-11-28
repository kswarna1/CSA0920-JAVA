public class Task09 {
    interface PricingRule {
        double calculateFee(Vehicle vehicle, int hours);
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

        abstract double hourlyRate();
    }

    static final class Car extends Vehicle {
        Car(String registrationNumber) {
            super(registrationNumber);
        }

        @Override
        double hourlyRate() {
            return 30;
        }
    }

    static final class StandardPricingRule implements PricingRule {
        private final double dailyMaximum;

        StandardPricingRule(double dailyMaximum) {
            if (dailyMaximum < 0) {
                throw new IllegalArgumentException("Daily maximum cannot be negative");
            }
            this.dailyMaximum = dailyMaximum;
        }

        @Override
        public double calculateFee(Vehicle vehicle, int hours) {
            if (hours < 0) {
                throw new IllegalArgumentException("Hours cannot be negative");
            }
            return Math.min(vehicle.hourlyRate() * hours, dailyMaximum);
        }
    }

    public static void main(String[] args) {
        Vehicle vehicle = new Car("TN01CA0002");
        PricingRule rule = new StandardPricingRule(180);
        System.out.println("Abstract vehicle rate: " + vehicle.hourlyRate());
        System.out.println("Fee for 8 hours with daily cap: "
                + rule.calculateFee(vehicle, 8));
    }
}
