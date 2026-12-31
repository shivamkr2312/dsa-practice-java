import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class UnsortedPairSum {
    static int[] findPair(int[] a, long target) {
        if (target < 2L * Integer.MIN_VALUE ||
                target > 2L * Integer.MAX_VALUE) {
            return new int[]{-1, -1};
        }
        Map<Long, Integer> seen = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            long needed = target - a[i];
            Integer prev = seen.get(needed);
            if (prev != null) {
                return new int[]{prev, i};
            }
            seen.putIfAbsent((long) a[i], i);
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        assert Arrays.equals(findPair(new int[]{8, 3, 1, 5}, 6),
                new int[]{2, 3});
        assert Arrays.equals(findPair(new int[]{4, 4}, 8),
                new int[]{0, 1});
        assert Arrays.equals(findPair(new int[]{-4, 8, 1}, -3),
                new int[]{0, 2});
        assert Arrays.equals(findPair(new int[]{3}, 6), new int[]{-1, -1});
        assert Arrays.equals(findPair(new int[]{}, 0), new int[]{-1, -1});
        assert Arrays.equals(findPair(new int[]{2, 4, 8}, 3),
                new int[]{-1, -1});
        int[] big = {Integer.MAX_VALUE, Integer.MAX_VALUE};
        assert Arrays.equals(findPair(big, 4294967294L), new int[]{0, 1});
        assert Arrays.equals(findPair(big, Long.MIN_VALUE), new int[]{-1, -1});
        System.out.println(Arrays.toString(findPair(new int[]{8, 3, 1, 5}, 6)));
        System.out.println("All 8 tests passed.");
    }
}
