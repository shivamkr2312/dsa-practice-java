import java.util.Arrays;

public class SortedSquares {
    static long[] sortedSquares(int[] a) {
        long[] result = new long[a.length];
        int left = 0, right = a.length - 1;
        for (int pos = a.length - 1; pos >= 0; pos--) {
            long x = (long) a[left] * a[left];
            long y = (long) a[right] * a[right];
            if (x > y) {
                result[pos] = x;
                left++;
            } else {
                result[pos] = y;
                right--;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        assert Arrays.equals(sortedSquares(new int[]{-5, -2, 0, 3, 4}),
                new long[]{0, 4, 9, 16, 25});
        assert Arrays.equals(sortedSquares(new int[]{}), new long[]{});
        assert Arrays.equals(sortedSquares(new int[]{-3}), new long[]{9});
        assert Arrays.equals(sortedSquares(new int[]{-6, -3, -1}),
                new long[]{1, 9, 36});
        assert Arrays.equals(sortedSquares(new int[]{1, 2, 5}),
                new long[]{1, 4, 25});
        assert Arrays.equals(sortedSquares(new int[]{-2, 0, 2}),
                new long[]{0, 4, 4});
        assert Arrays.equals(sortedSquares(new int[]{Integer.MIN_VALUE,
                Integer.MAX_VALUE}),
                new long[]{4611686014132420609L, 4611686018427387904L});
        int[] a = {-5, -2, 0, 3, 4};
        System.out.println(Arrays.toString(sortedSquares(a)));
        System.out.println("All 7 tests passed.");
    }
}
