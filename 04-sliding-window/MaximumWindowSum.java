public class MaximumWindowSum {
    static long maxSum(int[] a, int k) {
        if (k < 1 || k > a.length) {
            throw new IllegalArgumentException("Invalid window size");
        }
        long sum = 0;
        for (int i = 0; i < k; i++) {
            sum += a[i];
        }
        long best = sum;
        for (int i = k; i < a.length; i++) {
            sum += a[i];
            sum -= a[i - k];
            best = Math.max(best, sum);
        }
        return best;
    }

    static boolean rejects(int[] a, int k) {
        try {
            maxSum(a, k);
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }

    public static void main(String[] args) {
        assert maxSum(new int[]{3, -2, 5, 1, 4}, 3) == 10;
        assert maxSum(new int[]{-5, -2, -8}, 2) == -7;
        assert maxSum(new int[]{7}, 1) == 7;
        assert maxSum(new int[]{2, 3, -1}, 3) == 4;
        assert maxSum(new int[]{0, 0, 0}, 2) == 0;
        assert maxSum(new int[]{Integer.MAX_VALUE,
                Integer.MAX_VALUE}, 2) == 4294967294L;
        assert rejects(new int[]{1, 2}, 0);
        assert rejects(new int[]{}, 1);
        System.out.println(maxSum(new int[]{3, -2, 5, 1, 4}, 3));
        System.out.println("All 8 tests passed.");
    }
}
