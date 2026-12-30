public class MinimumWindowLength {
    static int minLength(int[] a, long target) {
        int left = 0, best = 0;
        long sum = 0;
        for (int right = 0; right < a.length; right++) {
            sum += a[right];
            while (sum >= target) {
                int length = right - left + 1;
                if (best == 0 || length < best) {
                    best = length;
                }
                sum -= a[left];
                left++;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        assert minLength(new int[]{2, 1, 6, 1, 4}, 7) == 2;
        assert minLength(new int[]{2, 9, 1}, 8) == 1;
        assert minLength(new int[]{1, 2, 3}, 10) == 0;
        assert minLength(new int[]{2, 3, 4}, 9) == 3;
        assert minLength(new int[]{}, 1) == 0;
        assert minLength(new int[]{4}, 4) == 1;
        assert minLength(new int[]{2, 2, 2, 2}, 5) == 3;
        assert minLength(new int[]{Integer.MAX_VALUE,
                Integer.MAX_VALUE}, 4294967294L) == 2;
        System.out.println(minLength(new int[]{2, 1, 6, 1, 4}, 7));
        System.out.println("All 8 tests passed.");
    }
}
