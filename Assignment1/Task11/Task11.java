public class Task11 {
    static final class Facility {
        private final String[][] slots;

        Facility(int... slotCounts) {
            slots = new String[slotCounts.length][];
            for (int floor = 0; floor < slotCounts.length; floor++) {
                slots[floor] = new String[slotCounts[floor]];
            }
        }

        int[] park(String registrationNumber) {
            for (int floor = 0; floor < slots.length; floor++) {
                for (int slot = 0; slot < slots[floor].length; slot++) {
                    if (slots[floor][slot] == null) {
                        slots[floor][slot] = registrationNumber;
                        return new int[] { floor, slot };
                    }
                }
            }
            return null;
        }

        boolean leave(int floor, int slot) {
            if (floor < 0 || floor >= slots.length || slot < 0
                    || slot >= slots[floor].length || slots[floor][slot] == null) {
                return false;
            }
            slots[floor][slot] = null;
            return true;
        }
    }

    private static void check(boolean condition, String testName) {
        if (!condition) {
            throw new AssertionError("FAILED: " + testName);
        }
        System.out.println("PASS: " + testName);
    }

    public static void main(String[] args) {
        Facility facility = new Facility(1, 2);
        int[] first = facility.park("TN01AB1111");
        check(first[0] == 0 && first[1] == 0, "allocates first slot");
        int[] second = facility.park("TN02CD2222");
        check(second[0] == 1 && second[1] == 0, "continues on next floor");
        int[] third = facility.park("TN03EF3333");
        check(third[0] == 1 && third[1] == 1, "allocates final slot");
        check(facility.park("TN04GH4444") == null, "reports a full facility");
        check(facility.leave(0, 0), "releases occupied slot");
        check(!facility.leave(0, 0), "rejects repeated release");
        int[] reused = facility.park("TN04GH4444");
        check(reused[0] == 0 && reused[1] == 0, "reuses released slot");
        check(!facility.leave(9, 0), "rejects invalid floor");
    }
}
