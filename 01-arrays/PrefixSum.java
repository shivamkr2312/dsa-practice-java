import java.util.Arrays;

public class PrefixSum {
    static long[] build(int[] a) {
        long[] prefix = new long[a.length + 1];
        for (int i = 0; i < a.length; i++) {
            prefix[i + 1] = prefix[i] + a[i];
        }
        return prefix;
    }

    static long rangeSum(long[] prefix, int left, int right) {
        if (left < 0 || right < left || right >= prefix.length - 1) {
            throw new IllegalArgumentException("Invalid range");
        }
        return prefix[right + 1] - prefix[left];
    }

    public static void main(String[] args) {
        long[] p = build(new int[]{6, -2, 4, 3, -1});
        assert Arrays.equals(p, new long[]{0, 6, 4, 8, 11, 10});
        assert rangeSum(p, 1, 3) == 5;
        assert rangeSum(p, 0, 4) == 10;
        assert rangeSum(p, 4, 4) == -1;
        assert Arrays.equals(build(new int[]{}), new long[]{0});
        long[] big = build(new int[]{Integer.MAX_VALUE, 1});
        assert rangeSum(big, 0, 1) == 2147483648L;
        boolean rejected = false;
        try {
            rangeSum(p, 2, 5);
        } catch (IllegalArgumentException e) {
            rejected = true;
        }
        assert rejected;
        System.out.println(rangeSum(p, 1, 3));
        System.out.println("All 7 tests passed.");
    }
}
