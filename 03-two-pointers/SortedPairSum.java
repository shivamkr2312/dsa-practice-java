import java.util.Arrays;

public class SortedPairSum {
    static int[] findPair(int[] a, long target) {
        int left = 0, right = a.length - 1;

        while (left < right) {
            long sum = (long) a[left] + a[right];
            if (sum == target) return new int[]{left, right};
            if (sum < target) left++;
            else right--;
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] a = {-4, 1, 3, 6, 10};
        assert Arrays.equals(findPair(a, 9), new int[]{2, 3});
        assert Arrays.equals(findPair(a, 6), new int[]{0, 4});
        assert Arrays.equals(findPair(a, 8), new int[]{-1, -1});
        assert Arrays.equals(findPair(new int[]{2, 2}, 4),
                new int[]{0, 1});
        assert Arrays.equals(findPair(new int[]{}, 0),
                new int[]{-1, -1});
        assert Arrays.equals(findPair(new int[]{2}, 4),
                new int[]{-1, -1});
        int[] big = {Integer.MAX_VALUE, Integer.MAX_VALUE};
        assert Arrays.equals(findPair(big, 4294967294L),
                new int[]{0, 1});
        System.out.println(Arrays.toString(findPair(a, 9)));
        System.out.println("All 7 tests passed.");
    }
}
