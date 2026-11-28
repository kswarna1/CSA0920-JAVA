import java.math.BigDecimal;
import java.math.RoundingMode;

public class Task02 {
    private final String[][] slots;

    public Task02(int[] slotsPerFloor) {
        slots = new String[slotsPerFloor.length][];
        for (int floor = 0; floor < slotsPerFloor.length; floor++) {
            slots[floor] = new String[slotsPerFloor[floor]];
        }
    }

    int[] firstFreeSlot() {
        for (int floor = 0; floor < slots.length; floor++) {
            for (int slot = 0; slot < slots[floor].length; slot++) {
                if (slots[floor][slot] == null) {
                    return new int[] { floor, slot };
                }
            }
        }
        return null;
    }

    static BigDecimal fee(BigDecimal hourlyRate, int minutes) {
        if (minutes < 0) {
            throw new IllegalArgumentException("Minutes cannot be negative");
        }
        BigDecimal hours = BigDecimal.valueOf(minutes)
                .divide(BigDecimal.valueOf(60), 2, RoundingMode.CEILING);
        return hourlyRate.multiply(hours).setScale(2, RoundingMode.HALF_UP);
    }

    public static void main(String[] args) {
        Task02 facility = new Task02(new int[] { 2, 1, 3 });
        int[] position = facility.firstFreeSlot();
        System.out.println("First free slot: floor " + position[0] + ", slot " + position[1]);
        System.out.println("Fee for 90 minutes at 40/hour: " + fee(BigDecimal.valueOf(40), 90));
        System.out.println("Integer division would treat 90/60 as " + (90 / 60) + " hour(s).");
    }
}
