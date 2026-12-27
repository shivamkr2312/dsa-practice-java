public class BinarySearch {
    static int search(int[] a, int target) {
        int low = 0;
        int high = a.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (a[mid] == target) return mid;
            if (a[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] a = {-7, -2, 1, 4, 9, 12};
        assert search(a, 9) == 4;
        assert search(a, -7) == 0;
        assert search(a, 12) == 5;
        assert search(a, 3) == -1;
        assert search(new int[]{}, 2) == -1;
        assert search(new int[]{5}, 5) == 0;
        int[] b = {1, 2, 2, 2, 3};
        int i = search(b, 2);
        assert i >= 1 && i <= 3;
        System.out.println(search(a, 9));
        System.out.println("All 7 tests passed.");
    }
}
