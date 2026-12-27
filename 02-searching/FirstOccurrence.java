public class FirstOccurrence {
    static int firstIndex(int[] a, int target) {
        int low = 0;
        int high = a.length;

        while (low < high) {
            int mid = low + (high - low) / 2;
            if (a[mid] < target) low = mid + 1;
            else high = mid;
        }
        if (low < a.length && a[low] == target) {
            return low;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] a = {-3, 2, 2, 2, 8, 10};
        assert firstIndex(a, 2) == 1;
        assert firstIndex(a, 10) == 5;
        assert firstIndex(a, 5) == -1;
        assert firstIndex(a, -4) == -1;
        assert firstIndex(a, 11) == -1;
        assert firstIndex(new int[]{}, 2) == -1;
        assert firstIndex(new int[]{7, 7, 7}, 7) == 0;
        System.out.println(firstIndex(a, 2));
        System.out.println("All 7 tests passed.");
    }
}
